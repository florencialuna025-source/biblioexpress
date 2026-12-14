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
es Disponibles (`GET /api/materiales/disponibles`)



## 2. Pruebas de Endpoints en Postman

### 2.1. Ver Material
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/fb239813-13fc-4d67-ae66-57b849c511f4" />

### 2.2. Registrar Préstamo (`POST /api/prestamos/prestar`)
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/87401b3a-9710-45a9-84f0-d327dd7e5edf" />



### 2.3 Devolver Material y Calcular Multa (POST /api/prestamos/devolver)
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/3ad114d4-8505-47aa-9f6b-8a1ebc80eac8" />


### 2.4 Depurar DNIs Duplicados (POST /api/socios/depurar-duplicados)
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/e1b8627a-189d-4777-8070-737595447067" />



### 3. Pruba de inicializacion del Spring boot en visual studio code
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/4a49443f-0a41-4867-84dd-f66d1eb61d04" />
