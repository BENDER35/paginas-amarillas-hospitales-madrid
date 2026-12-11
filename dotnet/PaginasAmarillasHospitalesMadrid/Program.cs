using System.Globalization;
using System.Text;

namespace PaginasAmarillasHospitalesMadrid;

/// Páginas Amarillas de los Hospitales de Madrid — versión Windows/.NET.
public record Contacto(string Id, string Nombre, string Tipo, string Categoria, string Persona,
                       string Cargo, string Telefono, string Email, string Direccion, string Web,
                       string Horario, string Notas, string Fuente)
{
    public string Todo() => Program.Norm(string.Join(" ", Id, Nombre, Tipo, Categoria, Persona, Cargo,
        Telefono, Email, Direccion, Web, Horario, Notas, Fuente));
    public string Ficha() =>
        $"[{Id}] {Nombre}\n" +
        $"  Tipo: {Tipo} | Categoría: {Categoria}\n" +
        $"  Persona de referencia: {Persona} ({Cargo})\n" +
        $"  Teléfono: {Telefono}\n" +
        $"  Email: {Email}\n" +
        $"  Dirección: {Direccion}\n" +
        $"  Web: {Web}\n" +
        $"  Horario: {Horario}\n" +
        $"  Notas: {Notas}\n" +
        $"  Fuente: {Fuente}";
}

public static class Program
{
    const string VERSION = "1.0.0";
    const string PROGRAMA = "Páginas Amarillas de los Hospitales de Madrid";

    const string EMBEBIDO = """
        id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
        1;Hospital Universitario La Paz;Hospital público;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 727 70 00;—;Paseo de la Castellana 261, 28046 Madrid;https://www.comunidad.madrid/centros/hospital-universitario-paz;24 h urgencias;Centralita;comunidad.madrid — Hospital Universitario La Paz
        2;Emergencias 112;Servicio esencial;Emergencias;Centro de Emergencias 112;Emergencias;112;—;Comunidad de Madrid;https://www.comunidad.madrid/112;24 h;Emergencias generales;comunidad.madrid — 112
        """;

    public static string Norm(string? s)
    {
        if (string.IsNullOrEmpty(s)) return "";
        var decomposed = s.Normalize(NormalizationForm.FormD);
        var sb = new StringBuilder();
        foreach (var ch in decomposed)
            if (CharUnicodeInfo.GetUnicodeCategory(ch) != UnicodeCategory.NonSpacingMark) sb.Append(ch);
        return sb.ToString().Normalize(NormalizationForm.FormC).ToLowerInvariant().Trim();
    }

    static List<List<string>> ParseCsv(TextReader reader)
    {
        var rows = new List<List<string>>();
        string? line;
        while ((line = reader.ReadLine()) != null)
        {
            if (string.IsNullOrWhiteSpace(line)) continue;
            var cols = new List<string>(); var cur = new StringBuilder(); bool inQ = false;
            for (int i = 0; i < line.Length; i++)
            {
                char c = line[i];
                if (inQ)
                {
                    if (c == '"' && i + 1 < line.Length && line[i + 1] == '"') { cur.Append('"'); i++; }
                    else if (c == '"') inQ = false;
                    else cur.Append(c);
                }
                else if (c == '"') inQ = true;
                else if (c == ';') { cols.Add(cur.ToString().Trim()); cur.Clear(); }
                else cur.Append(c);
            }
            cols.Add(cur.ToString().Trim());
            rows.Add(cols);
        }
        return rows;
    }

    static string? BuscarCsv(string? explicito)
    {
        var candidatas = new List<string>();
        if (!string.IsNullOrWhiteSpace(explicito)) candidatas.Add(explicito);
        var env = Environment.GetEnvironmentVariable("PAGINAS_HOSPITALES_CSV");
        if (!string.IsNullOrWhiteSpace(env)) candidatas.Add(env);
        candidatas.Add(Path.Combine(AppContext.BaseDirectory, "datos_contactos.csv"));
        for (var d = new DirectoryInfo(Directory.GetCurrentDirectory()); d != null; d = d.Parent)
        {
            candidatas.Add(Path.Combine(d.FullName, "datos_contactos.csv"));
            candidatas.Add(Path.GetFullPath(Path.Combine(d.FullName, "..", "..", "datos_contactos.csv")));
        }
        foreach (var c in candidatas) if (File.Exists(c)) return c;
        return null;
    }

    static List<Contacto> Cargar(string? explicito)
    {
        List<List<string>> rows;
        var csv = BuscarCsv(explicito);
        if (csv == null)
        {
            Console.Error.WriteLine("Aviso: no se encontró datos_contactos.csv; se usan datos incorporados mínimos. Coloca el CSV junto al programa o usa --csv RUTA.");
            rows = ParseCsv(new StringReader(EMBEBIDO));
        }
        else
        {
            using var reader = new StreamReader(csv, Encoding.UTF8);
            rows = ParseCsv(reader);
        }
        var outList = new List<Contacto>();
        for (int i = 1; i < rows.Count; i++)
        {
            var r = new List<string>(rows[i]);
            while (r.Count < 13) r.Add("");
            outList.Add(new Contacto(r[0], r[1], r[2], r[3], r[4], r[5], r[6], r[7], r[8], r[9], r[10], r[11], r[12]));
        }
        return outList;
    }

