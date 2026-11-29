package hospital.practica.dto;

import hospital.practica.entities.direccionEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CreateDoctoresRequest {
    private String nombre;
    private String apellido;
    private String cedula_profecional;
    private String especialidad;
    private String telefono;
    private String email;
    private String experiencia;
    private String consultorio;
    private String status;
    private direccionEntity direccion;
}
