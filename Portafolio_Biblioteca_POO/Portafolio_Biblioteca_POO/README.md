# Portafolio POO: Sistema de Biblioteca

**Universidad CENFOTEC** · Escuela de Software
**Curso:** Programación Orientada a Objetos (SOFT-04/BISOFT-07) · Sección SCV0 · C3-2026
**Docente:** Romario Salas Cerdas
**Autor:** Santiago Ramírez Chamorro

## Descripción

Sistema en Java con menú de consola que gestiona una biblioteca: libros, socios y préstamos.
Sigue la misma arquitectura en capas que el proyecto de formas y guarda sus datos en MySQL.

## Arquitectura (capas)

```
src/
├── Main.java                         -> invoca Menu.menuPrincipal()
├── Notas.txt                         -> seguimiento de una operación entre capas
└── cr/ac/ucenfotec/
    ├── ui/Menu.java                  -> vista (menús y lectura de datos)
    ├── tl/Controller.java            -> controlador (une vista y gestores)
    ├── bl/
    │   ├── entities/                 -> Libro, Socio, Direccion, Prestamo
    │   ├── logic/                    -> GestorLibro, GestorSocio, GestorPrestamo
    │   └── exceptions/               -> OpcionInvalidaException
    ├── dl/
    │   ├── Connector.java, DBAccess.java
    │   └── daos/                     -> DAOLibro, DAOSocio, DAOPrestamo
    ├── utils/Utils.java              -> lee db.properties
    └── db.properties                 -> credenciales de la base de datos
creacion_tablas.sql                   -> script de la base bd_biblioteca
```

Flujo: `Menu` → `Controller` → `Gestor` → `DAO` → MySQL.

## Conceptos de POO aplicados

| Concepto | Dónde se aplica |
|---|---|
| **Abstracción** | Cada entidad modela solo lo relevante (`Libro`, `Socio`, `Direccion`, `Prestamo`). |
| **Encapsulamiento** | Atributos `private`; `Libro` protege su estado con `prestar()` y `devolver()`. |
| **Composición** | `Socio` → `Direccion`: el socio crea su dirección en el constructor (en BD, sus datos viven en `t_socios`). |
| **Asociación** | `Prestamo` referencia a `Libro` y `Socio` sin crearlos (en BD, claves foráneas). |
| **Dependencia** | `GestorPrestamo` usa `Libro`, `Socio` y `Prestamo` solo como variables locales. |

## Requisitos

- JDK 11 o superior
- MySQL y el conector JDBC (`mysql-connector-j`) agregado a las librerías del proyecto

## Cómo ejecutar

1. Ejecutar `creacion_tablas.sql` en MySQL.
2. Ajustar usuario y contraseña en `src/cr/ac/ucenfotec/db.properties`.
3. Agregar el JAR del conector a las librerías del proyecto y ejecutar `Main`
   desde la raíz del proyecto (la ruta de `db.properties` es relativa a ella).
