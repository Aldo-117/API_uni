package hospital.practica.dto;

import hospital.practica.enums.Consultorio;
import hospital.practica.enums.Especialidad;
import hospital.practica.enums.EstatusDoctor;

public record DoctorResponse(
        Long id,
        String nombre,
        String apellido,
        String nombreCompleto,
        String cedulaProfesional,
        Especialidad especialidad,
        String telefono,
        String email,
        Integer aniosExperiencia,
        Consultorio consultorio,
        EstatusDoctor estatus,
        DireccionResponse direccion
) {}
