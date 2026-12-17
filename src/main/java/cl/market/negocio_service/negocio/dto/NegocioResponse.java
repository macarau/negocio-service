package cl.market.negocio_service.negocio.dto;

import java.time.Instant;
import java.util.Set;
import cl.market.negocio_service.shared.enums.Dominio;

public record NegocioResponse(
    String slug,
    String nombre,
    String rubro,
    String telefono,
    String direccion,
    UbicacionRes ubicacion,
    String horarios,
    Set<Dominio> dominios,
    Boolean activo,
    Instant actualizadoEn
) {
    public record UbicacionRes(Double lat, Double lon) {}
}