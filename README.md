# Examen Transversal - Llanquihue Tour

## 1. Descripción del proyecto

Llanquihue Tour es un prototipo de sistema de gestión desarrollado
en Java para una agencia de turismo ubicada en la Región de Los Lagos,
Chile.

El objetivo del proyecto es organizar y administrar diferentes
entidades de la agencia, aplicando los principios fundamentales
de la Programación Orientada a Objetos (POO).

Este proyecto corresponde a la Evaluación Final Transversal de
la asignatura Desarrollo Orientado a Objetos I.

## 2. Tecnologías utilizadas

- Java
- IntelliJ IDEA
- Programación Orientada a Objetos
- Java Swing (JOptionPane)
- Colecciones de Java
- Archivos de texto (.txt)
- Git y GitHub

## 3. Estructura del proyecto

Examen-transversal/
  src/
    app/
      Main.java
    data/
      GestorEntidades.java
    model/
      Persona.java
      Cliente.java
      Empleado.java
      GuiaTuristico.java
      Proveedor.java
      Direccion.java
      Registrable.java
    ui/
      MenuGUI.java
    utils/
      ArchivoUtil.java
  entidades.txt
  README.md
  .gitignore

## 4. Descripción de las clases principales

### Main
Es la clase principal del programa. Contiene el método main()
que inicia la aplicación mediante MenuGUI.

### Persona
Clase base que representa los datos generales de una persona
y permite reutilizar atributos en las clases derivadas.

### Cliente
Representa a los clientes de la agencia turística.

### Empleado
Representa a los trabajadores de la agencia y sus cargos.

### GuiaTuristico
Representa a los guías turísticos y sus especialidades.

### Proveedor
Representa a los proveedores de servicios turísticos.

### Direccion
Clase utilizada para representar la dirección de una persona
mediante sus datos de ubicación.

### Registrable
Interfaz que permite definir comportamientos comunes
para diferentes entidades del sistema.

### GestorEntidades
Clase encargada de administrar la colección de entidades,
permitiendo almacenar y mostrar objetos del sistema.

### MenuGUI
Clase que permite la interacción con el usuario mediante
ventanas gráficas utilizando JOptionPane.

### ArchivoUtil
Clase utilitaria destinada al manejo de archivos de texto.

## 5. Principios de Programación Orientada a Objetos

El proyecto utiliza los siguientes conceptos:

### Encapsulamiento
Se utilizan atributos privados y métodos públicos
para controlar el acceso a la información.

### Herencia
Las clases derivadas de Persona reutilizan los
atributos y comportamientos de la clase base.

### Polimorfismo
Permite trabajar con diferentes tipos de entidades
mediante referencias de tipos comunes.

### Interfaces
Se utiliza la interfaz Registrable para establecer
comportamientos compartidos entre las entidades.

### Composición
Se utiliza la clase Direccion como parte de
los datos asociados a una persona.

### Colecciones
Se utilizan colecciones de Java para almacenar
y administrar diferentes objetos del sistema.

### Sobrescritura
Se utiliza @Override para redefinir métodos
según las necesidades de cada clase.

### Operador instanceof
Permite identificar el tipo específico de cada
objeto y aplicar el comportamiento correspondiente.

## 6. Funcionalidades del sistema

El prototipo contempla las siguientes funcionalidades:

- Registrar entidades de la agencia turística.
- Administrar entidades mediante colecciones.
- Mostrar información de los objetos registrados.
- Diferenciar entidades según su tipo.
- Interactuar con el sistema mediante JOptionPane.
- Organizar el programa en paquetes independientes.

## 7. Gestión de archivos

El proyecto incluye el archivo entidades.txt
y la clase ArchivoUtil para trabajar con datos
almacenados en archivos de texto.

## 8. Requisitos para ejecutar el proyecto

- Java JDK compatible con el código fuente.
- IntelliJ IDEA.
- Git para clonar el repositorio.

## 9. Instrucciones para clonar y ejecutar

1. Ingresar al repositorio del proyecto en GitHub.
2. Seleccionar el botón Code.
3. Copiar la dirección HTTPS del repositorio.
4. Abrir IntelliJ IDEA.
5. Seleccionar Get from VCS o Git > Clone.
6. Pegar la dirección del repositorio.
7. Seleccionar Clone.
8. Abrir el proyecto y configurar el JDK.
9. Buscar el archivo src/app/Main.java.
10. Ejecutar el método main().
11. Utilizar las opciones disponibles en el menú.

## 10. Organización modular

El código se encuentra organizado en paquetes:

- app: inicio de la aplicación.
- model: clases y relaciones del dominio.
- data: administración de entidades.
- ui: interfaz de usuario.
- utils: herramientas auxiliares.

Esta organización permite mantener el código
ordenado, reutilizable y fácil de comprender.

## 11. Contexto académico

Asignatura: Desarrollo Orientado a Objetos I

Evaluación: Evaluación Final Transversal

Caso desarrollado: Llanquihue Tour

Lenguaje de programación: Java

Entorno de desarrollo: IntelliJ IDEA

El sistema fue desarrollado con fines académicos
para demostrar la aplicación de conceptos de
Programación Orientada a Objetos.
