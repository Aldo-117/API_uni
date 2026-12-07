package hospital.practica.enums;

import lombok.Getter;

@Getter
public enum FormaFarmaceutica implements ConEtiqueta {
    TABLETA("Tableta"),
    CAPSULA("Cápsula"),
    JARABE("Jarabe"),
    INYECTABLE("Inyectable"),
    SUSPENSION("Suspensión"),
    CREMA("Crema"),
    GOTAS("Gotas"),
    SUPOSITORIO("Supositorio");

    private final String etiqueta;

    FormaFarmaceutica(String etiqueta) { this.etiqueta = etiqueta; }
}
