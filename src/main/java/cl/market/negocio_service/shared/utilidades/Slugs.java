package cl.market.negocio_service.shared.utilidades;

import java.text.Normalizer;

public final class Slugs {
    
    private Slugs() {}

    public static String generar(String texto) {
        String n = Normalizer.normalize(texto.trim().toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")       // quita tildes
                .replaceAll("[^a-z0-9\\s-]", "") // solo alfanumérico y guiones
                .replaceAll("[\\s-]+", "-")      // espacios → un guion
                .replaceAll("^-|-$", "");
        if (n.isEmpty()) throw new IllegalArgumentException("No genera slug: " + texto);
        return n;
    }    
}