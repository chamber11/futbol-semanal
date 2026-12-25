package futbol_semanal.persistencia;

import futbol_semanal.dominio.clases.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JugadorRepository extends JpaRepository<Jugador, String> {
    Boolean existsByNicknameIgnoreCase(String nickname);
}
