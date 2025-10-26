# 👾 Solo Leveling System Backend

Este proyecto es el **sistema inspirado en el de Solo Leveling**.  
Fue desarrollado por diversión, por lo que algunos aspectos como **validaciones y autenticación son básicos**.

> [!NOTE]
> Este sistema está enlazado a la Base de Datos de este [repositorio](https://github.com/gersonvidal/solo-leveling-system-database). 
> Es decir, las configuraciones para conectarse están ligadas a las propuestas en ese repositorio.

## 🚀 Funcionalidades principales

- 🎒 Ver tu inventario.  
- 📰 Completar misiones diarias.  
- 💲 Comprar objetos en la tienda.  
- 🏆 Lógica de subida de nivel.

## 📂 Estructura del proyecto

- `controllers/` → Endpoints REST.  
- `services/` → Lógica de negocio y generación de DTOs.  
- `repositories/` → Consultas a la base de datos usando Spring Data JPA.  
- `domain/` → Entidades y DTOs.  

## ▶️ Cómo ejecutar el proyecto

1. **Clonar** el repositorio  
   
   ```bash
   git clone https://github.com/gersonvidal/solo-leveling-system-backend.git
   
   cd solo-leveling-system-backend
   ```

2. **Levantar** la Base de Datos (pasos en su repositorio, link en la primera sección)

3. **Ejecutar** la aplicación

   ```bash
   ./mvnw spring-boot:run
   ```

La API se levantará en:
`http://localhost:8080`