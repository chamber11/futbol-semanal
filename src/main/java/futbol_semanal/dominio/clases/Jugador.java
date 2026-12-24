package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.excepciones.NicknameInvalidoException;
import jakarta.persistence.*;

@Entity
@Table(name = "jugadores")
public class Jugador {
    @Id
    @Column(name = "nickname")
    private String nickname;

    @Column(name = "pos_preferida")
    @Enumerated(EnumType.STRING)
    private EnumPosiciones posPreferida;

    @Column(name = "media")
    private double media;

    protected Jugador() {}

    private boolean nicknameValido(String nickname) {
        String lowerNickname = nickname.toLowerCase();
        return lowerNickname.matches("[a-zA-Z0-9]{3,20}");
    }

    void actualizarMedia(double valor) {
        media = media * 0.7 + valor * 0.3;
    }

    public Jugador(String nickname, EnumPosiciones posPreferida) throws NicknameInvalidoException {
        if (nicknameValido(nickname)) {
            this.nickname = nickname;
            this.posPreferida = posPreferida;
            this.media = 5;
        }
        else {
            if (nickname.length() < 3) {
                throw new NicknameInvalidoException("El nickname tiene que tener al menos tres caracteres.");
            }
            else if (nickname.length() > 20) {
                throw new NicknameInvalidoException("El nickname es muy largo.");
            }
            else {
                throw new NicknameInvalidoException("El nickname tiene caracteres inválidos.");
            }
        }
    }

    public String getNickname() {
        return nickname;
    }

    public EnumPosiciones getPosPreferida() {
        return posPreferida;
    }

    public double getMedia() {
        return media;
    }

}

