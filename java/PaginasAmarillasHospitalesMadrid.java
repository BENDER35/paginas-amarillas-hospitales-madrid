import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.text.Normalizer;
import java.util.*;

/**
 * Páginas Amarillas de los Hospitales de Madrid — versión Linux/Java.
 * Sin dependencias externas:  javac PaginasAmarillasHospitalesMadrid.java && java PaginasAmarillasHospitalesMadrid --listar
 */
public class PaginasAmarillasHospitalesMadrid {
    static final String VERSION = "1.0.0";
    static final String PROGRAMA = "Páginas Amarillas de los Hospitales de Madrid";

    record Contacto(String id,String nombre,String tipo,String categoria,String persona,
                    String cargo,String telefono,String email,String direccion,String web,
                    String horario,String notas,String fuente) {
        String todo() {
            return norm(String.join(" ", id,nombre,tipo,categoria,persona,cargo,telefono,email,direccion,web,horario,notas,fuente));
        }
        String ficha() {
            return """
                    [%s] %s
                      Tipo: %s | Categoría: %s
                      Persona de referencia: %s (%s)
                      Teléfono: %s
                      Email: %s
                      Dirección: %s
                      Web: %s
                      Horario: %s
                      Notas: %s
                      Fuente: %s""".formatted(id,nombre,tipo,categoria,persona,cargo,telefono,email,direccion,web,horario,notas,fuente);
        }
    }

    // Respaldo mínimo si no se encuentra datos_contactos.csv junto al programa.
    static final String EMBEBIDO = """
            id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
            1;Hospital Universitario La Paz;Hospital público;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 727 70 00;—;Paseo de la Castellana 261, 28046 Madrid;https://www.comunidad.madrid/centros/hospital-universitario-paz;24 h urgencias;Centralita;comunidad.madrid — Hospital Universitario La Paz
            2;Emergencias 112;Servicio esencial;Emergencias;Centro de Emergencias 112;Emergencias;112;—;Comunidad de Madrid;https://www.comunidad.madrid/112;24 h;Emergencias generales;comunidad.madrid — 112
            """;

    static String norm(String s) {
        if (s == null) return "";
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase(Locale.ROOT).trim();
    }

