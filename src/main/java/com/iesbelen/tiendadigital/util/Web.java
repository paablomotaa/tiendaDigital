package com.iesbelen.tiendadigital.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class Web {

    private static final Locale ES = new Locale("es", "ES");

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Web() {
    }

    public static String esc(Object o) {
        if (o == null) {
            return "";
        }
        String s = String.valueOf(o);
        StringBuilder sb = new StringBuilder(s.length() + 16);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': sb.append("&amp;"); break;
                case '<': sb.append("&lt;"); break;
                case '>': sb.append("&gt;"); break;
                case '"': sb.append("&quot;"); break;
                case '\'': sb.append("&#39;"); break;
                default: sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String eur(double importe) {
        return String.format(ES, "%,.2f €", importe);
    }

    public static String rutaSegura(String ruta, String porDefecto) {
        if (ruta == null || ruta.isEmpty()) {
            return porDefecto;
        }
        if (!ruta.startsWith("/") || ruta.startsWith("//")
                || ruta.contains("\\") || ruta.contains("\r") || ruta.contains("\n")
                || ruta.contains(":")) {
            return porDefecto;
        }
        return ruta;
    }

    public static int entero(String s, int porDefecto) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return porDefecto;
        }
    }

    public static String fecha(LocalDateTime f) {
        return f == null ? "" : f.format(FECHA);
    }
}
