package cl.market.negocio_service.producto.dto;

import cl.market.negocio_service.shared.enums.Dominio;
import cl.market.negocio_service.shared.enums.UnidadBase;

public record ProductoResponse (    
    String slug,
    String nombre,
    CategoriaRes categoria,
    UnidadBase unidadBase,
    String ean,
    Boolean activo
) {
    public record CategoriaRes(String slug, String nombreLegible, Dominio dominio) {}
}
