package futbol_semanal.persistencia;

import futbol_semanal.dominio.clases.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JugadorRepository extends JpaRepository<Jugador, String> {
    boolean existsByNicknameIgnoreCase(String nickname);
    Optional<Jugador> findByNicknameIgnoreCase(String nickname);
}
