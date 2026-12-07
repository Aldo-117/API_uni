package hospital.practica.enums;

import lombok.Getter;

@Getter
public enum Especialidad implements ConEtiqueta {
    MEDICINA_GENERAL("Medicina general"),
    CARDIOLOGIA("Cardiología"),
    PEDIATRIA("Pediatría"),
    DERMATOLOGIA("Dermatología"),
    GINECOLOGIA("Ginecología"),
    NEUROLOGIA("Neurología"),
    TRAUMATOLOGIA("Traumatología"),
    OFTALMOLOGIA("Oftalmología");

    private final String etiqueta;

    Especialidad(String etiqueta) { this.etiqueta = etiqueta; }
}
