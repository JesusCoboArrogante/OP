
CREATE TABLE IF NOT EXISTS persona(
    id INT  PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    fruta BOOLEAN,
    haki BOOLEAN,
    vivo BOOLEAN,
    activo BOOLEAN,
    createUp DATE,
    updateUp DATE,
    tipo VARCHAR(20),
    recompensa BIGINT,
    tripulacion VARCHAR(255),
    rango VARCHAR(50)
)