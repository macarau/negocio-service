
package cl.market.negocio_service.shared.utilidades;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

public final class Coordenadas {

    /** SRID 4326 = WGS84, el estándar GPS y el de columnas geography. */
    private static final GeometryFactory GF = new GeometryFactory(new PrecisionModel(), 4326);

    private Coordenadas() {}

    /** Lat/lon humanas → Point JTS. Único lugar donde se invierte el orden. */
    public static Point punto(double lat, double lon) {
        return GF.createPoint(new Coordinate(lon, lat)); // ¡x=lon, y=lat!
    }

    public static double lat(Point p) { return p.getY(); }

    public static double lon(Point p) { return p.getX(); }
}