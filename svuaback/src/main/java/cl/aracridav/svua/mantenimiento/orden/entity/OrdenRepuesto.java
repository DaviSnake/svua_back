package cl.aracridav.svua.mantenimiento.orden.entity;

import java.math.BigDecimal;

import cl.aracridav.svua.mantenimiento.repuesto.entity.Repuesto;
import cl.aracridav.svua.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name = "orden_repuesto")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenRepuesto extends BaseEntity {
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

    private Integer cantidad;

    private BigDecimal costoUnitario;

    private BigDecimal costoTotal;
}
