package cl.market.negocio_service.precio.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record PrecioResponse(
    String productoSlug,
    BigDecimal valor,
    Instant vigenteDesde
) {}