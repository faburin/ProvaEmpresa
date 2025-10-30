package empresaSpring.Empresa.repositories;

import empresaSpring.Empresa.entities.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CargoRepository extends JpaRepository<Cargo, Long> {

}
