CREATE DATABASE empresa ;
USE empresa ;

CREATE TABLE empleados (
	id int NOT null auto_increment,
    nombre varchar (100),
    departamento varchar(100),
    created datetime,
    PRIMARY KEY (id)
    );
    
    INSERT INTO empleados (nombre, departamento, created)
    VALUES ('David', 'Contabilidad', localtime());
	INSERT INTO empleados (nombre, departamento, created)
    VALUES ('Andrey', 'Finanzas', localtime());
	INSERT INTO empleados (nombre, departamento, created)
    VALUES ('Pablo', 'Recursos Humanos', localtime());
    INSERT INTO empleados (nombre, departamento, created)
    VALUES ('Joyce', 'Area Comercial', localtime());
    
    SELECT * FROM empleados;