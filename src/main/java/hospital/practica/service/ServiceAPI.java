package hospital.practica.service;

import hospital.practica.dto.*;
import hospital.practica.entities.*;
import hospital.practica.enums.ConEtiqueta;
import hospital.practica.enums.EstatusDoctor;
import hospital.practica.exception.NotFoundException;
import hospital.practica.repositories.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class ServiceAPI {

    private final DoctorRepository doctorRepository;
    private final MedicamentoRepository medicamentoRepository;
    private final RecetaRepository recetaRepository;

    @Transactional
    public List<DoctorResponse> listarDoctores() {
        return doctorRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public DoctorResponse obtenerDoctor(Long id) {
        return toResponse(buscarDoctor(id));
    }

    public DoctorResponse crearDoctor(CreateDoctorRequest request) {
        if (doctorRepository.existsByCedulaProfesional(request.cedulaProfesional())) {
            throw new IllegalArgumentException("Ya existe un doctor con esa cédula profesional");
        }
        if (doctorRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Ya existe un doctor con ese email");
        }
        DoctorEntity doctor = new DoctorEntity();
        copiarDatos(request, doctor);
        return toResponse(doctorRepository.save(doctor));
    }

    public DoctorResponse editarDoctor(Long id, CreateDoctorRequest request) {
        DoctorEntity doctor = buscarDoctor(id);
        if (doctorRepository.existsByCedulaProfesionalAndIdNot(request.cedulaProfesional(), id)) {
            throw new IllegalArgumentException("Ya existe otro doctor con esa cédula profesional");
        }
        if (doctorRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new IllegalArgumentException("Ya existe otro doctor con ese email");
        }
        copiarDatos(request, doctor);
        return toResponse(doctorRepository.save(doctor));
    }

    private DoctorEntity buscarDoctor(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor no encontrado con id: " + id));
    }

    private void copiarDatos(CreateDoctorRequest r, DoctorEntity d) {
        d.setNombre(r.nombre());
        d.setApellido(r.apellido());
        d.setCedulaProfesional(r.cedulaProfesional());
        d.setEspecialidad(r.especialidad());
        d.setTelefono(r.telefono());
        d.setEmail(r.email());
        d.setAniosExperiencia(r.aniosExperiencia());
        d.setConsultorio(r.consultorio());
        d.setEstatus(r.estatus());

        DireccionEntity dir = d.getDireccion() != null ? d.getDireccion() : new DireccionEntity();
        dir.setEstado(r.direccion().estado());
        dir.setMunicipio(r.direccion().municipio());
        dir.setColonia(r.direccion().colonia());
        dir.setCalle(r.direccion().calle());
        dir.setNumero(r.direccion().numero());
        dir.setCodigoPostal(r.direccion().codigoPostal());
        d.setDireccion(dir);
    }

    private DoctorResponse toResponse(DoctorEntity d) {
        DireccionEntity x = d.getDireccion();
        DireccionResponse dir = new DireccionResponse(x.getEstado(), x.getMunicipio(),
                x.getColonia(), x.getCalle(), x.getNumero(), x.getCodigoPostal());

        return new DoctorResponse(
                d.getId(), d.getNombre(), d.getApellido(),
                d.getNombre() + " " + d.getApellido(),
                d.getCedulaProfesional(), d.getEspecialidad(), d.getTelefono(), d.getEmail(),
                d.getAniosExperiencia(), d.getConsultorio(), d.getEstatus(), dir);
    }


    @Transactional
    public List<MedicamentoResponse> listarMedicamentos() {
        return medicamentoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public MedicamentoResponse obtenerMedicamento(Long id) {
        return toResponse(buscarMedicamento(id));
    }

    public MedicamentoResponse crearMedicamento(CreateMedicamentoRequest request) {
        MedicamentoEntity m = new MedicamentoEntity();
        copiarDatos(request, m);
        return toResponse(medicamentoRepository.save(m));
    }

    public MedicamentoResponse editarMedicamento(Long id, CreateMedicamentoRequest request) {
        MedicamentoEntity m = buscarMedicamento(id);
        copiarDatos(request, m);
        return toResponse(medicamentoRepository.save(m));
    }

    private MedicamentoEntity buscarMedicamento(Long id) {
        return medicamentoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Medicamento no encontrado con id: " + id));
    }

    private void copiarDatos(CreateMedicamentoRequest r, MedicamentoEntity m) {
        m.setNombreComercial(r.nombreComercial());
        m.setNombreGenerico(r.nombreGenerico());
        m.setFormaFarmaceutica(r.formaFarmaceutica());
        m.setConcentracionValor(r.concentracionValor());
        m.setConcentracionUnidad(r.concentracionUnidad());
        m.setPrecio(r.precio());
        m.setStock(r.stock());
        m.setFechaCaducidad(r.fechaCaducidad());
        m.setRequiereReceta(r.requiereReceta());
    }

    private MedicamentoResponse toResponse(MedicamentoEntity m) {
        String concentracion = null;
        if (m.getConcentracionValor() != null && m.getConcentracionUnidad() != null) {
            concentracion = m.getConcentracionValor().stripTrailingZeros().toPlainString()
                    + " " + m.getConcentracionUnidad().getEtiqueta();
        }
        return new MedicamentoResponse(
                m.getIdMedicamento(), m.getNombreComercial(), m.getNombreGenerico(),
                m.getFormaFarmaceutica(), concentracion,
                m.getConcentracionValor(), m.getConcentracionUnidad(),
                m.getPrecio(), m.getStock(), m.getFechaCaducidad(), m.getRequiereReceta());
    }


    public RecetaResponse crearReceta(CreateRecetaRequest request) {
        DoctorEntity doctor = buscarDoctor(request.id());
        if (doctor.getEstatus() != EstatusDoctor.ACTIVO) {
            throw new IllegalStateException("El doctor no está activo y no puede emitir recetas");
        }

        MedicamentoEntity medicamento = buscarMedicamento(request.idMedicamento());
        if (medicamento.getStock() < request.cantidad()) {
            throw new IllegalStateException("Stock insuficiente. Disponible: " + medicamento.getStock());
        }

        RecetaEntity receta = new RecetaEntity();
        receta.setDoctor(doctor);
        receta.setMedicamento(medicamento);
        receta.setFechaEmision(LocalDate.now());
        receta.setDosis(request.dosis());
        receta.setDuracionDias(request.duracionDias());
        receta.setCantidad(request.cantidad());

        medicamento.setStock(medicamento.getStock() - request.cantidad());

        return toResponse(recetaRepository.save(receta));
    }

    @Transactional
    public List<RecetaResponse> listarRecetasDeDoctor(Long id) {
        buscarDoctor(id);
        return recetaRepository.findByDoctorId(id).stream()
                .map(this::toResponse)
                .toList();
    }

    public void eliminarDoctor(Long id) {
        DoctorEntity doctor = buscarDoctor(id);
        List<RecetaEntity> recetas = recetaRepository.findByDoctorId(id);
        for (RecetaEntity r : recetas) {
            MedicamentoEntity m = r.getMedicamento();
            m.setStock(m.getStock() + r.getCantidad());
        }
        recetaRepository.deleteAll(recetas);
        doctorRepository.delete(doctor);
    }

    public void eliminarMedicamento(Long id) {
        MedicamentoEntity medicamento = buscarMedicamento(id);
        recetaRepository.deleteAll(recetaRepository.findByMedicamentoIdMedicamento(id));
        medicamentoRepository.delete(medicamento);
    }

    @Transactional
    public List<RecetaResponse> listarRecetas() {
        return recetaRepository.findAll().stream().map(this::toResponse).toList();
    }

    public void eliminarReceta(Long id) {
        RecetaEntity receta = recetaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Receta no encontrada con id: " + id));
        MedicamentoEntity m = receta.getMedicamento();
        m.setStock(m.getStock() + receta.getCantidad());
        recetaRepository.delete(receta);
    }

    private RecetaResponse toResponse(RecetaEntity r) {
        return new RecetaResponse(
                r.getId(),
                r.getDoctor().getId(),
                r.getDoctor().getNombre() + " " + r.getDoctor().getApellido(),
                r.getMedicamento().getIdMedicamento(),
                r.getMedicamento().getNombreComercial(),
                r.getFechaEmision(),
                r.getDosis(),
                r.getDuracionDias(),
                r.getCantidad());
    }

    public <E extends Enum<E> & ConEtiqueta> List<CatalogoItem> catalogo(Class<E> tipo) {
        return Arrays.stream(tipo.getEnumConstants())
                .map(e -> new CatalogoItem(e.name(), e.getEtiqueta()))
                .toList();
    }
}
