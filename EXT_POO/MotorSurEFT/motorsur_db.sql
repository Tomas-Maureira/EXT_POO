CREATE DATABASE IF NOT EXISTS motorsur_db;
USE motorsur_db;

CREATE TABLE propietarios (
    rut VARCHAR(12) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL
);

CREATE TABLE vehiculos (
    patente VARCHAR(10) PRIMARY KEY,
    tipo_vehiculo VARCHAR(20) NOT NULL, -- 'AUTO', 'MOTO', 'CAMION'
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    kilometraje INT NOT NULL,
    estado VARCHAR(20) NOT NULL,
    rut_propietario VARCHAR(12) NOT NULL,
    puertas INT NULL,
    combustible VARCHAR(20) NULL,
    cilindrada INT NULL,
    tipo_uso VARCHAR(30) NULL,
    capacidad_carga DOUBLE NULL,
    ejes INT NULL,
    costo_estimado DOUBLE NOT NULL,
    FOREIGN KEY (rut_propietario) REFERENCES propietarios(rut)
);
