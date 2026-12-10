package dominio;

public class Jugador {
    private String nickname;
    private enumPosiciones posPreferida;
    private float media;

    public String getNickname() {
        return this.nickname;
    }

    public enumPosiciones getPosPreferida() {
        return this.posPreferida;
    }

    public float getMedia() {
        return media;
    }

    public void setMedia(float media) {
        this.media = media;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setPosPreferida(enumPosiciones posPreferida) {
        this.posPreferida = posPreferida;
    }
}

