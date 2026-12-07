package hospital.practica.repositories;

import hospital.practica.entities.RecetaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecetaRepository extends JpaRepository<RecetaEntity, Long> {
    List<RecetaEntity> findByDoctorId(Long id);
    List<RecetaEntity> findByMedicamentoIdMedicamento(Long idMedicamento);
    boolean existsByMedicamentoIdMedicamento(Long idMedicamento);
}
