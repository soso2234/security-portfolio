-- 데이터베이스 선택
USE board_db;

-- 1. 유저 테이블
CREATE TABLE IF NOT EXISTS users (
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    username    VARCHAR(50)     NOT NULL UNIQUE,
    password    VARCHAR(255)    NOT NULL,
    email       VARCHAR(100)    NOT NULL UNIQUE,
    role        VARCHAR(20)     NOT NULL DEFAULT 'USER',
    created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);

-- 2. 게시글 테이블
CREATE TABLE IF NOT EXISTS posts (
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    title       VARCHAR(200)    NOT NULL,
    content     TEXT            NOT NULL,
    user_id     BIGINT          NOT NULL,
    view_count  INT             NOT NULL DEFAULT 0,
    created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 3. 댓글 테이블
CREATE TABLE IF NOT EXISTS comments (
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    content     VARCHAR(500)    NOT NULL,
    user_id     BIGINT          NOT NULL,
    post_id     BIGINT          NOT NULL,
    created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (post_id) REFERENCES posts(id)
);

-- 4. 파일 테이블
CREATE TABLE IF NOT EXISTS files (
    id            BIGINT          NOT NULL AUTO_INCREMENT,
    original_name VARCHAR(255)    NOT NULL,
    saved_name    VARCHAR(255)    NOT NULL,
    file_path     VARCHAR(500)    NOT NULL,
    post_id       BIGINT          NOT NULL,
    created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (post_id) REFERENCES posts(id)
);

-- 5. 테스트용 더미 데이터
INSERT INTO users (username, password, email, role) VALUES
    ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'admin@test.com', 'ADMIN'),
    ('user1', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'user1@test.com', 'USER'),
    ('user2', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'user2@test.com', 'USER');

INSERT INTO posts (title, content, user_id) VALUES
    ('첫 번째 게시글', '첫 번째 게시글 내용입니다.', 2),
    ('두 번째 게시글', '두 번째 게시글 내용입니다.', 2),
    ('관리자 공지사항', '공지사항 내용입니다.', 1);

INSERT INTO comments (content, user_id, post_id) VALUES
    ('첫 번째 댓글입니다.', 3, 1),
    ('두 번째 댓글입니다.', 2, 1);