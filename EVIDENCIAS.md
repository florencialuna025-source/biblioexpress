# EVIDENCIAS DE PRUEBAS - EXAMEN FINAL: BIBLIOEXPRESS

* **Estudiante:** Florencia Luna
* **Materia:** Programación III
* **Tecnologías:** Java 21, Spring Boot 3, Postman, Git/GitHub

---

## 1. Arquitectura y Conceptos Aplicados
* **Unidad 1 (POO):** Jerarquía de herencia con clases abstractas `Material` (`Libro`, `Revista`) y `Socio` (`SocioRegular`, `SocioPremium` con 50% de descuento en multas).
* **Unidad 2 (Capas y Validaciones):** Separación estricta en paquetes (`controller`, `service`, `repository`, `model`, `dto`, `strategy`) y filtrado iterativo de materiales disponibles sin exponer entidades directamente.
* **Unidad 3 (Patrón Strategy):** Interfaz `MultaStrategy` con implementaciones `MultaNormal` ($100/día), `MultaCampania` ($60/día) y `MultaFinDeSemana` (+$200 al total).
* **Unidad 4 (Estructuras de Datos):** Almacenamiento en memoria con `HashMap` para búsquedas $O(1)$ y deduplicación de DNIs en una sola pasada utilizando `HashSet`.

---

## 2. Pruebas de Endpoints en Postman

### 2.1. Ver Materiales Disponibles (`GET /api/materiales/disponibles`)



### 2.2. Registrar Préstamo (`POST /api/prestamos/prestar`)


### 2.3 Devolver Material y Calcular Multa (POST /api/prestamos/devolver)

### 2.4 Depurar DNIs Duplicados (POST /api/socios/depurar-duplicados)


### 3. Pruba de inicializacion del Spring boot en visual studio code