-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 05, 2024 at 10:01 PM
-- Wersja serwera: 10.4.28-MariaDB
-- Wersja PHP: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `kalendarzdb`
--

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `kategorie`
--

CREATE TABLE `kategorie` (
  `id` int(11) NOT NULL,
  `idKategorii` int(11) NOT NULL,
  `nazwa` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kategorie`
--

INSERT INTO `kategorie` (`id`, `idKategorii`, `nazwa`) VALUES
(0, 0, 'Ważne'),
(1, 1, 'Przyjaciele'),
(2, 2, 'Rodzina');

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `kontakty`
--

CREATE TABLE `kontakty` (
  `id` int(11) NOT NULL,
  `imie` varchar(25) NOT NULL,
  `nazwisko` varchar(30) NOT NULL,
  `phoneNumber` int(9) DEFAULT NULL,
  `mail` varchar(40) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kontakty`
--

INSERT INTO `kontakty` (`id`, `imie`, `nazwisko`, `phoneNumber`, `mail`) VALUES
(0, 'Czarek', 'Szprot', 12375623, 'wp.pl'),
(1, 'Dariusz', 'Gnot', 994057231, 'wp.pl'),
(2, 'Dariusz', 'Dzwonek', 123123123, 'wp.pl'),
(3, 'Mariusz', 'Słoma', 847623888, 'gmail.com'),
(4, 'Andrzej', 'Wielki', 777666555, 'wp.pl'),
(5, 'Stanisław', 'Leszy', 994885746, 'wp.pl'),
(6, 'Jacek', 'Stonoga', 123123123, 'wp.pl'),
(7, 'Radosław', 'Kotarski', 991938231, 'gmail.com'),
(8, 'Norman', 'Kisielewski', 904005121, 'onet.pl'),
(9, '1234', '124', 124, '124'),
(10, 'Wazne', '9', 0, 'a');

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `relacja_kontakt_wydarzenie`
--

CREATE TABLE `relacja_kontakt_wydarzenie` (
  `id` int(11) NOT NULL,
  `id_kontakt` int(11) NOT NULL,
  `id_wydarzenie` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `relacja_kontakt_wydarzenie`
--

INSERT INTO `relacja_kontakt_wydarzenie` (`id`, `id_kontakt`, `id_wydarzenie`) VALUES
(2, 6, 5),
(4, 7, 4),
(5, 2, 2);

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `wydarzenia`
--

CREATE TABLE `wydarzenia` (
  `id` int(11) NOT NULL,
  `nazwa` varchar(100) DEFAULT NULL,
  `miejsce` varchar(50) DEFAULT NULL,
  `godzina` varchar(6) DEFAULT NULL,
  `data` varchar(11) DEFAULT NULL,
  `HEX` varchar(8) NOT NULL DEFAULT '#666666',
  `Powiadomienie` varchar(30) DEFAULT NULL,
  `kategoria` int(2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `wydarzenia`
--

INSERT INTO `wydarzenia` (`id`, `nazwa`, `miejsce`, `godzina`, `data`, `HEX`, `Powiadomienie`, `kategoria`) VALUES
(0, 'Egzamin EE.08', 'Toruń', '12:12', '2024-02-06', '#80b380', '2024-02-06T00:12', 0),
(1, 'Egzamin EE.09', 'Włocławek', '12:12', '2026-12-13', '#666666', '', 0),
(2, 'Kino - jaskolka', 'Kraków', '16:34', '2024-01-01', '#666666', '', 0),
(3, 'Drift  Jump', 'Kraków', '12:12', '2025-05-13', '#b31a1a', '', 0),
(4, 'Sushi Night Love', 'Aleksandrów Kujawski', '16:34', '2024-05-05', '#cc3333', '', 0),
(5, 'Randka Mango', 'Washington Square 12', '12:01', '2024-06-06', '#666666', '', 0),
(6, 'Beer Review', 'Krakow', '04:33', '2024-01-29', '#6363e1', '', 0),
(7, 'Sklepowy shopping', 'Aleksandrów Kujawski', '12:03', '2024-01-01', '#666666', '', 0),
(8, 'Kolokwium Matma', 'Toruń', '16:30', '2024-02-11', '#666666', '', 0),
(9, 'TestTest', 'Testowa dzielnica', '12:00', '2024-02-11', '#994d66', '', 0),
(11, '124', '124', '124', '2024-02-21', '#334db3', '', 0),
(12, 'Dino.pl', 'Włocłąwek', '12:12', '2023-11-24', '#669966', '', 0),
(13, 'deds', '123', '12:03', '2024-02-10', '#666666', '', 0),
(14, 'Zmiana Kierunku', 'Wloclawek', '12:00', '2024-02-01', '#666666', '', 0);

--
-- Indeksy dla zrzutów tabel
--

--
-- Indeksy dla tabeli `kontakty`
--
ALTER TABLE `kontakty`
  ADD PRIMARY KEY (`id`);

--
-- Indeksy dla tabeli `relacja_kontakt_wydarzenie`
--
ALTER TABLE `relacja_kontakt_wydarzenie`
  ADD PRIMARY KEY (`id`);

--
-- Indeksy dla tabeli `wydarzenia`
--
ALTER TABLE `wydarzenia`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `relacja_kontakt_wydarzenie`
--
ALTER TABLE `relacja_kontakt_wydarzenie`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
