DROP DATABASE IF EXISTS bd_casazapatillas;
CREATE DATABASE bd_casazapatillas;
USE bd_casazapatillas;

-- 1. TABLAS SIMPLES
CREATE TABLE categoria (
    codcat BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE marca (
    codmar BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE talla (
    codtal BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE color (
    codcol BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE distrito (
    coddis BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE sexo (
    codsex BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE tipodocumento (
    codtipd BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

CREATE TABLE rol (
    codrol BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1
);

-- 2. TABLAS CRUZADAS
CREATE TABLE zapatilla (
    codzap BIGINT AUTO_INCREMENT PRIMARY KEY,
    nomzap VARCHAR(80) NOT NULL,
    deszap VARCHAR(300) NOT NULL,
    fecing DATE NOT NULL,
    preven DOUBLE NOT NULL,
    precom DOUBLE NOT NULL,
    stock INT NOT NULL,
    estzap BIT(1) NOT NULL DEFAULT 1,
    codcat BIGINT NOT NULL,
    codmar BIGINT NOT NULL,
    codtal BIGINT NOT NULL,
    codcol BIGINT NOT NULL,
    FOREIGN KEY (codcat) REFERENCES categoria(codcat),
    FOREIGN KEY (codmar) REFERENCES marca(codmar),
    FOREIGN KEY (codtal) REFERENCES talla(codtal),
    FOREIGN KEY (codcol) REFERENCES color(codcol)
);

CREATE TABLE cliente (
    codcli BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    apellidopaterno VARCHAR(40) NOT NULL,
    apellidomaterno VARCHAR(40) NOT NULL,
    numerodocumento VARCHAR(15) NOT NULL,
    fechanacimiento DATE NOT NULL,
    nacionalidad VARCHAR(50) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    celular VARCHAR(15) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1,
    coddis BIGINT NOT NULL,
    codsex BIGINT NOT NULL,
    codtipd BIGINT NOT NULL,
    FOREIGN KEY (coddis) REFERENCES distrito(coddis),
    FOREIGN KEY (codsex) REFERENCES sexo(codsex),
    FOREIGN KEY (codtipd) REFERENCES tipodocumento(codtipd)
);

CREATE TABLE empleado (
    codemp BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    apellidopaterno VARCHAR(40) NOT NULL,
    apellidomaterno VARCHAR(40) NOT NULL,
    numerodocumento VARCHAR(15) NOT NULL,
    fechanacimiento DATE NOT NULL,
    nacionalidad VARCHAR(50) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    celular VARCHAR(15) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    usuemp VARCHAR(40) NOT NULL UNIQUE,
    claemp VARCHAR(255) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1,
    coddis BIGINT NOT NULL,
    codsex BIGINT NOT NULL,
    codtipd BIGINT NOT NULL,
    codrol BIGINT NOT NULL,
    FOREIGN KEY (coddis) REFERENCES distrito(coddis),
    FOREIGN KEY (codsex) REFERENCES sexo(codsex),
    FOREIGN KEY (codtipd) REFERENCES tipodocumento(codtipd),
    FOREIGN KEY (codrol) REFERENCES rol(codrol)
);

CREATE TABLE proveedor (
    codprov BIGINT AUTO_INCREMENT PRIMARY KEY,
    razonsocial VARCHAR(100) NOT NULL,
    ruc VARCHAR(11) NOT NULL UNIQUE,
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    contacto VARCHAR(80) NOT NULL,
    estado BIT(1) NOT NULL DEFAULT 1,
    coddis BIGINT NOT NULL,
    FOREIGN KEY (coddis) REFERENCES distrito(coddis)
);

-- 3. PROCESO 1: VENTAS (MAESTRO - DETALLE)
CREATE TABLE venta (
    nroven BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecven DATETIME NOT NULL,
    estven BIT(1) NOT NULL DEFAULT 1,
    codcli BIGINT NOT NULL,
    codemp BIGINT NOT NULL,
    FOREIGN KEY (codcli) REFERENCES cliente(codcli),
    FOREIGN KEY (codemp) REFERENCES empleado(codemp)
);

CREATE TABLE detalleventa (
    nrodetven BIGINT AUTO_INCREMENT PRIMARY KEY,
    preven DOUBLE NOT NULL,
    canven INT NOT NULL,
    nroven BIGINT NOT NULL,
    codzap BIGINT NOT NULL,
    FOREIGN KEY (nroven) REFERENCES venta(nroven),
    FOREIGN KEY (codzap) REFERENCES zapatilla(codzap)
);

-- 4. PROCESO 2: COMPRAS (MAESTRO - DETALLE)
CREATE TABLE compra (
    nrocom BIGINT AUTO_INCREMENT PRIMARY KEY,
    feccom DATETIME NOT NULL,
    estcom BIT(1) NOT NULL DEFAULT 1,
    codprov BIGINT NOT NULL,
    codemp BIGINT NOT NULL,
    FOREIGN KEY (codprov) REFERENCES proveedor(codprov),
    FOREIGN KEY (codemp) REFERENCES empleado(codemp)
);

CREATE TABLE detallecompra (
    nrodetcom BIGINT AUTO_INCREMENT PRIMARY KEY,
    precom DOUBLE NOT NULL,
    cancom INT NOT NULL,
    nrocom BIGINT NOT NULL,
    codzap BIGINT NOT NULL,
    FOREIGN KEY (nrocom) REFERENCES compra(nrocom),
    FOREIGN KEY (codzap) REFERENCES zapatilla(codzap)
);