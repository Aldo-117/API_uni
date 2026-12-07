package hospital.practica.dto;

import hospital.practica.enums.FormaFarmaceutica;
import hospital.practica.enums.UnidadConcentracion;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MedicamentoResponse(
        Long id,
        String nombreComercial,
        String nombreGenerico,
        FormaFarmaceutica formaFarmaceutica,
        String concentracion,
        BigDecimal concentracionValor,
        UnidadConcentracion concentracionUnidad,
        BigDecimal precio,
        Integer stock,
        LocalDate fechaCaducidad,
        Boolean requiereReceta
) {}