package cl.market.negocio_service.inventario.dto;

import java.math.BigDecimal;
import java.time.Instant;

import cl.market.negocio_service.inventario.model.FuenteStock;
import cl.market.negocio_service.shared.enums.UnidadBase;

public record StockResponse(
    String productoSlug,
    BigDecimal cantidad,
    UnidadBase unidad,
    FuenteStock fuente,
    Instant actualizadoEn
) {}