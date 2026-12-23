## Restricciones unicidad:
- El nickname en Jugador es único.

## Restricciones dominio:
- Voto y media están entre 1 y 10.
- Goles >= 0.

## Restricciones negocio:
- De inicio, cada jugador tiene 5 de media. X
- Si el tipo de partido es fútbol 5, el equipo tiene a lo sumo 5 jugadores. X
- Cada partido dura 1 hora. X
- Cada jugador puede anotarse a un partido únicamente si este está en estado 'Pendiente' y quedan cupos libres. X
- Una dirCancha tiene un único partido asociado por fechaHora y no se pueden superponer. X
- Un jugador no puede estar en los dos equipos en el mismo partido. X
- Al cerrar la votación, se actualiza la media de cada jugador que haya recibido votos, una sola vez por partido. X
- Un jugador puede votar únicamente si el partido está finalizado. X
- Un jugador no puede votarse a sí mismo en el partido que haya jugado. X
- Un jugador tiene un único voto por persona en cada partido. X
- Un jugador solamente puede votar a alguien que haya jugado en su partido. X
- El período de votación dura 24 horas una vez finalizado el partido. X
- No se puede hacer un partido de fútbol 7 en una cancha de fútbol 5 y viceversa. X
- Puede haber dos canchas con el mismo nombre, pero no con la misma dirección. X
- Un partido solo se puede crear en una cancha registrada en el sistema. X
- El resultado solo se puede cargar si el partido está finalizado. X
- La cantidad de goles de un equipo no puede ser negativa. X

## Atributos calculados:
- media = media * 0.7 + promedioVotosPartido * 0.3
