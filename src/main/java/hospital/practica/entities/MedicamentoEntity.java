package hospital.practica.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import hospital.practica.enums.FormaFarmaceutica;
import hospital.practica.enums.UnidadConcentracion;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "medicamentos")
public class MedicamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medicamento")
    private Long idMedicamento;

    @Column(name = "nombre_comercial", nullable = false)
    private String nombreComercial;

    @Column(name = "nombre_generico", nullable = false)
    private String nombreGenerico;

    @Enumerated(EnumType.STRING)
    @Column(name = "forma_farmaceutica", nullable = false)
    private FormaFarmaceutica formaFarmaceutica;

    @Column(name = "concentracion_valor", precision = 10, scale = 2)
    private BigDecimal concentracionValor;

    @Enumerated(EnumType.STRING)
    @Column(name = "concentracion_unidad")
    private UnidadConcentracion concentracionUnidad;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer stock;

    @Column(name = "fecha_caducidad")
    private LocalDate fechaCaducidad;

    @Column(name = "requiere_receta", nullable = false)
    private Boolean requiereReceta;

}