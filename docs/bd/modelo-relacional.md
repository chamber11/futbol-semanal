Jugadores(<u>nickname</u>, pos_preferida, media)

Canchas(nombre, <u>direccion</u>, tipo)

Partidos(<u>id</u>, fecha_hora, medias_actualizadas, dir_cancha)

Equipos(<u>id_partido, nro_equipo</u>, cant_goles)

Votos(<u>nickname_votante, nickname_votado, id_partido</u>, valor_voto)

Jugadores_equipo(<u>nickname, id_partido</u>, nro_equipo)

## Restricciones.
### FKs
- Partidos.dir_cancha ⊆ Canchas.direccion
- Equipos.id_partido ⊆ Partidos.id
- Votos.(nickname_votante, id_partido) ⊆ Jugadores_equipo.(nickname, id_partido) 
- Votos.(nickname_votado, id_partido) ⊆ Jugadores_equipo.(nickname, id_partido)
- Jugadores_equipo.nickname ⊆ Jugadores.nickname
- Jugadores_equipo.(id_partido, nro_equipo) ⊆ Equipos.(id_partido, nro_equipo)

### Dominio
- Media entre 1 y 10 inclusive.
- cant_goles >= 0
- valor_voto entre 1 y 10 inclusive.
- nro_equipo puede ser 1 o 2.
- Nadie puede votarse a si mismo.
- tipo puede ser FUTBOL_5 o FUTBOL_7.
- pos_preferida puede ser DELANTERO, MEDIOCAMPO, DEFENSA o ARQUERO.

### No hay valores nulos.