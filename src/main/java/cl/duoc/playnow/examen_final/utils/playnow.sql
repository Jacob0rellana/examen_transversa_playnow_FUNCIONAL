CREATE DATABASE playNow;

USE playNow;

CREATE TABLE consola.playNow(
	idConsola INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    codigo_fabrica VARCHAR(50) unique NOT NULL,
    marca VARCHAR(50) NOT NULL,
    anio_fabricacion int NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    fecha_nacimiento DATE not null,
    estado_consola VARCHAR(50) not null,
    cantidad_controles INT NULL,
    tiene_lector_disco BOOLEAN NULL,
    estado_bateria_portatil VARCHAR(50) NULL,
    estado_pantalla_portatil VARCHAR(50) NULL,
    conectable_tv BOOLEAN NULL,
    estado_controles_c_piso VARCHAR(50) NULL,
);