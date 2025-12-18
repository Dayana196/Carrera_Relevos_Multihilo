# 🏃‍♂️ La Gran Carrera de Relevos Multihilo

## 🌟 Descripción
Bienvenido a la **Gran Carrera de Relevos** en Java.  
Este proyecto simula una competencia de relevos donde **cada equipo tiene 3 corredores** que deben correr **en orden**, mientras los equipos pueden avanzar **en paralelo**.  

El objetivo es explorar conceptos de **programación concurrente**, como hilos (`Thread`), `Runnable`, `join()`, y **ExecutorService**, aplicando sincronización y ejecución secuencial de tareas de manera eficiente.

---

## 📁 Estructura del Proyecto

```
src/
└── com/
    └── relevos/
        ├── Main.java          
        └── dominio/
            ├── Corredor.java  
            └── Equipo.java   
```

**Clases principales:**

- **Corredor:** Simula la ejecución de un tramo de carrera y pasa el testigo al siguiente corredor.  
- **Equipo:** Gestiona a sus corredores y asegura que corran en el orden correcto usando un `SingleThreadExecutor`.  

---

## 🏁 Funcionamiento

1. **Inicio de la carrera:** Cada equipo se prepara en la línea de salida.  
2. **Relevo interno:** Cada corredor espera a que el anterior termine antes de correr.  
3. **Carreras paralelas:** Los equipos corren al mismo tiempo, simulando competición real.  

**Ejemplo de salida en consola:**

```
[Rojo-1] inicia la carrera 🏃
[Azul-1] inicia la carrera 🏃
[Rojo-2] esperando el testigo de Rojo-1
[Azul-2] esperando el testigo de Azul-1
...
[Rojo-1] terminó su tramo ✋
[Rojo-2] comenzó a correr 🏃
```

---

## 💻 Cómo ejecutar

1. Clonar o descargar el repositorio.  
2. Abrir el proyecto en tu IDE favorito  
3. Ejecutar la clase `Main.java`.  
4. Observar la carrera de relevos en la consola y cómo los equipos avanzan en paralelo.  

---

## 🎯 Aprendizajes Clave

- Comprender el ciclo de vida de un hilo en Java.  
- Coordinar tareas dependientes y paralelas de manera eficiente.  
- Aplicar `ExecutorService` para manejar hilos con control y seguridad.  
- Diseñar sistemas concurrentes que combinan ejecución paralela y secuencial.  

---

## 📝 Autor

Desarrollado por **[Dayana Barbosa]**.
