CREATE DATABASE  IF NOT EXISTS `animesDB`;
USE `animesDB`;



CREATE TABLE IF NOT EXISTS `studio` (
    `id` int NOT NULL AUTO_INCREMENT,
    `name` varchar(45) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uq_studio_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE IF NOT EXISTS `anime` (
   `id` int NOT NULL AUTO_INCREMENT,
   `name` varchar(45) NOT NULL,
   `studioId` int NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uq_anime_studio` (`name`,`studioId`),
    KEY `studioId_idx` (`studioId`),
    CONSTRAINT `studioId` FOREIGN KEY (`studioId`) REFERENCES `studio` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
