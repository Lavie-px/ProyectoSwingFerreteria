-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost:3306
-- Tiempo de generación: 30-11-2025 a las 01:17:24
-- Versión del servidor: 10.6.23-MariaDB-cll-lve
-- Versión de PHP: 8.3.26

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `granalla_Ferreteria`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Ciudades`
--

CREATE TABLE `Ciudades` (
  `idCiudad` varchar(5) NOT NULL,
  `nombreCiudad` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `Ciudades`
--

INSERT INTO `Ciudades` (`idCiudad`, `nombreCiudad`) VALUES
('1', 'Perquenco'),
('2', 'Temuco'),
('3', 'Gorbea'),
('4', 'Nueva Imperial'),
('5', 'Arica');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `equipos`
--

CREATE TABLE `equipos` (
  `idEquipo` int(11) NOT NULL,
  `mac_equipo` varchar(50) NOT NULL,
  `fechaBan` date DEFAULT NULL,
  `horaBan` time DEFAULT NULL,
  `estado` tinyint(1) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `equipos`
--

INSERT INTO `equipos` (`idEquipo`, `mac_equipo`, `fechaBan`, `horaBan`, `estado`) VALUES
(1, '0A:00:27:00:00:03', '2025-11-27', '19:19:43', 1),
(2, '7A:79:19:01:12:91', NULL, NULL, 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Products`
--

CREATE TABLE `Products` (
  `idProduct` int(11) NOT NULL,
  `productName` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `productPrice` int(11) NOT NULL,
  `productStock` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `Products`
--

INSERT INTO `Products` (`idProduct`, `productName`, `productPrice`, `productStock`) VALUES
(9, 'Aceite en polvo', 3000, 1997),
(10, 'Martillo para zurdos', 4990, 1500),
(11, 'Clavos de fierron', 1990, 3000),
(12, 'Chupones de manguera', 1290, 5000),
(13, 'llave nuda', 990, 9994),
(14, 'rollo cable inalambrico(10 mts)', 7990, 800),
(15, 'brida de patas', 290, 12000),
(16, 'llave nosa', 1590, 4000),
(17, 'ELECTRODOS PARA MADERA', 800, 6000),
(18, 'FUNDA PARA ESCALERA', 12000, 2890),
(19, 'CHISPAS (1KG)', 1290, 4000),
(20, 'ESCUADRA REDONDA', 1000, 5600),
(21, 'MECHA TRIPLE', 3450, 6000),
(22, 'GAS EN BOLSA', 40000, 300),
(23, 'AGUJEROS PREHECHOS', 3280, 6000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tipo_cliente`
--

CREATE TABLE `tipo_cliente` (
  `idTipoCliente` int(11) NOT NULL,
  `tipo` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `tipo_cliente`
--

INSERT INTO `tipo_cliente` (`idTipoCliente`, `tipo`) VALUES
(1, 'Cliente General'),
(2, 'Cliente Vip'),
(3, 'Empresa'),
(4, 'Mayorista');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `users`
--

CREATE TABLE `users` (
  `rutUsuario` varchar(8) NOT NULL,
  `dv` varchar(1) NOT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `realName` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `userType` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `users`
--

INSERT INTO `users` (`rutUsuario`, `dv`, `username`, `password`, `realName`, `userType`) VALUES
('22103840', '1', 'jLuis', '123', 'Jose Luis Curiqueo', 'super usuario'),
('33224123', '1', 'eGalarga', '123', 'Elver Galarga Saez', 'Usuario Normal'),
('33343980', 'K', 'aPrieto', '123', 'Alfonso Prieto Riquelme', 'usuario normal'),
('33343982', 'K', 'rMelano', '123', 'Rosa Melano Ferrero', 'Usuario Normal'),
('35661233', '5', 'kCopito', '123', 'Kerry Copito Salinas', 'Super Usuario'),
('54433165', '6', 'fSalazar', '123', 'Francisco Salazar Espina', 'administrador');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `Ciudades`
--
ALTER TABLE `Ciudades`
  ADD PRIMARY KEY (`idCiudad`);

--
-- Indices de la tabla `equipos`
--
ALTER TABLE `equipos`
  ADD PRIMARY KEY (`idEquipo`),
  ADD UNIQUE KEY `mac_equipo` (`mac_equipo`);

--
-- Indices de la tabla `Products`
--
ALTER TABLE `Products`
  ADD PRIMARY KEY (`idProduct`);

--
-- Indices de la tabla `tipo_cliente`
--
ALTER TABLE `tipo_cliente`
  ADD PRIMARY KEY (`idTipoCliente`);

--
-- Indices de la tabla `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`rutUsuario`),
  ADD UNIQUE KEY `UsernameUnique` (`username`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `equipos`
--
ALTER TABLE `equipos`
  MODIFY `idEquipo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `Products`
--
ALTER TABLE `Products`
  MODIFY `idProduct` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT de la tabla `tipo_cliente`
--
ALTER TABLE `tipo_cliente`
  MODIFY `idTipoCliente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
