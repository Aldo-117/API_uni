package hospital.practica.dto;

import java.time.LocalDate;

public record RecetaResponse(
        Long id,
        Long idDoctor,
        String doctor,
        Long idMedicamento,
        String medicamento,
        LocalDate fechaEmision,
        String dosis,
        Integer duracionDias,
        Integer cantidad
) {}
