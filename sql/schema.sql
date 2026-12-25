DROP TABLE IF EXISTS votos;
DROP TABLE IF EXISTS jugadores_equipo;
DROP TABLE IF EXISTS equipos;
DROP TABLE IF EXISTS partidos;
DROP TABLE IF EXISTS canchas;
DROP TABLE IF EXISTS jugadores;

CREATE TABLE jugadores (
    nickname VARCHAR(20) PRIMARY KEY,
    pos_preferida VARCHAR(10) NOT NULL
                       CHECK (pos_preferida IN ('DELANTERO', 'MEDIOCAMPO',
                                               'DEFENSA', 'ARQUERO')),
    media DOUBLE PRECISION DEFAULT 5 NOT NULL CHECK ( media BETWEEN 1 AND 10)
);

CREATE UNIQUE INDEX jugadores_nickname_lower_idx ON jugadores (UPPER(nickname));

CREATE TABLE canchas (
    nombre VARCHAR(30) NOT NULL,
    direccion VARCHAR(30) PRIMARY KEY,
    tipo VARCHAR(8) NOT NULL CHECK (tipo IN ('FUTBOL_5', 'FUTBOL_7'))
);

CREATE TABLE partidos (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fecha_hora TIMESTAMP NOT NULL,
    medias_actualizadas BOOLEAN NOT NULL DEFAULT FALSE,
    dir_cancha VARCHAR(30) NOT NULL REFERENCES canchas (direccion)
);

CREATE TABLE equipos (
    id_partido INTEGER NOT NULL REFERENCES partidos(id),
    nro_equipo INTEGER NOT NULL CHECK (nro_equipo = 1 OR nro_equipo = 2),
    cant_goles INTEGER NOT NULL DEFAULT 0 CHECK ( cant_goles >= 0 ),
    PRIMARY KEY (id_partido, nro_equipo)
);

CREATE TABLE jugadores_equipo (
    nickname VARCHAR(20) NOT NULL REFERENCES jugadores(nickname),
    id_partido INTEGER NOT NULL,
    nro_equipo INTEGER NOT NULL,
    PRIMARY KEY (nickname, id_partido),
    FOREIGN KEY (id_partido, nro_equipo) REFERENCES equipos (id_partido, nro_equipo)
);

CREATE TABLE votos (
    nickname_votante VARCHAR(20) NOT NULL,
    nickname_votado VARCHAR(20) NOT NULL,
    id_partido INTEGER NOT NULL,
    valor_voto INTEGER NOT NULL CHECK (valor_voto BETWEEN 1 AND 10),
    PRIMARY KEY (nickname_votante, nickname_votado, id_partido),
    FOREIGN KEY (nickname_votante, id_partido) REFERENCES jugadores_equipo (nickname, id_partido),
    FOREIGN KEY (nickname_votado, id_partido) REFERENCES jugadores_equipo (nickname, id_partido),
    CHECK ( nickname_votante <> nickname_votado )
);

