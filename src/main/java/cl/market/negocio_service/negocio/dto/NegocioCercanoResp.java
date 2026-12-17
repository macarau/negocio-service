package cl.market.negocio_service.negocio.dto;

public record NegocioCercanoResp (
    String slug,
    String nombre,
    String rubro,
    Double lat,
    Double lon,
    Double distanciaMetros // Metros desde el punto de búsqueda, el frontend decide si muestra km
) {}