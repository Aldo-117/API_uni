package hospital.practica.entities;

import hospital.practica.enums.Consultorio;
import hospital.practica.enums.Especialidad;
import hospital.practica.enums.EstatusDoctor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "doctores")
public class DoctorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_doctor")
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Column(nullable = false, length = 80)
    private String apellido;

    @Column(name = "cedula_profesional", nullable = false, unique = true, length = 20)
    private String cedulaProfesional;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Especialidad especialidad;

    @Column(length = 15)
    private String telefono;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "anios_experiencia")
    private Integer aniosExperiencia;

    @Enumerated(EnumType.STRING)
    private Consultorio consultorio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstatusDoctor estatus;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_direccion")
    private DireccionEntity direccion;

}
