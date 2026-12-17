package cl.market.negocio_service.producto.dto;

import cl.market.negocio_service.shared.enums.Dominio;
import cl.market.negocio_service.shared.enums.UnidadBase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProductoRequest(    
    
    @NotBlank @Size(max = 120)
    String nombre,

    @NotNull(message = "Indica la categoría")
    @Pattern(regexp = "^[a-z0-9-]+$", message = "Categoría inválida (usa su slug)")
    String categoriaSlug,

    @NotNull(message = "Indica el dominio de la categoría")
    Dominio dominio,

    @NotNull
    UnidadBase unidadBase,

    @Size(max = 14) @Pattern(regexp = "^[0-9]*$", message = "EAN inválido")
    String ean
) {}