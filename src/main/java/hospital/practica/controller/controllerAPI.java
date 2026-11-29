package hospital.practica.controller;

import hospital.practica.entities.doctoresEntity;
import hospital.practica.entities.medicamentosEntity;
import hospital.practica.service.ServiceAPI;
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
    public List<doctoresEntity> listarDoctores() {
        return serviceAPI.listarDoctores();
    }

    @GetMapping("/doctores/{id}")
    public ResponseEntity<doctoresEntity> obtenerDoctor(@PathVariable Long id) {
        return ResponseEntity.ok(serviceAPI.buscarDoctorPorId(id));
    }

    @PostMapping("/doctores")
    public ResponseEntity<doctoresEntity> crearDoctor(@RequestBody doctoresEntity doctor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceAPI.crearDoctor(doctor));
    }

    @PutMapping("/doctores/{id}")
    public ResponseEntity<doctoresEntity> editarDoctor(@PathVariable Long id,
                                                       @RequestBody doctoresEntity doctor) {
        return ResponseEntity.ok(serviceAPI.editarDoctor(id, doctor));
    }

    @DeleteMapping("/doctores/{id}")
    public ResponseEntity<Void> eliminarDoctor(@PathVariable Long id) {
        serviceAPI.eliminarDoctor(id);
        return ResponseEntity.noContent().build();
    }



    @GetMapping("/medicamentos")
    public List<medicamentosEntity> listarMedicamentos() {
        return serviceAPI.listarMedicamentos();
    }

    @GetMapping("/medicamentos/{id}")
    public ResponseEntity<medicamentosEntity> obtenerMedicamento(@PathVariable Long id) {
        return ResponseEntity.ok(serviceAPI.buscarMedicamentoPorId(id));
    }

    @PostMapping("/medicamentos")
    public ResponseEntity<medicamentosEntity> crearMedicamento(@RequestBody medicamentosEntity medicamento,
                                                               @RequestParam(required = false) Long doctorId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(serviceAPI.crearMedicamento(medicamento, doctorId));
    }

    @PutMapping("/medicamentos/{id}")
    public ResponseEntity<medicamentosEntity> editarMedicamento(@PathVariable Long id,
                                                                @RequestBody medicamentosEntity medicamento,
                                                                @RequestParam(required = false) Long doctorId) {
        return ResponseEntity.ok(serviceAPI.editarMedicamento(id, medicamento, doctorId));
    }

    @DeleteMapping("/medicamentos/{id}")
    public ResponseEntity<Void> eliminarMedicamento(@PathVariable Long id) {
        serviceAPI.eliminarMedicamento(id);
        return ResponseEntity.noContent().build();
    }
}