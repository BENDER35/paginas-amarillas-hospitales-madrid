# Changelog — Páginas Amarillas de los Hospitales de Madrid

## v1.0.0 — 2026-12-11

- Primera versión pública.
- Base de datos `datos_contactos.csv` con 46 fichas: hospitales públicos de la red
  SERMAS de la Comunidad de Madrid (consultados en comunidad.madrid el 2026-12-11),
  Fundación Jiménez Díaz (privado concertado), principales hospitales privados con
  urgencias de Madrid y teléfonos generales 112 (emergencias) y 012 (cita/información).
- Versión Linux en Java (`PaginasAmarillasHospitalesMadrid.jar`).
- Versión Windows en C#/.NET 10 (`PaginasAmarillasHospitalesMadrid.exe`, win-x64).
- Búsqueda normalizada (sin mayúsculas, sin acentos y sin ñ: `maranon` = `Marañón`),
  filtros por categoría/persona-referencia/teléfono, detalle por id y exportación
  a txt/csv/json/vcf. Códigos de salida 0/1/2.
- README y guía didáctica en español, inglés, euskera y bable/asturianu.
- Espejo bidireccional automático GitHub ⇄ GitLab (GitHub Actions + GitLab CI +
  workflow programado cada 15 min + scripts locales `mirror_push.sh`/`mirror_sync.sh`).
