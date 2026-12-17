package cl.market.negocio_service.negocio.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.locationtech.jts.geom.Point;

import cl.market.negocio_service.shared.enums.Dominio;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "negocio")
@Getter @Setter
public class Negocio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(nullable = false)
    private String nombre;

    private String rubro;

    private String telefono;

    private String direccion;

    /* Punto geográfico WGS84 (SRID 4326). X = longitud, Y = latitud.
     * Construir SIEMPRE con Coordenadas.punto(lat, lon) para no confundir el orden.
     */
    @Column(nullable = false, columnDefinition = "geography(Point,4326)")
    private Point ubicacion;

    @Column(columnDefinition = "jsonb")
    private String horarios;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "negocio_dominio", joinColumns = @JoinColumn(name = "negocio_id"))
    @Column(name = "dominio", length = 10)
    @Enumerated(EnumType.STRING)
    private Set<Dominio> dominios = new HashSet<>();

    @Column(nullable = false)
    private Boolean activo;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;
}