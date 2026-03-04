package cl.aracridav.svua.mantenimiento.orden.entity;

import java.math.BigDecimal;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.mantenimiento.repuesto.entity.Repuesto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "orden_repuesto")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenRepuesto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_orden_repuesto")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_orden", nullable = false, updatable = false)
    private OrdenMantenimiento orden;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_repuesto", nullable = false, updatable = false)
    private Repuesto repuesto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_empresa", nullable = false, updatable = false)
    private Empresa empresa;

    private Integer cantidad;

    private BigDecimal costoUnitario;

    private BigDecimal costoTotal;
}
