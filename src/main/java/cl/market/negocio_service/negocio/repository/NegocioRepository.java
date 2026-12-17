// negocio/repository/NegocioRepository.java
package cl.market.negocio_service.negocio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import cl.market.negocio_service.negocio.model.Negocio;

public interface NegocioRepository extends JpaRepository<Negocio, Long> {

    Optional<Negocio> findBySlug(String slug);

    boolean existsBySlug(String slug);

    /**
     * Negocios activos dentro del radio, ordenados por cercanía.
     * geography: ST_DWithin usa metros; <-> aprovecha el índice GiST.
     * El filtro de dominio es opcional (:dominio NULL → todos).
     */
    @Query(value = """
        SELECT v.slug AS slug,
                v.nombre AS nombre,
                v.rubro AS rubro,
                ST_Y(v.ubicacion::geometry) AS lat,
                ST_X(v.ubicacion::geometry) AS lon,
                ST_Distance(v.ubicacion, ST_MakePoint(:lon, :lat)::geography) AS distanciaMetros
        FROM negocio v
        WHERE v.activo = true
            AND ST_DWithin(v.ubicacion, ST_MakePoint(:lon, :lat)::geography, :radioMetros)
            AND (CAST(:dominio AS varchar) IS NULL
                OR EXISTS (SELECT 1 FROM negocio_dominio nd
                            WHERE nd.negocio_id = v.id
                            AND nd.dominio = CAST(:dominio AS varchar)))
        ORDER BY v.ubicacion <-> ST_MakePoint(:lon, :lat)::geography
        """, nativeQuery = true)
    List<NegocioCercano> buscarCercanos(@Param("lat") double lat,
                                        @Param("lon") double lon,
                                        @Param("radioMetros") double radioMetros,
                                        @Param("dominio") String dominio);

    interface NegocioCercano {
        String getSlug();
        String getNombre();
        String getRubro();
        Double getLat();
        Double getLon();
        Double getDistanciaMetros();
    }
}