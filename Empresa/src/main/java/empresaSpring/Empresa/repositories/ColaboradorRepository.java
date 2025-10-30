package empresaSpring.Empresa.repositories;

import empresaSpring.Empresa.entities.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorRepository extends JpaRepository<Colaborador, Long> {

}
