# Tarea: Árbol Binario de Búsqueda (BST) en Java

## Datos generales

- Curso: Programación 3
- Tema: Árbol Binario de Búsqueda (BST)
- Proyecto: Maven en Java
- Paquete principal: `umg.edu.progra.arboles`

## Objetivo

Completar la implementación de un Árbol Binario de Búsqueda agregando cinco métodos nuevos y demostrando su funcionamiento desde la clase `Principal`.

## Estructura del proyecto

```text
arboles/
├── pom.xml
├── README.md
└── src/main/java/umg/edu/progra/arboles/
    ├── Nodo.java
    ├── ArbolBinarioBusqueda.java
    └── Principal.java
```

## Cómo compilar y ejecutar

Desde la carpeta del proyecto `arboles/` ejecutar:

```bash
mvn compile
java -cp target/classes umg.edu.progra.arboles.Principal
```

También puede abrirse en Eclipse como proyecto Maven y ejecutar la clase `Principal`.

## Métodos implementados

### Problema 1: `contarNodos()`

Cuenta todos los nodos del árbol usando recursividad. No usa el campo `tamanio`.

Ejemplo de salida:

```text
contarNodos(): 8
tamanio():      8
Coinciden?      true
```

### Problema 2: `esBalanceado()`

Verifica si el árbol está balanceado. Un árbol está balanceado cuando en cada nodo la diferencia entre la altura izquierda y derecha es menor o igual a 1.

Ejemplo de salida:

```text
Arbol principal balanceado? true
Arbol 1,2,3,4,5 balanceado? false
```

### Problema 3: `esBSTValido()`

Valida que el árbol cumpla la propiedad de BST: los valores menores van al subárbol izquierdo y los mayores al subárbol derecho.

Ejemplo de salida:

```text
Arbol principal es BST valido? true
Arbol roto es BST valido? false
```

### Problema 4: `ancestroComunMasBajo(int a, int b)`

Devuelve el ancestro común más bajo de dos valores existentes en el BST. Si uno de los valores no existe, lanza `IllegalArgumentException`.

Ejemplo de salida:

```text
LCA(10, 40): 30
LCA(10, 80): 50
LCA(60, 80): 70
LCA(10, 99): Ambos valores deben existir en el arbol
```

### Problema 5: `invertir()`

Invierte el árbol completo como espejo, intercambiando recursivamente los hijos izquierdo y derecho de cada nodo.

Ejemplo de salida:

```text
InOrden antes:   10 20 30 40 50 60 70 80
InOrden despues: 80 70 60 50 40 30 20 10
```

## Evidencia de pruebas

La clase `Principal` muestra en consola las pruebas de los cinco problemas:

1. Conteo recursivo de nodos.
2. Árbol balanceado y árbol desbalanceado.
3. BST válido y BST roto manualmente.
4. Ancestro común más bajo con valores existentes y caso de error.
5. Árbol antes y después de invertirlo.

## Restricciones cumplidas

- No se usó `java.util.*`.
- No se usaron librerías externas para la estructura del árbol.
- Los métodos nuevos están en `ArbolBinarioBusqueda`.
- Todos los métodos nuevos se prueban desde `Principal`.
- El proyecto compila correctamente.

## Commits sugeridos

```bash
git add src/main/java/umg/edu/progra/arboles/ArbolBinarioBusqueda.java src/main/java/umg/edu/progra/arboles/Principal.java README.md
git commit -m "feat: problema 1 contar nodos recursivo"
git commit -m "feat: problema 2 validar arbol balanceado"
git commit -m "feat: problema 3 validar propiedad BST"
git commit -m "feat: problema 4 implementar ancestro comun mas bajo"
git commit -m "feat: problema 5 invertir arbol espejo"
```

Si ya se agregaron todos los cambios de una vez, también se puede hacer un solo commit:

```bash
git add .
git commit -m "feat: resolver ejercicios BST"
```
## Evidencias

Las capturas de compilación, ejecución, pruebas y subida a GitHub se encuentran en el siguiente archivo:

[evidencias/Tarea arboles.pdf](evidencias/Tarea arboles.pdf)