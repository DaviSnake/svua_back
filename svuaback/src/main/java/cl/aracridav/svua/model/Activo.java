package cl.aracridav.svua.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import cl.aracridav.svua.model.enums.EstadoActivo;
import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "activo")
public class Activo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_activo")
    private Long id;

    @Column(name = "codigo_interno", nullable = false, unique = true, length = 50)
    private String codigoInterno;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_activo", nullable = false)
    private TipoActivo tipoActivo;

    @Column(length = 100)
    private String marca;

    @Column(length = 100)
    private String modelo;

    @Column(name = "numero_serie", length = 100)
    private String numeroSerie;

    @Column(name = "fecha_adquisicion", nullable = false)
    private LocalDate fechaAdquisicion;

    @Column(
        name = "valor_adquisicion",
        nullable = false,
        precision = 15,
        scale = 2
    )
    private BigDecimal valorAdquisicion;

    @Column(name = "vida_util_meses", nullable = false)
    private Integer vidaUtilMeses;

    @Enumerated(EnumType.STRING)
    private EstadoActivo estadoActual;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ubicacion_id", nullable = false, updatable = false)
    private Ubicacion ubicacion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "proveedor_id", nullable = false, updatable = false)
    private Proveedor proveedor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_empresa", nullable = false, updatable = false)
    private Empresa empresa;

    @Column(name = "fecha_baja")
    private LocalDate fechaBaja;

    @Column(name = "motivo_baja", length = 255)
    private String motivoBaja;

    @OneToMany(mappedBy = "activo", cascade = CascadeType.ALL)
    private List<PlanMantenimiento> planesMantenimiento;

    @OneToOne(mappedBy = "activo", cascade = CascadeType.ALL)
    private Depreciacion depreciacion;

    @OneToMany(mappedBy = "activo", cascade = CascadeType.ALL)
    private List<HistorialEstadoActivo> historialEstados;

    @OneToMany(mappedBy = "activo")
    private List<OrdenMantenimiento> ordenesMantenimiento;

}