    static List<List<String>> parseCsv(BufferedReader br) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            if (line.isBlank()) continue;
            List<String> cols = new ArrayList<>();
            StringBuilder cur = new StringBuilder(); boolean inQ = false;
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (inQ) {
                    if (c == '"') { if (i+1 < line.length() && line.charAt(i+1) == '"') { cur.append('"'); i++; } else inQ = false; }
                    else cur.append(c);
                } else if (c == '"') inQ = true;
                else if (c == ';') { cols.add(cur.toString().trim()); cur.setLength(0); }
                else cur.append(c);
            }
            cols.add(cur.toString().trim());
            rows.add(cols);
        }
        return rows;
    }

    static Path buscarCsv(String explicito) {
        List<Path> candidatas = new ArrayList<>();
        if (explicito != null) candidatas.add(Path.of(explicito));
        String env = System.getenv("PAGINAS_HOSPITALES_CSV");
        if (env != null && !env.isBlank()) candidatas.add(Path.of(env));
        Path cwd = Path.of("").toAbsolutePath();
        for (Path p = cwd; p != null; p = p.getParent()) {
            candidatas.add(p.resolve("datos_contactos.csv"));
            candidatas.add(p.resolve("../../datos_contactos.csv").normalize());
        }
        try {
            Path code = Path.of(PaginasAmarillasHospitalesMadrid.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            Path dir = Files.isDirectory(code) ? code : code.getParent();
            for (int i = 0; i < 5 && dir != null; i++, dir = dir.getParent()) candidatas.add(dir.resolve("datos_contactos.csv"));
        } catch (Exception ignored) {}
        for (Path p : candidatas) if (Files.exists(p)) return p;
        return null;
    }

    static List<Contacto> cargar(String explicito) throws IOException {
        Path csv = buscarCsv(explicito);
        List<List<String>> rows;
        if (csv == null) {
            System.err.println("Aviso: no se encontró datos_contactos.csv; se usan datos incorporados mínimos. "
                    + "Coloca el CSV junto al programa o usa --csv RUTA.");
            rows = parseCsv(new BufferedReader(new StringReader(EMBEBIDO)));
        } else {
            try (BufferedReader br = Files.newBufferedReader(csv, StandardCharsets.UTF_8)) { rows = parseCsv(br); }
        }
        List<Contacto> out = new ArrayList<>();
        for (int i = 1; i < rows.size(); i++) { // fila 0 = cabecera
            List<String> r = new ArrayList<>(rows.get(i));
            while (r.size() < 13) r.add("");
            out.add(new Contacto(r.get(0),r.get(1),r.get(2),r.get(3),r.get(4),r.get(5),r.get(6),
                    r.get(7),r.get(8),r.get(9),r.get(10),r.get(11),r.get(12)));
        }
        return out;
    }

    static List<Contacto> filtrar(List<Contacto> datos, String modo, String q) {
        String n = norm(q == null ? "" : q);
        if (n.isEmpty()) return datos;
        List<Contacto> out = new ArrayList<>();
        for (Contacto c : datos) {
            boolean ok = switch (modo) {
                case "persona" -> norm(c.persona + " " + c.cargo).contains(n);
                case "categoria" -> norm(c.categoria + " " + c.tipo).contains(n);
                case "telefono" -> norm(c.telefono).replace(" ", "").contains(n.replace(" ", ""));
                case "id" -> c.id.equals(q.trim());
                default -> c.todo().contains(n);
            };
            if (ok) out.add(c);
        }
        return out;
    }

    static void mostrar(List<Contacto> lista) {
        if (lista.isEmpty()) { System.out.println("Sin resultados. Prueba con «--listar» o una palabra más corta (sin acentos también funciona)."); return; }
        for (Contacto c : lista) System.out.println(c.ficha() + "\n");
        System.out.println("Total: " + lista.size() + " registro(s) — " + PROGRAMA + " v" + VERSION);
    }

    static String jsonEsc(String s) { return s.replace("\\","\\\\").replace("\"","\\\"").replace("\n"," "); }
    static void exportar(List<Contacto> lista, String formato, String ruta) throws IOException {
        StringBuilder sb = new StringBuilder();
        switch (formato.toLowerCase(Locale.ROOT)) {
            case "json" -> {
                sb.append("[\n");
                for (int i = 0; i < lista.size(); i++) { Contacto c = lista.get(i);
                    sb.append("  {\"id\":\"%s\",\"nombre\":\"%s\",\"tipo\":\"%s\",\"categoria\":\"%s\",\"persona_referencia\":\"%s\",\"cargo\":\"%s\",\"telefono\":\"%s\",\"email\":\"%s\",\"direccion\":\"%s\",\"web\":\"%s\",\"horario\":\"%s\",\"notas\":\"%s\",\"fuente\":\"%s\"}%s\n"
                        .formatted(jsonEsc(c.id),jsonEsc(c.nombre),jsonEsc(c.tipo),jsonEsc(c.categoria),jsonEsc(c.persona),jsonEsc(c.cargo),jsonEsc(c.telefono),jsonEsc(c.email),jsonEsc(c.direccion),jsonEsc(c.web),jsonEsc(c.horario),jsonEsc(c.notas),jsonEsc(c.fuente), i+1<lista.size()?",":""));
                }
                sb.append("]\n");
            }
            case "csv" -> {
                sb.append("id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente\n");
                for (Contacto c : lista) sb.append(String.join(";", c.id,c.nombre,c.tipo,c.categoria,c.persona,c.cargo,c.telefono,c.email,c.direccion,c.web,c.horario,c.notas,c.fuente)).append("\n");
            }
            case "vcf" -> {
                for (Contacto c : lista) sb.append("BEGIN:VCARD\nVERSION:3.0\nFN:").append(c.nombre)
                    .append("\nORG:").append(c.categoria).append(" - Hospitales de Madrid")
                    .append("\nTITLE:").append(c.cargo).append("\nTEL;TYPE=WORK:").append(c.telefono.replaceAll("[^0-9+ ]","").trim())
                    .append("\nEMAIL:").append(c.email.startsWith("—")?"":c.email)
                    .append("\nADR:;;").append(c.direccion).append("\nURL:").append(c.web)
                    .append("\nNOTE:").append(c.persona).append(" - ").append(c.notas).append("\nEND:VCARD\n\n");
            }
            default -> { for (Contacto c : lista) sb.append(c.ficha()).append("\n\n"); }
        }
        Files.writeString(Path.of(ruta), sb.toString(), StandardCharsets.UTF_8);
        System.out.println("Exportado: " + lista.size() + " registro(s) -> " + ruta + " (" + formato + ")");
    }

    static void ayuda() {
        System.out.println("""
                %s v%s
                Uso: java PaginasAmarillasHospitalesMadrid [opciones]

                  (sin opciones)        Modo interactivo (menú)
                  --listar | -l         Listar todos los contactos
                  --buscar <texto>|-b   Buscar en todos los campos (admite acentos o no)
                  --categoria <texto>   Filtrar por categoría/tipo (ej.: Deportes, Cultura)
                  --persona <texto>     Buscar por persona de referencia o cargo
                  --telefono <texto>    Buscar por teléfono (ej.: 91757)
                  --detalle <id>        Mostrar el registro con ese id
                  --exportar <formato> <ruta>   formato: txt|csv|json|vcf (tras un filtro, exporta el filtro)
                  --csv <ruta>          Usar otro fichero de datos (por defecto: datos_contactos.csv)
                  --probar | --test     Ejecutar la prueba automática interna (PASS/FAIL)
                  --version | -v        Versión
                  --ayuda | -h          Esta ayuda

                Ejemplos:
                  java PaginasAmarillasHospitalesMadrid --buscar "La Paz"
                  java PaginasAmarillasHospitalesMadrid --persona "Gerencia"
                  java PaginasAmarillasHospitalesMadrid --categoria Privado --exportar json hospitales-privados.json
                """.formatted(PROGRAMA, VERSION));
    }

    static int probar(List<Contacto> d) {
        int ok = 0, total = 0;
        Object[][] casos = {
            {"listar", "", d.size() > 0},
            {"buscar", "La Paz", !filtrar(d,"buscar","La Paz").isEmpty()},
            {"buscar", "Gregorio Marañón", filtrar(d,"buscar","Gregorio Marañón").size() >= 1},
            {"buscar", "Marañón sin acento: maranon", filtrar(d,"buscar","maranon").size() >= 1},
            {"buscar", "Jiménez Díaz", filtrar(d,"buscar","Jiménez Díaz").size() >= 1},
            {"persona", "Gerencia", filtrar(d,"persona","Gerencia").size() >= 1},
            {"persona", "Atención al Paciente", filtrar(d,"persona","Atención al Paciente").size() >= 1},
            {"categoria", "Hospital público", filtrar(d,"categoria","Hospital público").size() >= 1},
            {"telefono", "91727", filtrar(d,"telefono","91727").size() >= 1},
            {"id", "1", d.stream().anyMatch(c -> c.id.equals("1"))},
            {"sin-resultados", "zzzznoexiste", filtrar(d,"buscar","zzzznoexiste").isEmpty()},
        };
        for (Object[] c : casos) {
            total++; boolean r = (Boolean) c[2];
            System.out.println((r ? "PASS" : "FAIL") + "  " + c[0] + "  " + c[1]);
            if (r) ok++;
        }
        // exportar temporal y comprobar que se escribió
        try {
            Path tmp = Files.createTempFile("paginas-hospitales-prueba", ".json");
            exportar(filtrar(d,"buscar","La Paz"), "json", tmp.toString());
            boolean r = Files.exists(tmp) && Files.size(tmp) > 10; total++; if (r) ok++;
            System.out.println((r?"PASS":"FAIL") + "  exportar-json  " + tmp);
            Files.deleteIfExists(tmp);
        } catch (Exception e) { total++; System.out.println("FAIL  exportar-json  " + e); }
        System.out.println("PRUEBA: " + ok + "/" + total + " checks OK");
        return ok == total ? 0 : 1;
    }

    static String pedir(BufferedReader in, String prompt) throws IOException {
        System.out.print(prompt); System.out.flush();
        String s = in.readLine(); if (s == null) throw new EOFException(); return s.trim();
    }

    static void interactivo(List<Contacto> d) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.println("=== " + PROGRAMA + " v" + VERSION + " (Java/Linux) ===");
        System.out.println("Datos públicos: verificar siempre en https://www.comunidad.madrid/salud antes de un uso oficial.");
        while (true) {
            System.out.println("\n1 Listar todo   2 Buscar texto   3 Por categoría   4 Por persona   5 Por teléfono   0 Salir");
            String op = pedir(in, "Elige una opción: ");
            switch (op) {
                case "1" -> mostrar(d);
                case "2" -> mostrar(filtrar(d, "buscar", pedir(in, "Texto a buscar: ")));
                case "3" -> mostrar(filtrar(d, "categoria", pedir(in, "Categoría (ej. Cultura): ")));
                case "4" -> mostrar(filtrar(d, "persona", pedir(in, "Persona o cargo: ")));
                case "5" -> mostrar(filtrar(d, "telefono", pedir(in, "Teléfono: ")));
                case "0", "salir", "exit", "q" -> { System.out.println("Hasta pronto."); return; }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    public static void main(String[] args) {
        try {
            String csv = null, modo = null, consulta = null, exportFormato = null, exportRuta = null;
            for (int i = 0; i < args.length; i++) {
                String a = args[i]; String v = (i+1 < args.length) ? args[i+1] : null;
                switch (a) {
                    case "--listar","--list","-l" -> { modo = "listar"; }
                    case "--buscar","--search","-b","--categoria","--persona","--telefono","--detalle" -> {
                        if (v == null || v.startsWith("--") && v.length()>2 && !v.matches("--\\d.*")) { System.err.println("Falta el valor para " + a); ayuda(); System.exit(2); }
                        modo = a.replace("--","").replace("-b","buscar"); if (a.equals("-b")) modo = "buscar";
                        if (a.equals("--detalle")) modo = "id";
                        consulta = v; i++;
                    }
                    case "--exportar","--export" -> {
                        if (v == null || i+2 >= args.length) { System.err.println("Uso: --exportar <txt|csv|json|vcf> <ruta>"); System.exit(2); }
                        exportFormato = v; exportRuta = args[i+2]; i += 2;
                    }
                    case "--csv" -> { if (v == null) { System.err.println("Falta la ruta para --csv"); System.exit(2);} csv = v; i++; }
                    case "--version","-v" -> { System.out.println(PROGRAMA + " v" + VERSION + " (Java)"); return; }
                    case "--ayuda","--help","-h" -> { ayuda(); return; }
                    case "--probar","--test" -> { modo = "probar"; }
                    default -> { System.err.println("Opción desconocida: " + a); ayuda(); System.exit(2); }
                }
            }
            List<Contacto> datos = cargar(csv);
            if ("probar".equals(modo)) System.exit(probar(datos));
            List<Contacto> resultado;
            if (modo == null && exportFormato == null) { interactivo(datos); return; }
            else if (modo == null || modo.equals("listar")) resultado = datos;
            else resultado = filtrar(datos, modo, consulta);
            if (exportFormato != null) { exportar(resultado, exportFormato, exportRuta); return; }
            mostrar(resultado);
            if (resultado.isEmpty()) System.exit(1);
        } catch (EOFException e) {
            System.out.println("\nFin de la entrada. Hasta pronto."); // salida del modo interactivo con Ctrl-D / tubería cerrada
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage()); e.printStackTrace(); System.exit(2);
        }
    }
}
