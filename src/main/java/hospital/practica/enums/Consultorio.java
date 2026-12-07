package hospital.practica.enums;

import lombok.Getter;

@Getter
public enum Consultorio implements ConEtiqueta {
    C101("Consultorio 101 - Planta baja"),
    C102("Consultorio 102 - Planta baja"),
    C201("Consultorio 201 - Piso 2"),
    C202("Consultorio 202 - Piso 2"),
    C301("Consultorio 301 - Piso 3");

    private final String etiqueta;

    Consultorio(String etiqueta) { this.etiqueta = etiqueta; }
}
