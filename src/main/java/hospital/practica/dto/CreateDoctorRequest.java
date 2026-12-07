package hospital.practica.dto;

import hospital.practica.enums.Consultorio;
import hospital.practica.enums.Especialidad;
import hospital.practica.enums.EstatusDoctor;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record CreateDoctorRequest(
        @NotBlank @Size(max = 80) String nombre,
        @NotBlank @Size(max = 80) String apellido,
        @NotBlank @Size(min = 7, max = 8) String cedulaProfesional,
        @NotNull Especialidad especialidad,
        @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener 10 dígitos") String telefono,
        @NotBlank @Email String email,
        @Min(0) @Max(60) Integer aniosExperiencia,
        Consultorio consultorio,
        @NotNull EstatusDoctor estatus,
        @Valid @NotNull DireccionRequest direccion
) {}
