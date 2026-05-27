PROYECTO CRUD BÁSICO JAVA

Base de datos:
parqueadero_fernandino

Tabla:
usuario

Tecnologías:
- Java 25
- JDBC
- MySQL
- Swing

Funcionalidades:
- Registro de usuario
- Inicio de sesión
- Actualización de datos
- Eliminación de usuario
- Cerrar sesión

Estructura:

src/
├── conexion
├── dao
├── modelo
└── vista

La interfaz debe ser sencilla y académica.

Usar:
- PreparedStatement
- JOptionPane
- Programación orientada a objetos
- Manejo de excepciones
CRUD DE USUARIOS – PARQUEADERO FERNANDIÑO
Descripción del proyecto

Este proyecto corresponde a una aplicación de escritorio desarrollada en Java que implementa las operaciones básicas de un CRUD (Create, Read, Update y Delete) sobre la tabla de usuarios de la base de datos del proyecto Parqueadero Fernandiño.

La aplicación permite registrar usuarios, iniciar sesión, actualizar información básica de la cuenta y eliminar registros almacenados en la base de datos MySQL.

El objetivo principal es aplicar conceptos de Programación Orientada a Objetos, conexión a bases de datos mediante JDBC e interfaces gráficas desarrolladas con Java Swing.

Tecnologías utilizadas
Lenguaje de programación
Java JDK 25
Interfaz gráfica
Java Swing
Base de datos
MySQL
Servidor local
XAMPP
Acceso a datos
JDBC (Java Database Connectivity)
Entorno de desarrollo
Visual Studio Code
Librerías utilizadas
mysql-connector-j-9.7.0.jar
Arquitectura del proyecto

El proyecto está organizado en paquetes para facilitar la separación de responsabilidades.

src
│
├── conexion
│   └── ConexionBD.java
│
├── modelo
│   └── Usuario.java
│
├── dao
│   └── UsuarioDAO.java
│
├── vista
│   ├── LoginView.java
│   ├── RegistroView.java
│   ├── MenuView.java
│   └── ActualizarUsuarioView.java
│
└── Main.java
Descripción de cada paquete
conexion

Contiene la clase encargada de establecer la conexión entre la aplicación Java y la base de datos MySQL mediante JDBC.

modelo

Contiene las clases que representan las entidades del sistema. En este proyecto se utiliza la clase Usuario para representar la información almacenada en la tabla usuario.

dao

Contiene las clases encargadas de realizar las operaciones sobre la base de datos utilizando consultas SQL y PreparedStatement.

vista

Contiene todas las ventanas gráficas desarrolladas con Java Swing.

Main

Es el punto de inicio de la aplicación.

Funcionalidades implementadas
Registro de usuarios (CREATE)

Permite crear nuevos usuarios y almacenarlos en la base de datos.

Datos registrados:

Nombre
Apellidos
Teléfono
Correo electrónico
Fecha de nacimiento
Ciudad de residencia
Cédula
Contraseña
Estado
Inicio de sesión (READ)

Permite validar las credenciales del usuario consultando la información almacenada en la base de datos.

Si las credenciales son correctas, se muestra el menú principal del sistema.

Actualización de información (UPDATE)

Permite modificar:

Nombre
Teléfono
Ciudad de residencia

Los cambios se actualizan directamente en la base de datos.

Eliminación de usuarios (DELETE)

Permite eliminar de forma permanente un usuario registrado mediante confirmación previa.

Funcionamiento general del sistema
Paso 1

El usuario inicia la aplicación desde la clase Main.

Paso 2

Se muestra la ventana de inicio de sesión.

Paso 3

El usuario puede:

Iniciar sesión.
Registrarse si aún no posee una cuenta.
Paso 4

Una vez autenticado correctamente, se muestra el menú principal.

Paso 5

Desde el menú principal es posible:

Actualizar información personal.
Eliminar la cuenta.
Cerrar sesión.
Configuración de la base de datos
Motor

MySQL

Nombre de la base de datos
parqueadero_fernandino
Usuario
root
Contraseña
(vacía)
Puerto
3306
Requisitos para ejecutar el proyecto
Tener instalado Java JDK 25 o superior.
Tener instalado XAMPP con MySQL en ejecución.
Importar la base de datos parqueadero_fernandino.
Verificar que el archivo mysql-connector-j-9.7.0.jar se encuentre agregado a las librerías del proyecto.
Ejecutar la clase Main.java.
Autor

Edwin Fernando López