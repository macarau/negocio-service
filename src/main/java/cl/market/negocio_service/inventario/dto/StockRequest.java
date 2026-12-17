package cl.market.negocio_service.inventario.dto;

import java.math.BigDecimal;

import cl.market.negocio_service.inventario.model.FuenteStock;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record StockRequest(
    @NotNull @DecimalMin(value = "0.0", inclusive = true, message = "El stock no puede ser negativo")
    BigDecimal cantidad,

    @NotNull FuenteStock fuente
) {}