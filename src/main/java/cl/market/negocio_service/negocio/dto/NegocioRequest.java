package cl.market.negocio_service.negocio.dto;

import java.util.Set;

import cl.market.negocio_service.shared.enums.Dominio;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record NegocioRequest(

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120)
    String nombre,

    @Size(max = 80)
    String rubro,

    @Pattern(regexp = "^[+0-9()\\-\\s]{7,20}$", message = "Teléfono inválido")
    String telefono,

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 200)
    String direccion,

    @NotNull(message = "La ubicación es obligatoria (lat/lon)")
    @Valid
    UbicacionRequest ubicacion,

    /** JSON con los horarios; la estructura exacta se define en el panel. */
    String horarios,

    @NotEmpty(message = "Indica al menos un dominio")
    Set<Dominio> dominios
) {
    public record UbicacionRequest(
        @NotNull
        @DecimalMin(value = "-90.0", message = "Latitud fuera de rango")
        @DecimalMax(value = "90.0",  message = "Latitud fuera de rango")
        Double lat,

        @NotNull
        @DecimalMin(value = "-180.0", message = "Longitud fuera de rango")
        @DecimalMax(value = "180.0",  message = "Longitud fuera de rango")
        Double lon
    ) {}
}