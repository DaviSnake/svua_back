package cl.aracridav.svua.mantenimiento.plan.entity;

import java.time.LocalDate;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "plan_mantenimiento")
public class PlanMantenimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_mantenimiento", nullable = false)
    private TipoMantenimiento tipoMantenimiento;

    @Column(name = "frecuencia_dias", nullable = false)
    private Integer frecuenciaDias;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "esta_activo", nullable = false)
    private Boolean estaActivo;

    @Column(name = "ultima_ejecucion")
    private LocalDate ultimaEjecucion;

    @Column(name = "proxima_ejecucion")
    private LocalDate proximaEjecucion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_activo", nullable = false, updatable = false)
    private Activo activo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_empresa", nullable = false, updatable = false)
    private Empresa empresa;
}
