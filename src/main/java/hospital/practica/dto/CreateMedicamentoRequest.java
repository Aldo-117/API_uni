package hospital.practica.dto;

import hospital.practica.enums.FormaFarmaceutica;
import hospital.practica.enums.UnidadConcentracion;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateMedicamentoRequest(
        @NotBlank String nombreComercial,
        @NotBlank String nombreGenerico,
        @NotNull FormaFarmaceutica formaFarmaceutica,
        @DecimalMin("0.0") BigDecimal concentracionValor,
        UnidadConcentracion concentracionUnidad,
        @NotNull @DecimalMin("0.0") BigDecimal precio,
        @NotNull @Min(0) Integer stock,
        @Future LocalDate fechaCaducidad,
        @NotNull Boolean requiereReceta
) {}
