package hospital.practica.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "doctores")
public class doctoresEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_doctor;

    @Column
    private String nombre;

    @Column
    private String apellido;

    @Column
    private String cedula_profesional;

    @Column
    private String especialidad;

    @Column
    private String telefono;

    @Column
    private String email;

    @Column
    private Integer experiencia;

    @Column
    private String consultorio;

    @Column
    private String estatus;

}
