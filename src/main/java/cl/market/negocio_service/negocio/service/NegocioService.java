package cl.market.negocio_service.negocio.service;

import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import cl.market.negocio_service.negocio.dto.NegocioCercanoResp;
import cl.market.negocio_service.negocio.dto.NegocioRequest;
import cl.market.negocio_service.negocio.dto.NegocioResponse;
import cl.market.negocio_service.negocio.model.Negocio;
import cl.market.negocio_service.negocio.repository.NegocioRepository;
import cl.market.negocio_service.negocio.repository.NegocioRepository.NegocioCercano;
import cl.market.negocio_service.shared.enums.Dominio;
import cl.market.negocio_service.shared.exceptions.NotFoundException;
import cl.market.negocio_service.shared.utilidades.Coordenadas;
import cl.market.negocio_service.shared.utilidades.Slugs;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NegocioService {

    private static final double RADIO_MAXIMO_KM = 50.0;

    private final NegocioRepository repo;

    @Transactional
    public NegocioResponse crear(NegocioRequest req) {
        Negocio n = new Negocio();
        aplicarCambios(n, req);
        n.setActivo(true);
        n.setSlug(slugDisponible(req.nombre()));
        return aResponse(repo.save(n));
    }

    @Transactional(readOnly = true)
    public NegocioResponse obtenerPorSlug(String slug) {
        return aResponse(buscarPorSlug(slug));
    }

    @Transactional(readOnly = true)
    public List<NegocioCercanoResp> buscarCercanos(double lat, double lon, double radioKm, Dominio dominio) {
        double radioMetros = Math.min(Math.max(radioKm, 0.1), RADIO_MAXIMO_KM) * 1000;
        String dominioFiltro = (dominio == null) ? null : dominio.name();
        return repo.buscarCercanos(lat, lon, radioMetros, dominioFiltro)
                .stream()
                .map(this::aCercanoRes)
                .toList();
    }

    @Transactional
    public NegocioResponse actualizar(String slug, NegocioRequest req) {
        Negocio n = buscarPorSlug(slug);
        aplicarCambios(n, req);
        return aResponse(n);
    }

    @Transactional
    public void desactivar(String slug) {
        buscarPorSlug(slug).setActivo(false);
    }

    // Privados
    private Negocio buscarPorSlug(String slug) {
        return repo.findBySlug(slug).orElseThrow(() -> new NotFoundException("Negocio no encontrado: " + slug));
    }

    private void aplicarCambios(Negocio n, NegocioRequest req) {
        n.setNombre(req.nombre().trim());
        n.setRubro(StringUtils.hasText(req.rubro()) ? req.rubro().trim() : null);
        n.setTelefono(req.telefono());
        n.setDireccion(req.direccion());
        n.setHorarios(req.horarios());
        n.setDominios(Set.copyOf(req.dominios()));
        n.setUbicacion(Coordenadas.punto(req.ubicacion().lat(), req.ubicacion().lon()));
    }

    private String slugDisponible(String nombre) {
        String base = Slugs.generar(nombre);
        String candidato = base;
        int sufijo = 2;
        while (repo.existsBySlug(candidato)) {
            candidato = base + "-" + sufijo++;
        }
        return candidato;
    }

    // Mappers
    private NegocioResponse aResponse(Negocio n) {
        return new NegocioResponse(
                n.getSlug(), n.getNombre(), n.getRubro(), n.getTelefono(), n.getDireccion(),
                new NegocioResponse.UbicacionRes(
                        Coordenadas.lat(n.getUbicacion()),
                        Coordenadas.lon(n.getUbicacion())),
                        n.getHorarios(), n.getDominios(), n.getActivo(), n.getUpdatedAt());
    }

    private NegocioCercanoResp aCercanoRes(NegocioCercano c) {
        return new NegocioCercanoResp(c.getSlug(), c.getNombre(), c.getRubro(), c.getLat(), c.getLon(), c.getDistanciaMetros());
    }
}