package dominio.clases;

import dominio.enums.EnumPosiciones;

public class Jugador {
    private String nickname;
    private EnumPosiciones posPreferida;
    private float media;

    public Jugador(String nickname, EnumPosiciones posPreferida) {
        this.nickname = nickname;
        this.posPreferida = posPreferida;
        this.media = 5;
    }

    public String getNickname() {
        return this.nickname;
    }

    public EnumPosiciones getPosPreferida() {
        return this.posPreferida;
    }

    public float getMedia() {
        return media;
    }

}

