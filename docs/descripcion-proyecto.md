Se quiere crear una aplicación web para gestionar partidos de fútbol 5/7 entre amigos.

La aplicación tiene jugadores, de los cuales se guarda su nickname (único), posición preferida y media de jugador.
Inicialmente los jugadores inician con una media de 5 y va del 1 al 10. La media se guarda con toda su precisión y se muestra redondeada a un dígito después de la coma.

También se pueden crear partidos, de los cuales se asocia un id único autogenerado por el sistema, fecha y hora de inicio, su cancha asociada, el tipo de partido (si es de fútbol 5 o de fútbol 7) y si ya se actualizaron las medias de ese partido.
De las canchas se guarda el nombre de la cancha y la dirección. Una cancha se identifica por su nombre y dirección (sin importar mayúsculas ni espacios al principio o al final), y un partido solo se puede crear en una cancha ya registrada.
Cada partido dura una hora. El estado del partido (pendiente, en curso o finalizado) no se guarda, se calcula a partir de la fecha y hora actual: pendiente antes del inicio, en curso durante la hora de juego y finalizado después.

Cada partido alberga dos equipos y cada equipo alberga 5 o 7 jugadores, dependiendo del tipo de partido.
Cada equipo dentro del partido guarda la cantidad de goles que hizo y los jugadores que jugaron para él. El resultado del partido no se guarda, se obtiene de los goles de cada equipo. Los goles solo se pueden cargar una vez finalizado el partido y no pueden ser negativos.
La cantidad de jugadores anotados no se guarda, se obtiene de los jugadores de cada equipo.

Los jugadores pueden anotarse a los equipos que presenta cada partido.
Cada jugador puede anotarse a un partido únicamente si este está en estado pendiente y quedan cupos libres.
Un jugador no puede estar en los dos equipos del mismo partido.

Cada jugador que participe en un partido, luego de finalizado este, puede calificar a otro jugador que haya jugado ese partido en una escala del 1 al 10. Califica a cada jugador si quiere, sin ser él mismo, y una sola vez por partido.
Se puede votar durante las 24 horas siguientes a la finalización del partido.

Al cerrar la votación se actualiza la media de cada jugador que haya recibido votos, una sola vez por partido:
nuevaMedia = mediaActual × 0.7 + promedioVotosDelPartido × 0.3
Si un jugador no recibe votos, su media no cambia.
Luego se marca en el partido que las medias ya fueron actualizadas, para no aplicarlas dos veces.