    static List<Contacto> Filtrar(List<Contacto> datos, string modo, string? q)
    {
        var n = Norm(q);
        if (string.IsNullOrEmpty(n)) return datos;
        return datos.Where(c => modo switch
        {
            "persona" => Norm(c.Persona + " " + c.Cargo).Contains(n),
            "categoria" => Norm(c.Categoria + " " + c.Tipo).Contains(n),
            "telefono" => Norm(c.Telefono).Replace(" ", "").Contains(n.Replace(" ", "")),
            "id" => c.Id.Equals((q ?? "").Trim()),
            _ => c.Todo().Contains(n),
        }).ToList();
    }

    static void Mostrar(List<Contacto> lista)
    {
        if (lista.Count == 0)
        {
            Console.WriteLine("Sin resultados. Prueba con «--listar» o una palabra más corta (sin acentos también funciona).");
            return;
        }
        foreach (var c in lista) Console.WriteLine(c.Ficha() + "\n");
        Console.WriteLine($"Total: {lista.Count} registro(s) — {PROGRAMA} v{VERSION}");
    }

    static string JsonEsc(string s) => s.Replace("\\", "\\\\").Replace("\"", "\\\"").Replace("\n", " ");

    static void Exportar(List<Contacto> lista, string formato, string ruta)
    {
        var sb = new StringBuilder();
        switch (formato.ToLowerInvariant())
        {
            case "json":
                sb.AppendLine("[");
                for (int i = 0; i < lista.Count; i++)
                {
                    var c = lista[i];
                    sb.AppendLine($"  {{\"id\":\"{JsonEsc(c.Id)}\",\"nombre\":\"{JsonEsc(c.Nombre)}\",\"tipo\":\"{JsonEsc(c.Tipo)}\",\"categoria\":\"{JsonEsc(c.Categoria)}\",\"persona_referencia\":\"{JsonEsc(c.Persona)}\",\"cargo\":\"{JsonEsc(c.Cargo)}\",\"telefono\":\"{JsonEsc(c.Telefono)}\",\"email\":\"{JsonEsc(c.Email)}\",\"direccion\":\"{JsonEsc(c.Direccion)}\",\"web\":\"{JsonEsc(c.Web)}\",\"horario\":\"{JsonEsc(c.Horario)}\",\"notas\":\"{JsonEsc(c.Notas)}\",\"fuente\":\"{JsonEsc(c.Fuente)}\"}}{(i + 1 < lista.Count ? "," : "")}");
                }
                sb.AppendLine("]");
                break;
            case "csv":
                sb.AppendLine("id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente");
                foreach (var c in lista)
                    sb.AppendLine(string.Join(";", c.Id, c.Nombre, c.Tipo, c.Categoria, c.Persona, c.Cargo, c.Telefono, c.Email, c.Direccion, c.Web, c.Horario, c.Notas, c.Fuente));
                break;
            case "vcf":
                foreach (var c in lista)
                {
                    var tel = new string(c.Telefono.Where(ch => char.IsDigit(ch) || ch == '+' || ch == ' ').ToArray()).Trim();
                    sb.AppendLine("BEGIN:VCARD\nVERSION:3.0\nFN:" + c.Nombre);
                    sb.AppendLine("ORG:" + c.Categoria + " - Hospitales de Madrid");
                    sb.AppendLine("TITLE:" + c.Cargo);
                    sb.AppendLine("TEL;TYPE=WORK:" + tel);
                    sb.AppendLine("EMAIL:" + (c.Email.StartsWith("—") ? "" : c.Email));
                    sb.AppendLine("ADR:;;" + c.Direccion);
                    sb.AppendLine("URL:" + c.Web);
                    sb.AppendLine("NOTE:" + c.Persona + " - " + c.Notas);
                    sb.AppendLine("END:VCARD\n");
                }
                break;
            default:
                foreach (var c in lista) sb.AppendLine(c.Ficha() + "\n");
                break;
        }
        File.WriteAllText(ruta, sb.ToString(), Encoding.UTF8);
        Console.WriteLine($"Exportado: {lista.Count} registro(s) -> {ruta} ({formato})");
    }

    static void Ayuda() => Console.WriteLine($"""
        {PROGRAMA} v{VERSION}
        Uso: PaginasAmarillasHospitalesMadrid [opciones]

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
          PaginasAmarillasHospitalesMadrid.exe --buscar "La Paz"
          PaginasAmarillasHospitalesMadrid.exe --persona "Gerencia"
          PaginasAmarillasHospitalesMadrid.exe --categoria Deportes --exportar json deportes.json
        """);

