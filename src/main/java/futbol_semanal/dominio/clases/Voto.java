package futbol_semanal.dominio.clases;

import futbol_semanal.excepciones.VotoInvalidoException;

public class Voto {
    private Jugador jugadorVotante;
    private Jugador jugadorVotado;
    private Partido partidoAsociado;
    private int valorVoto;

    public Voto(Jugador jugadorVotante, Jugador jugadorVotado, Partido partidoAsociado, int valorVoto) {
        if (jugadorVotante.equals(jugadorVotado)) {
            throw new VotoInvalidoException("No te podés votar a vos mismo.");
        }
        if (valorVoto < 1 || valorVoto > 10) {
            throw new VotoInvalidoException("El valor del voto debe estar entre 1 y 10.");
        }
        this.jugadorVotante = jugadorVotante;
        this.jugadorVotado = jugadorVotado;
        this.partidoAsociado = partidoAsociado;
        this.valorVoto = valorVoto;
    }

    public int getValorVoto() {
        return valorVoto;
    }

    public Jugador getJugadorVotado() {
        return jugadorVotado;
    }

    public Jugador getJugadorVotante() {
        return jugadorVotante;
    }

    public Partido getPartidoAsociado() {
        return partidoAsociado;
    }

}

