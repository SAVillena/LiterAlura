# LiterAlura - Catálogo de Libros

Bienvenido a **LiterAlura**, una aplicación de consola desarrollada con **Java** y **Spring Boot** que te permite explorar, buscar y gestionar un catálogo personal de libros. Esta herramienta se conecta a la API de **Gutendex** para obtener información detallada sobre obras literarias y autores, persistiendo los datos en una base de datos **PostgreSQL**.

## 🚀 Características Principales

*   **🔍 Búsqueda Inteligente**: Busca libros por título directamente desde la API de Gutendex y regístralos automáticamente en tu biblioteca local.
*   **📚 Gestión de Catálogo**: Visualiza todos los libros que has guardado, con detalles completos.
*   **✍️ Registro de Autores**: Mantén un registro de los autores de tus libros favoritos.
*   **⏳ Búsqueda Histórica**: Descubre qué autores estaban vivos en un año específico.
*   **🌍 Filtrado por Idioma**: Encuentra libros en idiomas específicos (Español, Inglés, Francés, Portugués, etc.).

## 🛠️ Tecnologías Utilizadas

Este proyecto ha sido construido utilizando las mejores prácticas y herramientas del ecosistema Java:

*   **Lenguaje**: Java 17
*   **Framework**: Spring Boot 3 (Spring Data JPA)
*   **Base de Datos**: PostgreSQL
*   **Gestor de Dependencias**: Maven
*   **Consumo de API**: HttpClient
*   **Configuración**: Java Dotenv (para variables de entorno seguras)
*   **Parseo JSON**: Jackson

## ⚙️ Configuración y Ejecución

Sigue estos pasos para poner en marcha el proyecto en tu máquina local.

### Prerrequisitos

Asegúrate de tener instalado lo siguiente:
*   [Java JDK 17+](https://www.oracle.com/java/technologies/downloads/)
*   [PostgreSQL](https://www.postgresql.org/download/)
*   Git

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/LiterAlura.git
cd LiterAlura
```

### 2. Configurar Variables de Entorno

El proyecto utiliza un archivo `.env` para manejar credenciales sensibles. **¡No olvides crearlo antes de ejecutar!**

Crea un archivo llamado `.env` en la raíz del proyecto (al mismo nivel que `pom.xml`) y añade tus credenciales de PostgreSQL:

```env
DB_HOST=localhost
DB_PORT=5432
DB_NAME=literalura
DB_USER=postgres
DB_PASSWORD=tu_password_aqui
```
*Asegúrate de haber creado la base de datos `literalura` en tu servidor PostgreSQL previamente.*

### 3. Ejecutar la Aplicación

Puedes ejecutar la aplicación utilizando el wrapper de Maven incluido:

**En Windows:**
```powershell
.\mvnw spring-boot:run
```

**En Linux/Mac:**
```bash
./mvnw spring-boot:run
```

## 📋 Menú de Opciones

Al iniciar la aplicación, verás el siguiente menú interactivo en tu consola:

1.  **Buscar libro por título**: Ingresa el nombre y la app buscará en la API, guardando el resultado si es nuevo.
2.  **Listar libros registrados**: Muestra tu colección local.
3.  **Listar autores registrados**: Muestra los autores en tu base de datos.
4.  **Listar autores vivos en un determinado año**: Ingresa un año (ej. 1600) para ver quiénes vivían.
5.  **Listar libros por idioma**: Filtra tu colección por códigos de idioma (es, en, fr, pt).
0.  **Salir**: Cierra la aplicación de manera segura.

---
*Desarrollado como parte del desafío Alura Latam.*
