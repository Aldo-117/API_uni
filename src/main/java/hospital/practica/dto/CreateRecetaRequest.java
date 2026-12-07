package hospital.practica.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateRecetaRequest(
        @NotNull Long id,
        @NotNull Long idMedicamento,
        @NotBlank String dosis,
        @Min(1) Integer duracionDias,
        @NotNull @Min(1) Integer cantidad
) {}
