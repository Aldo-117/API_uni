package hospital.practica.repositories;

import hospital.practica.entities.doctoresEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface doctoresRepository extends JpaRepository<doctoresEntity, Long> {
}
