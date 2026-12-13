# Verificación email + LinkedIn — paginas_amarillas_hosppubmad (v1.1.0, 2026-12-13)

Actualización masiva de la serie `paginas_amarillas_*`: búsqueda por correo y LinkedIn, verificación de correos e importación desde `sc_env_can (open)/enviados.json`.

- LinkedIn corporativo asignado: `https://www.linkedin.com/company/comunidad-de-madrid`
- Filas con LinkedIn tras la actualización: 33
- Correos con MX correcto en esta pasada: 0
- Correos importados desde enviados.json: 31

## Importados desde enviados.json

- `agalan@sanitas.es`
- `alvin.bent@quironsalud.com`
- `andres.yepes@quironsalud.com`
- `angelo.valencia.asi@quironsalud.com`
- `carlos.pedroza.asi@quironsalud.com`
- `clinica.losnaranjos@grupohla.com`
- `clinica.santaisabel@grupohla.com`
- `comunicacion@vithas.es`
- `deisy.zapata@quironsalud.com`
- `dpo@grupohla.com`
- `dpo@sanitas.es`
- `elenar@sanitas.es`
- `hlalive@grupohla.com`
- `infolaspalmas@vithas.es`
- `infolleida@vithas.es`
- `isabel.morales@quironsalud.com`
- `iuriarte@sanitas.es`
- `juan.erazo.asi@quironsalud.com`
- `lopd@sanitas.es`
- `lopd_sr@sanitas.es`
- `marcela.cabal.asi@quironsalud.com`
- `mcapa@sanitas.es`
- `mhortelano@sanitas.es`
- `mpascual@sanitas.es`
- `mreina@sanitas.es`
- `paola.guerrero@quironsalud.com`
- `reclamaciones@sanitas.es`
- `sergio.mendoza@quironsalud.com`
- `steggar@sanitas.es`
- `sventosela@sanitas.es`
- `vcuquerella@sanitas.es`

## Ficheros de datos

- CSV `datos_contactos.csv`: 77 filas, 33 con LinkedIn

## Idiomas de documentación

- es: `README.md`
- en: `README_english.md`
- eu: `README_euskera.md`
- ast: `README_bable.md`

## Búsqueda por correo / LinkedIn

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```


Nota: `email_verificacion` = `ok_mx` (sintaxis + MX), `sintaxis_ok_sin_mx`, `sintaxis_invalida` o `sin_correo_publicado`. La titularidad de los correos importados desde enviados.json se infiere del localpart/dominio y debe confirmarse en la fuente oficial. No se han añadido perfiles personales de LinkedIn sin verificación concluyente.
