package hospital.practica.entities;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@Builder
@Table(name = "direccion")
@AllArgsConstructor
@NoArgsConstructor
public class direccionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String estado;
    @Column
    private String municipio;
    @Column
    private String colonia;
    @Column
    private String calle;
    @Column
    private String numero;
    @Column
    private String CP;
}
