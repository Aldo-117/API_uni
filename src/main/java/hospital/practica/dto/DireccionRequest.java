package hospital.practica.dto;

import hospital.practica.enums.Estados;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DireccionRequest (
        @NotNull Estados estado,
        @NotBlank String municipio,
        @NotBlank String colonia,
        @NotBlank String calle,
        @NotBlank String numero,
        @NotBlank @Pattern(regexp = "\\d{5}", message = "El código postal debe tener 5 dígitos") String codigoPostal
) {}
