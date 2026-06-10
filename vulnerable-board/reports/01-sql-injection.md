# SQL Injection

## 1. 개요
SQL Injection은 공격자가 입력값에 악의적인 SQL 구문을 삽입하여
서버의 데이터베이스 쿼리를 조작하는 취약점이다.
정상적인 검색 기능에서 입력값이 SQL 문자열에 직접 삽입될 경우
WHERE 조건이 무력화되어 전체 데이터가 노출될 수 있다.

## 2. 진단 대상
- URL: http://localhost:8080/api/posts/search
- Method: GET
- Parameter: keyword

## 3. 취약 코드
```xml
<!-- MyBatis PostMapper.xml -->
<!-- ${} 사용으로 입력값이 SQL에 직접 삽입됨 -->
<select id="searchByKeyword" parameterType="String" resultType="Post">
    SELECT p.id, p.title, p.content, p.user_id, p.view_count,
           p.created_at, p.updated_at, u.username
    FROM posts p
    JOIN users u ON p.user_id = u.id
    WHERE p.title LIKE '%${keyword}%'
    OR p.content LIKE '%${keyword}%'
    ORDER BY p.created_at DESC
</select>
```

## 4. 재현 절차
1. 아래 URL로 GET 요청 전송
GET /api/posts/search?keyword=%25%27%20OR%20%271%27%3D%271

2. 실제 전달되는 keyword 값: `%' OR '1'='1`
3. 서버에서 실행되는 SQL:
```sql
WHERE title LIKE '%%' OR '1'='1%'
OR content LIKE '%%' OR '1'='1%'
```
4. `'1'='1'` 조건이 항상 참이므로 전체 게시글 반환 확인

## 5. 영향도
- 데이터베이스 내 전체 게시글 무단 조회 가능
- 추가 공격 페이로드에 따라 DB 구조 파악, 타 테이블 데이터 탈취 가능
- 심각도: 높음 (High)

## 6. 원인
MyBatis의 `${}` 문법은 입력값을 SQL 문자열에 직접 치환한다.
이로 인해 공격자가 입력한 SQL 구문이 쿼리의 일부로 실행된다.
서버 측에서 입력값에 대한 검증 및 파라미터 바인딩이 적용되지 않은 것이 원인이다.

## 7. 조치 방안
MyBatis의 `#{}` 문법을 사용하여 PreparedStatement 파라미터 바인딩을 적용한다.
`#{}` 는 입력값을 SQL 파라미터(`?`)로 처리하므로
입력값이 SQL 구조에 영향을 줄 수 없다.

## 8. 수정 코드
```xml
<!-- ✅ 수정 후: #{} 사용으로 파라미터 바인딩 적용 -->
<select id="searchByKeyword" parameterType="String" resultType="Post">
    SELECT p.id, p.title, p.content, p.user_id, p.view_count,
           p.created_at, p.updated_at, u.username
    FROM posts p
    JOIN users u ON p.user_id = u.id
    WHERE p.title LIKE CONCAT('%', #{keyword}, '%')
    OR p.content LIKE CONCAT('%', #{keyword}, '%')
    ORDER BY p.created_at DESC
</select>
```

## 9. 재점검 결과
수정 후 동일한 공격 페이로드 전송 시 빈 배열 `[]` 반환 확인.
입력값이 SQL 구문으로 해석되지 않고 단순 검색어로 처리됨.

## 10. 참고 기준
- OWASP Top 10: A03:2021 - Injection
- OWASP WSTG: WSTG-INPV-05 (Testing for SQL Injection)