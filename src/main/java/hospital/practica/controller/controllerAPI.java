package hospital.practica.controller;

import hospital.practica.dto.*;
import hospital.practica.enums.*;
import hospital.practica.exception.NotFoundException;
import hospital.practica.service.ServiceAPI;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/practica")
@AllArgsConstructor
public class controllerAPI {
    private final ServiceAPI serviceAPI;

    @GetMapping("/doctores")
    public List<DoctorResponse> listarDoctores() {
        return serviceAPI.listarDoctores();
    }

    @GetMapping("/doctores/{id}")
    public ResponseEntity<DoctorResponse> obtenerDoctor(@PathVariable Long id) {
        return ResponseEntity.ok(serviceAPI.obtenerDoctor(id));
    }

    @PostMapping("/doctores")
    public ResponseEntity<DoctorResponse> crearDoctor(@Valid @RequestBody CreateDoctorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceAPI.crearDoctor(request));
    }

    @PutMapping("/doctores/{id}")
    public ResponseEntity<DoctorResponse> editarDoctor(@PathVariable Long id,
                                                       @Valid @RequestBody CreateDoctorRequest request) {
        return ResponseEntity.ok(serviceAPI.editarDoctor(id, request));
    }

    @DeleteMapping("/doctores/{id}")
    public ResponseEntity<Void> eliminarDoctor(@PathVariable Long id) {
        serviceAPI.eliminarDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctores/{id}/recetas")
    public List<RecetaResponse> recetasDeDoctor(@PathVariable Long id) {
        return serviceAPI.listarRecetasDeDoctor(id);
    }


    @GetMapping("/medicamentos")
    public List<MedicamentoResponse> listarMedicamentos() {
        return serviceAPI.listarMedicamentos();
    }

    @GetMapping("/medicamentos/{id}")
    public ResponseEntity<MedicamentoResponse> obtenerMedicamento(@PathVariable Long id) {
        return ResponseEntity.ok(serviceAPI.obtenerMedicamento(id));
    }

    @PostMapping("/medicamentos")
    public ResponseEntity<MedicamentoResponse> crearMedicamento(
            @Valid @RequestBody CreateMedicamentoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceAPI.crearMedicamento(request));
    }

    @PutMapping("/medicamentos/{id}")
    public ResponseEntity<MedicamentoResponse> editarMedicamento(
            @PathVariable Long id,
            @Valid @RequestBody CreateMedicamentoRequest request) {
        return ResponseEntity.ok(serviceAPI.editarMedicamento(id, request));
    }

    @DeleteMapping("/medicamentos/{id}")
    public ResponseEntity<Void> eliminarMedicamento(@PathVariable Long id) {
        serviceAPI.eliminarMedicamento(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/recetas")
    public ResponseEntity<RecetaResponse> crearReceta(@Valid @RequestBody CreateRecetaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceAPI.crearReceta(request));
    }

    @GetMapping("/recetas")
    public List<RecetaResponse> listarRecetas() {
        return serviceAPI.listarRecetas();
    }

    @DeleteMapping("/recetas/{id}")
    public ResponseEntity<Void> eliminarReceta(@PathVariable Long id) {
        serviceAPI.eliminarReceta(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/catalogos/{nombre}")
    public List<CatalogoItem> catalogo(@PathVariable String nombre) {
        return switch (nombre) {
            case "estados" -> serviceAPI.catalogo(Estados.class);
            case "especialidades" -> serviceAPI.catalogo(Especialidad.class);
            case "consultorios" -> serviceAPI.catalogo(Consultorio.class);
            case "estatus-doctor" -> serviceAPI.catalogo(EstatusDoctor.class);
            case "formas-farmaceuticas" -> serviceAPI.catalogo(FormaFarmaceutica.class);
            case "unidades" -> serviceAPI.catalogo(UnidadConcentracion.class);
            default -> throw new NotFoundException("Catálogo no existe: " + nombre);
        };
    }
}