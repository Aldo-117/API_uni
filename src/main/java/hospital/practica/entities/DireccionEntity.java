package hospital.practica.entities;

import hospital.practica.enums.Estados;
import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@Builder
@Table(name = "direcciones")
@AllArgsConstructor
@NoArgsConstructor
public class DireccionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estados estado;

    @Column(nullable = false)
    private String municipio;

    @Column(nullable = false)
    private String colonia;

    @Column(nullable = false)
    private String calle;

    @Column(nullable = false)
    private String numero;

    @Column(name = "codigo_postal", nullable = false, length = 5)
    private String codigoPostal;
}
