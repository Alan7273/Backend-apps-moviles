package cl.vitairos.checkins;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
@Table(name = "checkins")
public class CheckIn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String usuarioEmail;

    @Min(1) @Max(5)
    private int animo;

    @Size(max = 100)
    private String categoria;

    @Size(max = 500)
    @Column(length = 500)
    private String etiquetas = "";

    @Min(1) @Max(5)
    private Integer energia;

    @Size(max = 2000)
    @Column(length = 2000)
    private String nota = "";

    @Size(max = 500)
    @Column(length = 500)
    private String actividad = "";

    private long fecha;

    private Long actualizadoEn;
}
