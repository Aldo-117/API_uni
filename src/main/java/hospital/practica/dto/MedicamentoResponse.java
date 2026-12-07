package hospital.practica.dto;

import hospital.practica.enums.FormaFarmaceutica;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MedicamentoResponse(
        Long id,
        String nombreComercial,
        String nombreGenerico,
        FormaFarmaceutica formaFarmaceutica,
        String concentracion,
        BigDecimal precio,
        Integer stock,
        LocalDate fechaCaducidad,
        Boolean requiereReceta
) {}