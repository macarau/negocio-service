package cl.market.negocio_service.precio.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

public record PrecioRequest(
    @NotNull @DecimalMin(value = "0.01", message = "El precio debe ser positivo")
    @Digits(integer = 10, fraction = 2)
    BigDecimal valor
) {}