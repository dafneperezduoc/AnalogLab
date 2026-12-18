# AnalogLab

Sistema de gestión para un laboratorio fotográfico analógico, desarrollado como proyecto académico para la asignatura de Programación Orientada a Objetos.

## Descripción

AnalogLab permite administrar materiales fotográficos y gestionar pedidos de revelado. El sistema mantiene separadas ambas funciones mediante dos ventanas: una para administrar materiales y otra para gestionar pedidos.

## Tecnologías utilizadas

- Java 21
- JavaFX
- Maven
- MySQL 8.4
- JDBC
- IntelliJ IDEA
- Git y GitHub

## Funcionalidades

### Gestión de materiales fotográficos

- Registrar materiales fotográficos.
- Listar materiales almacenados.
- Editar información de materiales.
- Eliminar materiales.
- Filtrar por tipo y estado.
- Diferenciar películas a color y blanco y negro.

### Gestión de pedidos

- Registrar pedidos asociados a clientes y materiales.
- Seleccionar servicios fotográficos.
- Definir cantidades y calcular el total.
- Registrar fechas de recepción y entrega.
- Consultar los pedidos registrados.
- Registrar pedidos con un estado inicial y consultar su estado actual.

## Estructura del proyecto

```text
AnalogLab/
├── database/
│   ├── schema.sql
│   └── seed.sql
├── src/
│   └── main/
│       ├── java/cl/duoc/analoglab/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── dao/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── App.java
│       │   └── Launcher.java
│       └── resources/cl/duoc/analoglab/view/
│           ├── material-view.fxml
│           └── pedido-view.fxml
└── pom.xml
```

## Arquitectura

El proyecto utiliza una organización basada en MVC y DAO:

- **Model:** representa las entidades y reglas del dominio.
- **View:** contiene las interfaces gráficas desarrolladas con JavaFX y FXML.
- **Controller:** gestiona las interacciones entre las vistas y los datos.
- **DAO:** contiene las operaciones de acceso y persistencia en MySQL.
- **Config:** centraliza la configuración de la conexión a la base de datos.

## Base de datos

La aplicación utiliza MySQL y una base de datos llamada `analoglab`.

El esquema contempla las siguientes tablas:

- cliente
- material_fotografico
- pelicula_color
- pelicula_blanco_negro
- servicio_fotografico
- pedido
- detalle_pedido

Los archivos SQL se encuentran en la carpeta `database`:

- `schema.sql`: creación de la estructura de la base de datos.
- `seed.sql`: inserción de datos iniciales para pruebas.

## Configuración y ejecución

1. Instalar Java 21 y MySQL 8.4.
2. Crear la base de datos ejecutando el archivo `database/schema.sql`.
3. Ejecutar `database/seed.sql` para cargar datos iniciales.
4. Configurar las variables de entorno para la conexión:

    - `DB_USER`: usuario de MySQL.
    - `DB_PASSWORD`: contraseña de MySQL.

5. Abrir el proyecto desde IntelliJ IDEA.
6. Esperar la carga de dependencias Maven.
7. Ejecutar la clase `Launcher` o la configuración principal de la aplicación.

## Autores

Proyecto académico desarrollado para la asignatura de Programación Orientada a Objetos, Duoc UC.

## Estado del proyecto

Versión académica funcional, con gestión de materiales fotográficos y pedidos conectada a una base de datos MySQL.
