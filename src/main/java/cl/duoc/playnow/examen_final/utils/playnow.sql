CREATE DATABASE playNow;

USE playNow;

CREATE TABLE consola.playNow(
	idConsola INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    codigoFabrica VARCHAR(50) NOT NULL UNIQUE,
    marca VARCHAR(50) NOT NULL,
    anioFabricacion int NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    fechaUltimaMantencion DATE not null,
    estadoConsola VARCHAR(50) not null,
    cantidadControles INT NULL,
    tieneLector_disco BOOLEAN NULL,
    estadoBateria_portatil VARCHAR(50) NULL,
    estadoPantalla_portatil VARCHAR(50) NULL,
    conectableTv BOOLEAN NULL,
    estadoControlesConsPiso VARCHAR(50) NULL,
    idDuenio INT NOT NULL,
    unidadRegistro CHAR NOT NULL
);

CREATE TABLE duenio.playNow(
    idDuenio INT PRIMARY KEY,
    rut VARCHAR(50) UNIQUE NOT NULL,
    nombreCompleto VARCHAR(50) NOT NULL,
    telefono INT NOT NULL,
    fecNac DATE NOT NULL
);