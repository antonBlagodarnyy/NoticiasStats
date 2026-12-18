#DROP DATABASE news_scraper_db;
#CREATE DATABASE news_scraper_db;

USE news_scraper_db;

DROP TABLE IF EXISTS articles;
DROP TABLE IF EXISTS newspapers;
DROP TABLE IF EXISTS countries;
DROP TABLE IF EXISTS article_country;

CREATE TABLE `newspapers`
(
    id       INT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(255) NOT NULL UNIQUE
);


CREATE TABLE `articles`
(
    id      INT AUTO_INCREMENT NOT NULL,
    newspaper_id INT NOT NULL,
    headline TEXT NOT NULL,
    url VARCHAR(255) NOT NULL UNIQUE,
    category VARCHAR(255) NOT NULL,
    published_at DATE NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_article_newspaper
        FOREIGN KEY  (newspaper_id)
            REFERENCES `newspapers` (id)
            ON DELETE CASCADE
);

CREATE TABLE `countries`
(
    id   INT AUTO_INCREMENT NOT NULL,
    name VARCHAR(100) NOT NULL,
    code CHAR(2) NOT NULL,

    PRIMARY KEY (id),
    UNIQUE KEY uk_country_name (name),
    UNIQUE KEY uk_country_code (code)
);

CREATE TABLE `article_country`
(
    article_id INT NOT NULL,
    country_id INT NOT NULL,
    mentions INT NOT NULL DEFAULT 1,

    PRIMARY KEY (article_id, country_id),

    CONSTRAINT fk_article_country_article
        FOREIGN KEY (article_id)
            REFERENCES `articles` (id)
            ON DELETE CASCADE,

    CONSTRAINT fk_article_country_country
        FOREIGN KEY (country_id)
            REFERENCES `countries` (id)
            ON DELETE CASCADE,

    CONSTRAINT chk_mentions
        CHECK (mentions > 0)
);