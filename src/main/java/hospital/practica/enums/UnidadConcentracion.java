package hospital.practica.enums;

import lombok.Getter;

@Getter
public enum UnidadConcentracion implements ConEtiqueta{
    MG("mg"),
    G("g"),
    MCG("mcg"),
    ML("ml"),
    UI("UI"),
    PORCENTAJE("%");

    private final String etiqueta;

    UnidadConcentracion(String etiqueta) { this.etiqueta = etiqueta; }
}
