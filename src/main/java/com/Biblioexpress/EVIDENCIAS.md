# Evidencias de Funcionamiento — BiblioExpress

## Entorno y ejecución
- **Framework / Lenguaje:** Spring Boot 3.4.4 / Java 21
- **Compilación:** `.\mvnw.cmd clean package -DskipTests`
- **Arranque:** `java -jar target\Biblioexpress-0.0.1-SNAPSHOT.jar` en `http://localhost:8080`

## Pruebas de endpoints

### 1. `GET /api/materiales/disponibles`
```json
{
    "value":  [
                  {
                      "codigo":  "MAT-3",
                      "titulo":  "National Geographic",
                      "disponible":  true,
                      "numeroEdicion":  204
                  },
                  {
                      "codigo":  "MAT-2",
                      "titulo":  "Spring Boot en Accion",
                      "disponible":  true,
                      "autor":  "Craig Walls"
                  },
                  {
                      "codigo":  "MAT-1",
                      "titulo":  "Clean Code",
                      "disponible":  true,
                      "autor":  "Robert C. Martin"
                  }
              ],
    "Count":  3
}