package cl.market.negocio_service.inventario.model;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inventario")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Inventario {
    @Id
    @Column(name = "producto_id")
    private Long productoId;

    @Column(name = "cantidad_disponible", nullable = false, precision = 12, scale = 3)
    private BigDecimal cantidadDisponible;

    @Column(name = "actualizado_en", nullable = false)
    private Instant actualizadoEn;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FuenteStock fuente;    
}
