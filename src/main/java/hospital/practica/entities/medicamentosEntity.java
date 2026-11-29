package hospital.practica.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "medicamentos")
public class medicamentosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_medicamento;

    @Column
    private String nombre_comercial;

    @Column
    private String nombre_generico;

    @Column
    private String forma_farmaceutica;

    @Column
    private String concentracion;

    @Column
    private float precio;

    @Column
    private int stock;

    @Column
    private LocalDate fecha_caducidad;

    @Column
    private Boolean requiere_receta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_doctor_receta")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private doctoresEntity doctorReceta;

}