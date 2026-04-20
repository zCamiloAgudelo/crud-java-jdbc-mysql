# 🧑‍💻 Sistema de Gestión de Usuarios - Java JDBC

## 📌 Descripción del proyecto
Este proyecto es un sistema básico de gestión de usuarios desarrollado en Java, el cual implementa conexión a base de datos MySQL utilizando JDBC.  
Permite realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre una tabla de usuarios.

---

## ⚙️ Tecnologías utilizadas
- Java
- JDBC
- MySQL
- :contentReference[oaicite:0]{index=0}
- XAMPP / phpMyAdmin

---

## 🧩 Funcionalidades del sistema
✔ Registrar usuarios (INSERT)  
✔ Listar usuarios (SELECT)  
✔ Actualizar usuarios (UPDATE)  
✔ Eliminar usuarios (DELETE)  

---

## 🗂️ Estructura del proyecto
- `modelo` → Clase Usuario  
- `dao` → UsuarioDAO (operaciones CRUD)  
- `conexion` → Clase de conexión JDBC  
- `main` → Clase principal de ejecución  

---

## 🛠️ Base de datos
Nombre de la base de datos: `kafira_db`  
Tabla: `usuarios`

Campos:
- id (INT, PK, AUTO_INCREMENT)
- nombre (VARCHAR)
- correo (VARCHAR)
- contrasena (VARCHAR)

---

## 🚀 Ejecución del proyecto
1. Configurar XAMPP y MySQL
2. Importar la base de datos
3. Abrir el proyecto en NetBeans
4. Ejecutar la clase `Main`

---

## 👨‍🎓 Autor
Proyecto desarrollado como evidencia de aprendizaje del SENA.
