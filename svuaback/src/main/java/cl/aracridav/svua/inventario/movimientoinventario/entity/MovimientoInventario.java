package cl.aracridav.svua.inventario.movimientoinventario.entity;

import java.time.LocalDateTime;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.mantenimiento.repuesto.entity.Repuesto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "movimiento_inventario")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoInventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     @Column(name = "id_movimiento_inventario")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_stock_repuesto", nullable = false, updatable = false)
    private Repuesto repuesto;

    @Enumerated(EnumType.STRING)
    private TipoMovimiento tipo;

    private Integer cantidad;

    private LocalDateTime fecha;

    private String referencia; // Orden, compra, ajuste

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_empresa", nullable = false, updatable = false)
    private Empresa empresa;

}
