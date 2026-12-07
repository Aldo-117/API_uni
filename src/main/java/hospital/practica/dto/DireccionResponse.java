package hospital.practica.dto;

import hospital.practica.enums.Estados;

public record DireccionResponse(
        Estados estado,
        String municipio,
        String colonia,
        String calle,
        String numero,
        String codigoPostal
) {}
