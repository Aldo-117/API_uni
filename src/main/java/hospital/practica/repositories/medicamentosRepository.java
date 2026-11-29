package hospital.practica.repositories;

import hospital.practica.entities.medicamentosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface medicamentosRepository extends JpaRepository<medicamentosEntity, Long> {
}
