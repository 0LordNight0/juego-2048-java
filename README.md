# 2048 en Java

Juego 2048 de escritorio hecho con Java Swing y arquitectura MVC. Incluye cronómetro en un hilo aparte y ranking de los 10 mejores puntajes en MySQL.

## Requisitos

- JDK 17 o superior y NetBeans (proyecto Ant)
- MySQL en `localhost:3306`
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) 9.7.0

## Cómo ejecutarlo

1. Ejecutá `database.sql` en MySQL.
2. Copiá `mysql-connector-j-9.7.0.jar` en la carpeta `lib/`.
3. Si tu MySQL usa otro usuario o contraseña, cambialo en `src/db/ConexionDB.java`.
4. Abrí el proyecto en NetBeans y ejecutalo. La clase principal es `juego.Main`.

Se juega con las flechas del teclado.
