CREATE TABLE depto(
	id int primary key auto_increment,
    nro tinyint not null
);

CREATE TABLE person(
	id int primary key auto_increment,
    nombre varchar(70) not null,
    id_depto int 
);
ALTER TABLE person ADD CONSTRAINT fk_depto FOREIGN KEY (id_depto) REFERENCES depto (id);

-- -----------------------------------------------------------------------------------

DELIMITER $$

CREATE PROCEDURE get_person_data(
    IN _limit INT,
    IN _offset INT,
    OUT total_registros INT 
)
BEGIN
    -- Asigna el número total de registros de la tabla 'person' al parámetro de salida
    SELECT COUNT(*) INTO total_registros FROM person;

    -- Consulta para obtener los datos de las personas con su departamento, con paginación
    SELECT 
        p.id, 
        p.nombre, 
        d.nro AS nro_depto
    FROM 
        person p 
    LEFT JOIN 
        depto d ON p.id_depto = d.id
    LIMIT _limit OFFSET _offset;
END$$

DELIMITER ;

