package hospital.practica.repositories;

import hospital.practica.entities.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {
    boolean existsByCedulaProfesional(String cedulaProfesional);
    boolean existsByEmail(String email);
    boolean existsByCedulaProfesionalAndIdNot(String cedulaProfesional, Long id);
    boolean existsByEmailAndIdNot(String email, Long id);
}
