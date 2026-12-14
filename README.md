# Sistema de Gestión de un Parque de Fauna

## Descripción

Proyecto desarrollado en Java aplicando Programación Orientada a Objetos, colecciones ArrayList y HashMap, herencia multinivel, clases abstractas, interfaces múltiples, retorno covariante, instanceof y casting explícito. El sistema administra el registro, consulta, modificación, eliminación, clasificación, alimentación, descanso, ejecución de actividades, duplicación y estadísticas de 27 especies concretas distribuidas en las clases abstractas Animal, Mamifero, Ave, Reptil, Pez e Invertebrado y seis interfaces de capacidad: Volador, Nadador, Caminante, Trepador, Corredor y Buceador.

## Compilación y ejecución en IntelliJ IDEA

1. Abrir IntelliJ IDEA y seleccionar `Open` para cargar la carpeta raíz `ParqueFauna`.
2. Verificar que el proyecto tenga asignado un JDK en `File > Project Structure > Project > SDK`.
3. Abrir el archivo `src/org/example/app/Main.java`.
4. Compilar el proyecto desde el menú superior en `Build > Build Project`.
5. Ejecutar la aplicación haciendo clic derecho sobre `Main.java` y seleccionando `Run Main.main` o pulsando el botón verde de ejecutar.

## Preguntas y respuestas

### 1. ¿Qué ventajas proporciona la herencia multinivel?
Organiza las clases por niveles de especialización desde `Animal` hasta cada especie concreta, reutilizando atributos, validaciones y métodos comunes sin duplicar código.

### 2. ¿Por qué las capacidades son interfaces?
Porque distintas especies comparten habilidades sin importar su familia taxonómica, permitiendo que una clase implemente varias capacidades a la vez sin métodos vacíos.

### 3. ¿Qué diferencia existe entre `extends` e `implements`?
`extends` hereda atributos y métodos de una sola clase padre, mientras que `implements` adopta uno o varios contratos de interfaz que la clase queda obligada a definir.

### 4. ¿Por qué un animal puede pertenecer a varias colecciones?
Porque el sistema registra la misma referencia en las colecciones generales y en cada lista de capacidad que el objeto implementa, sin duplicar la instancia en memoria.

### 5. ¿Qué ventaja proporciona el retorno covariante?
Permite que el método `copia` devuelva directamente el tipo concreto de cada subclase en vez de `Animal`, evitando conversiones manuales y garantizando copias independientes.

### 6. ¿Por qué usar `instanceof` antes de un casting?
Porque verifica primero si el objeto pertenece al tipo o interfaz esperada antes de convertirlo, evitando errores `ClassCastException` en tiempo de ejecución.

### 7. ¿Qué ventajas ofrece `HashMap` frente a `ArrayList` al buscar por ID?
Permite encontrar elementos y validar IDs repetidos de manera directa mediante su clave, mientras que `ArrayList` requiere recorrer la lista elemento por elemento.

### 8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?
Creando una nueva clase concreta que extienda de la clase abstracta intermedia correspondiente, implemente solo sus interfaces reales y sobrescriba los métodos abstractos, para luego agregar su opción en el menú de `Main`.


## Pruebas de funcionamiento

| N.º | Caso | Entrada o acción | Resultado esperado | Resultado obtenido |
| --- | --- | --- | --- | --- |
| 1 | Registrar animal válido | Ingresar datos válidos y ID único | Registro exitoso | Registro exitoso |
| 2 | ID existente | Registrar animal con un ID repetido | Rechazado | Rechazado |
| 3 | Edad negativa | Ingresar edad menor a 0 como -2 | Rechazada | Rechazada |
| 4 | Peso negativo | Ingresar peso menor o igual a 0 como -5.0 | Rechazado | Rechazado |
| 5 | Buscar animal inexistente | Buscar por ID el valor 999 | Mensaje informativo | Mensaje informativo |
| 6 | Pato vuela con energía 100 | Ejecutar volar en Pato con energía 100 | 85 | 85 |
| 7 | Elefante intenta volar | Ejecutar volar en Elefante | Capacidad no soportada | Capacidad no soportada |
| 8 | Delfín nada con energía 5 | Ejecutar nadar en Delfín con energía 5 | Energía insuficiente | Energía insuficiente |
| 9 | Alimentar sin parámetros con energía 90 | Aplicar alimentación estándar con energía 90 | 100 | 100 |
| 10 | Descansar 30 min con energía 80 | Descansar 30 minutos con energía 80 | 100 | 100 |
| 11 | Duplicar animal | Duplicar un animal asignando un nuevo ID válido | Objeto independiente | Objeto independiente |
| 12 | Modificar copia | Cambiar nombre y hábitat de la copia | Original sin cambios | Original sin cambios |
| 13 | Eliminar animal | Eliminar un animal existente por su ID | Colecciones actualizadas | Colecciones actualizadas |
| 14 | Clasificar varias capacidades | Consultar animales con dos o más capacidades | Listas correspondientes | Listas correspondientes |
| 15 | Estadísticas sin animales | Solicitar estadísticas con el parque vacío | Sin errores | Sin errores |
| 16 | Opción inválida | Ingresar opción 99 en el menú principal | Mensaje y retorno al menú | Mensaje y retorno al menú |
| 17 | Buscar animal por nombre | Buscar un nombre registrado existente | Datos del animal mostrados | Datos del animal mostrados |
| 18 | Alimentar con cantidad | Alimentar con 3 unidades desde energía 70 | 85 y contador incrementado | 85 y contador incrementado |
| 19 | Descansar sin parámetros | Aplicar descanso estándar desde energía 50 | 60 | 60 |
| 20 | Jaguar trepa con energía 50 | Ejecutar trepar en Jaguar con energía 50 | 38 | 38 |
