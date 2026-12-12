## Restricciones unicidad:
- El nickname en Jugador es único.

## Restricciones dominio:
- Voto y media están entre 1 y 10.

## Restricciones negocio:
- De inicio, cada jugador tiene 5 de media.
- Si el tipo de partido es fútbol 5, el equipo tiene a lo sumo 5 jugadores.
- Cada partido dura 1 hora.
- Cada jugador puede anotarse a un partido únicamente si este está en estado 'Pendiente' y quedan cupos libres.
- Una dirCancha tiene un único partido asociado por fechaHora.
- Un jugador no puede estar en los dos equipos en el mismo partido.
- Al cerrar la votación, se actualiza la media de cada jugador que haya recibido votos.
- Un jugador no puede votarse a sí mismo en el partido que haya jugado.
- Un jugador tiene un único voto por persona en cada partido.
- Un jugador solamente puede votar a alguien que haya jugado en su partido.
- El período de votación dura 24 horas una vez finalizado el partido.
- No se puede hacer un partido de fútbol 7 en una cancha de fútbol 5 y viceversa.
- Puede haber dos canchas con el mismo nombre, pero no con la misma dirección.

## Atributos calculados:
- media = media * 0.7 + promedioVotosPartido * 0.3
