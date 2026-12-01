-- MySQL dump 10.13  Distrib 5.7.24, for osx11.1 (x86_64)
--
-- Host: localhost    Database: leaguechampreport
-- ------------------------------------------------------
-- Server version	8.4.13

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `leaguechampreport`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `leaguechampreport` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `leaguechampreport`;

--
-- Table structure for table `Champion`
--

DROP TABLE IF EXISTS `Champion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Champion` (
  `champion_code` int NOT NULL AUTO_INCREMENT,
  `champion_name` varchar(100) DEFAULT NULL,
  `title` varchar(100) DEFAULT NULL,
  `class` varchar(50) DEFAULT NULL,
  `resource_type` varchar(50) DEFAULT NULL,
  `base_HP` int DEFAULT NULL,
  `attack_range` int DEFAULT NULL,
  `release_date` date DEFAULT NULL,
  `active` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`champion_code`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Champion`
--

LOCK TABLES `Champion` WRITE;
/*!40000 ALTER TABLE `Champion` DISABLE KEYS */;
INSERT INTO `Champion` VALUES (5,'Ahri','The Nine-Tailed Fox','Mage/Assasin','Mana',590,550,'2011-12-14',1),(6,'Yasuo','The Unforgiven','Fighter','Flow',590,175,'2013-12-13',1),(7,'Thresh','The Chain Warden','Support','Mana',600,450,'2013-01-23',1);
/*!40000 ALTER TABLE `Champion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Champion_Ability`
--

DROP TABLE IF EXISTS `Champion_Ability`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Champion_Ability` (
  `ability_code` int NOT NULL AUTO_INCREMENT,
  `champion_code` int DEFAULT NULL,
  `ability_name` varchar(100) DEFAULT NULL,
  `key_slot` varchar(10) DEFAULT NULL,
  `description` text,
  `cooldown` decimal(5,2) DEFAULT NULL,
  PRIMARY KEY (`ability_code`),
  KEY `champion_code` (`champion_code`),
  CONSTRAINT `champion_ability_ibfk_1` FOREIGN KEY (`champion_code`) REFERENCES `Champion` (`champion_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Champion_Ability`
--

LOCK TABLES `Champion_Ability` WRITE;
/*!40000 ALTER TABLE `Champion_Ability` DISABLE KEYS */;
/*!40000 ALTER TABLE `Champion_Ability` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Champion_Item_Build`
--

DROP TABLE IF EXISTS `Champion_Item_Build`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Champion_Item_Build` (
  `champion_code` int NOT NULL,
  `patch_number` varchar(10) NOT NULL,
  `item_code` int NOT NULL,
  `times_built` int NOT NULL DEFAULT '0',
  PRIMARY KEY (`champion_code`,`patch_number`,`item_code`),
  KEY `patch_number` (`patch_number`),
  KEY `item_code` (`item_code`),
  CONSTRAINT `champion_item_build_ibfk_1` FOREIGN KEY (`champion_code`) REFERENCES `Champion` (`champion_code`),
  CONSTRAINT `champion_item_build_ibfk_2` FOREIGN KEY (`patch_number`) REFERENCES `Patch` (`patch_number`),
  CONSTRAINT `champion_item_build_ibfk_3` FOREIGN KEY (`item_code`) REFERENCES `Item` (`item_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Champion_Item_Build`
--

LOCK TABLES `Champion_Item_Build` WRITE;
/*!40000 ALTER TABLE `Champion_Item_Build` DISABLE KEYS */;
/*!40000 ALTER TABLE `Champion_Item_Build` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Champion_Patch_Stats`
--

DROP TABLE IF EXISTS `Champion_Patch_Stats`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Champion_Patch_Stats` (
  `stat_code` int NOT NULL AUTO_INCREMENT,
  `champion_code` int DEFAULT NULL,
  `patch_number` varchar(10) DEFAULT NULL,
  `lane` varchar(30) DEFAULT NULL,
  `games_played` int DEFAULT NULL,
  `wins` int DEFAULT NULL,
  `bans` int DEFAULT NULL,
  PRIMARY KEY (`stat_code`),
  KEY `champion_code` (`champion_code`),
  KEY `patch_number` (`patch_number`),
  CONSTRAINT `champion_patch_stats_ibfk_1` FOREIGN KEY (`champion_code`) REFERENCES `Champion` (`champion_code`),
  CONSTRAINT `champion_patch_stats_ibfk_2` FOREIGN KEY (`patch_number`) REFERENCES `Patch` (`patch_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Champion_Patch_Stats`
--

LOCK TABLES `Champion_Patch_Stats` WRITE;
/*!40000 ALTER TABLE `Champion_Patch_Stats` DISABLE KEYS */;
/*!40000 ALTER TABLE `Champion_Patch_Stats` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Item`
--

DROP TABLE IF EXISTS `Item`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Item` (
  `item_code` int NOT NULL AUTO_INCREMENT,
  `item_name` varchar(100) DEFAULT NULL,
  `description` text,
  `gold_cost` int DEFAULT NULL,
  `item_category` varchar(50) DEFAULT NULL,
  `active` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`item_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Item`
--

LOCK TABLES `Item` WRITE;
/*!40000 ALTER TABLE `Item` DISABLE KEYS */;
/*!40000 ALTER TABLE `Item` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Patch`
--

DROP TABLE IF EXISTS `Patch`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Patch` (
  `patch_number` varchar(10) NOT NULL,
  `release_date` date DEFAULT NULL,
  `total_games_analyzed` int DEFAULT NULL,
  `patch_notes_summary` text,
  PRIMARY KEY (`patch_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Patch`
--

LOCK TABLES `Patch` WRITE;
/*!40000 ALTER TABLE `Patch` DISABLE KEYS */;
/*!40000 ALTER TABLE `Patch` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Patch_Change`
--

DROP TABLE IF EXISTS `Patch_Change`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Patch_Change` (
  `change_code` int NOT NULL AUTO_INCREMENT,
  `patch_number` varchar(10) DEFAULT NULL,
  `champion_code` int DEFAULT NULL,
  `change_type` varchar(20) DEFAULT NULL,
  `change_description` text,
  PRIMARY KEY (`change_code`),
  KEY `patch_number` (`patch_number`),
  KEY `champion_code` (`champion_code`),
  CONSTRAINT `patch_change_ibfk_1` FOREIGN KEY (`patch_number`) REFERENCES `Patch` (`patch_number`),
  CONSTRAINT `patch_change_ibfk_2` FOREIGN KEY (`champion_code`) REFERENCES `Champion` (`champion_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Patch_Change`
--

LOCK TABLES `Patch_Change` WRITE;
/*!40000 ALTER TABLE `Patch_Change` DISABLE KEYS */;
/*!40000 ALTER TABLE `Patch_Change` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-09 16:29:08