    static int Probar(List<Contacto> d)
    {
        int ok = 0, total = 0;
        void Check(string nombre, string detalle, bool r)
        {
            total++; if (r) ok++;
            Console.WriteLine($"{(r ? "PASS" : "FAIL")}  {nombre}  {detalle}");
        }
        Check("listar", "", d.Count > 0);
        Check("buscar", "maranon (sin ñ)", Filtrar(d, "buscar", "maranon").Count >= 1);
        Check("buscar", "La Paz", Filtrar(d, "buscar", "La Paz").Count >= 1);
        Check("buscar", "Jiménez Díaz", Filtrar(d, "buscar", "Jiménez Díaz").Count >= 1);
        Check("persona", "Gerencia", Filtrar(d, "persona", "Gerencia").Count >= 1);
        Check("persona", "Atención al Paciente", Filtrar(d, "persona", "Atención al Paciente").Count >= 1);
        Check("categoria", "Hospital público", Filtrar(d, "categoria", "Hospital público").Count >= 1);
        Check("telefono", "91727", Filtrar(d, "telefono", "91727").Count >= 1);
        Check("id", "1", d.Any(c => c.Id == "1"));
        Check("sin-resultados", "zzzznoexiste", Filtrar(d, "buscar", "zzzznoexiste").Count == 0);
        try
        {
            var tmp = Path.GetTempFileName() + ".json";
            Exportar(Filtrar(d, "buscar", "La Paz"), "json", tmp);
            Check("exportar-json", tmp, File.Exists(tmp) && new FileInfo(tmp).Length > 10);
            File.Delete(tmp);
        }
        catch (Exception e) { Check("exportar-json", e.Message, false); }
        Console.WriteLine($"PRUEBA: {ok}/{total} checks OK");
        return ok == total ? 0 : 1;
    }

    static string Pedir(string prompt)
    {
        Console.Write(prompt);
        return Console.ReadLine() ?? throw new EndOfStreamException();
    }

    static void Interactivo(List<Contacto> d)
    {
        Console.WriteLine($"=== {PROGRAMA} v{VERSION} (.NET/Windows) ===");
        Console.WriteLine("Datos públicos: verificar siempre en https://www.comunidad.madrid/salud antes de un uso oficial.");
        while (true)
        {
            Console.WriteLine("\n1 Listar todo   2 Buscar texto   3 Por categoría   4 Por persona   5 Por teléfono   0 Salir");
            var op = Pedir("Elige una opción: ");
            switch (op)
            {
                case "1": Mostrar(d); break;
                case "2": Mostrar(Filtrar(d, "buscar", Pedir("Texto a buscar: "))); break;
                case "3": Mostrar(Filtrar(d, "categoria", Pedir("Categoría (ej. Cultura): "))); break;
                case "4": Mostrar(Filtrar(d, "persona", Pedir("Persona o cargo: "))); break;
                case "5": Mostrar(Filtrar(d, "telefono", Pedir("Teléfono: "))); break;
                case "0": case "salir": case "exit": case "q": Console.WriteLine("Hasta pronto."); return;
                default: Console.WriteLine("Opción no válida."); break;
            }
        }
    }

    public static int Main(string[] args)
    {
        try
        {
            string? csv = null, modo = null, consulta = null, exportFormato = null, exportRuta = null;
            for (int i = 0; i < args.Length; i++)
            {
                var a = args[i];
                string? v = i + 1 < args.Length ? args[i + 1] : null;
                switch (a)
                {
                    case "--listar": case "--list": case "-l": modo = "listar"; break;
                    case "--buscar": case "--search": case "-b":
                    case "--categoria": case "--persona": case "--telefono": case "--detalle":
                        if (v == null) { Console.Error.WriteLine($"Falta el valor para {a}"); Ayuda(); return 2; }
                        modo = a switch { "--categoria" => "categoria", "--persona" => "persona", "--telefono" => "telefono", "--detalle" => "id", _ => "buscar" };
                        consulta = v; i++; break;
                    case "--exportar": case "--export":
                        if (v == null || i + 2 >= args.Length) { Console.Error.WriteLine("Uso: --exportar <txt|csv|json|vcf> <ruta>"); return 2; }
                        exportFormato = v; exportRuta = args[i + 2]; i += 2; break;
                    case "--csv":
                        if (v == null) { Console.Error.WriteLine("Falta la ruta para --csv"); return 2; }
                        csv = v; i++; break;
                    case "--version": case "-v": Console.WriteLine($"{PROGRAMA} v{VERSION} (.NET)"); return 0;
                    case "--ayuda": case "--help": case "-h": Ayuda(); return 0;
                    case "--probar": case "--test": modo = "probar"; break;
                    default: Console.Error.WriteLine($"Opción desconocida: {a}"); Ayuda(); return 2;
                }
            }

            var datos = Cargar(csv);
            if (modo == "probar") return Probar(datos);
            if (modo == null && exportFormato == null) { Interactivo(datos); return 0; }
            var resultado = (modo == null || modo == "listar") ? datos : Filtrar(datos, modo, consulta);
            if (exportFormato != null) { Exportar(resultado, exportFormato, exportRuta!); return 0; }
            Mostrar(resultado);
            return resultado.Count == 0 ? 1 : 0;
        }
        catch (EndOfStreamException)
        {
            Console.WriteLine("\nFin de la entrada. Hasta pronto.");
            return 0;
        }
        catch (Exception e)
        {
            Console.Error.WriteLine("Error: " + e.Message);
            return 2;
        }
    }
}
