package dominio.clases;

public class Voto {
    private Jugador jugadorVotante;
    private Jugador jugadorVotado;
    private Partido partidoAsociado;
    private int valorVoto;

    public Voto(Jugador jugadorVotante, Jugador jugadorVotado, Partido partidoAsociado, int valorVoto) {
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

