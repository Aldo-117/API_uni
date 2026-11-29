package hospital.practica.service;

import hospital.practica.entities.doctoresEntity;
import hospital.practica.entities.medicamentosEntity;
import hospital.practica.repositories.doctoresRepository;
import hospital.practica.repositories.medicamentosRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class ServiceAPI {

    private final doctoresRepository doctoresRepository;
    private final medicamentosRepository medicamentosRepository;

    public List<doctoresEntity> listarDoctores() {
        return doctoresRepository.findAll();
    }

    public doctoresEntity buscarDoctorPorId(Long id) {
        return doctoresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado con id: " + id));
    }

    public doctoresEntity crearDoctor(doctoresEntity doctor) {
        doctor.setId_doctor(null);
        return doctoresRepository.save(doctor);
    }

    public doctoresEntity editarDoctor(Long id, doctoresEntity datos) {
        doctoresEntity existente = buscarDoctorPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setCedula_profesional(datos.getCedula_profesional());
        existente.setEspecialidad(datos.getEspecialidad());
        existente.setTelefono(datos.getTelefono());
        existente.setEmail(datos.getEmail());
        existente.setExperiencia(datos.getExperiencia());
        existente.setConsultorio(datos.getConsultorio());
        existente.setEstatus(datos.getEstatus());
        return doctoresRepository.save(existente);
    }

    public void eliminarDoctor(Long id) {
        doctoresEntity existente = buscarDoctorPorId(id);
        doctoresRepository.delete(existente);
    }

    public List<medicamentosEntity> listarMedicamentos() {
        return medicamentosRepository.findAll();
    }

    @Transactional
    public medicamentosEntity buscarMedicamentoPorId(Long id) {
        return medicamentosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento no encontrado con id: " + id));
    }

    public medicamentosEntity crearMedicamento(medicamentosEntity medicamento, Long doctorId) {
        medicamento.setId_medicamento(null);
        if (doctorId != null) {
            doctoresEntity doctor = buscarDoctorPorId(doctorId);
            medicamento.setDoctorReceta(doctor);
        }
        else {
            medicamento.setDoctorReceta(null);
        }
        return medicamentosRepository.save(medicamento);
    }

    public medicamentosEntity editarMedicamento(Long id, medicamentosEntity datos, Long doctorId) {
        medicamentosEntity existente = buscarMedicamentoPorId(id);
        existente.setNombre_comercial(datos.getNombre_comercial());
        existente.setNombre_generico(datos.getNombre_generico());
        existente.setForma_farmaceutica(datos.getForma_farmaceutica());
        existente.setConcentracion(datos.getConcentracion());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        existente.setFecha_caducidad(datos.getFecha_caducidad());
        existente.setRequiere_receta(datos.getRequiere_receta());

        if (doctorId != null) {
            doctoresEntity doctor = buscarDoctorPorId(doctorId);
            existente.setDoctorReceta(doctor);
        }
        else {
            existente.setDoctorReceta(null);
        }
        return medicamentosRepository.save(existente);
    }

    public void eliminarMedicamento(Long id) {
        medicamentosEntity existente = buscarMedicamentoPorId(id);
        medicamentosRepository.delete(existente);
    }
}
