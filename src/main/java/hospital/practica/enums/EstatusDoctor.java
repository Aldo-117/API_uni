package hospital.practica.enums;

import lombok.Getter;

@Getter
public enum EstatusDoctor implements ConEtiqueta {
    ACTIVO("Activo"),
    INACTIVO("Inactivo"),
    VACACIONES("De vacaciones"),
    LICENCIA("Con licencia");

    private final String etiqueta;

    EstatusDoctor(String etiqueta) { this.etiqueta = etiqueta; }
}
