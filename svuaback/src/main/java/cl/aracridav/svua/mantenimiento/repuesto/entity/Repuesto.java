package cl.aracridav.svua.mantenimiento.repuesto.entity;

import java.math.BigDecimal;

import cl.aracridav.svua.empresa.entity.Empresa;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "repuesto")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Repuesto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_repuesto")
    private Long id;

    @Column(nullable = false)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal costoUnitario;

    @Column(nullable = false)
    private Integer stockMinimo;

    @Column(nullable = false)
    private Boolean activo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_empresa", nullable = false, updatable = false)
    private Empresa empresa;

}
