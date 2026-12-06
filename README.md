# Forest Pets (NeoForge 1.21.1)

Mod con solo 3 animales, reutilizando modelos, texturas y sonidos de *Critters n' Crawlers*:

| Animal | Domesticable | Cómo |
|---|---|---|
| Castor | Sí (mascota) | Manzana (1/3 de probabilidad por manzana) |
| Lobo gris (timber wolf) | Sí (mascota) | Hueso o cualquier carne |
| Puma | Sí (mascota) | Cualquier carne cruda o cocinada |

Los tres son mascotas: siguen al dueño, clic derecho = sentarse / levantarse (con animación de sentado
tomada de tu `forest_pets.zip`), se curan con comida, se reproducen con comida. El lobo y el puma defienden al dueño.

## Compilar
Requiere JDK 21 y Gradle 8.8+ (o abrir en IntelliJ y dejar que importe).

    gradle wrapper      # una sola vez, genera ./gradlew
    ./gradlew build     # el jar queda en build/libs/forest_pets-1.0.0.jar
    ./gradlew runClient # probar en el juego

Dependencia: GeckoLib 4.x para 1.21.1 (descargado automáticamente por Gradle).
Si Gradle no encuentra la versión, ajusta `geckolib_version` y `neo_version` en `gradle.properties`.
