package umg.edu.progra.arboles;

/**
 * Clase principal que demuestra el uso del Arbol Binario de Busqueda (BST)
 * implementado manualmente, sin usar librerias como java.util.
 */
public class Principal {

    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        /*
         * Insertamos estos valores para formar el siguiente BST:
         *
         *               50
         *              /  \
         *            30    70
         *           /  \   / \
         *          20  40 60  80
         *         /
         *        10
         */
        int[] valores = { 50, 30, 70, 20, 40, 60, 80, 10 };
        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("===== Arbol Binario de Busqueda =====");
        System.out.println("Tamanio: " + arbol.tamanio());
        System.out.println("Altura:  " + arbol.altura());
        System.out.println("Minimo:  " + arbol.minimo());
        System.out.println("Maximo:  " + arbol.maximo());
        System.out.println("Hojas:   " + arbol.contarHojas());

        System.out.println("\n--- Representacion visual (rotada 90 grados) ---");
        arbol.imprimirArbol();

        System.out.println("\n--- Recorridos ---");
        System.out.print("InOrden    (ascendente): ");
        arbol.inOrden();

        System.out.print("PreOrden   (raiz primero): ");
        arbol.preOrden();

        System.out.print("PostOrden  (raiz al final): ");
        arbol.postOrden();

        System.out.print("Por niveles (BFS):         ");
        arbol.recorridoPorNiveles();

        System.out.println("\n--- Busquedas ---");
        System.out.println("Contiene 40? " + arbol.contiene(40));
        System.out.println("Contiene 99? " + arbol.contiene(99));

        System.out.println("\n================================================");
        System.out.println("PRUEBAS DE LOS 5 PROBLEMAS DE LA TAREA");
        System.out.println("================================================");

        // Problema 1: contar nodos recursivamente sin usar el campo tamanio.
        System.out.println("\n--- Problema 1: contarNodos() ---");
        System.out.println("contarNodos(): " + arbol.contarNodos());
        System.out.println("tamanio():      " + arbol.tamanio());
        System.out.println("Coinciden?      " + (arbol.contarNodos() == arbol.tamanio()));

        // Problema 2: probar un arbol balanceado y uno desbalanceado.
        System.out.println("\n--- Problema 2: esBalanceado() ---");
        System.out.println("Arbol principal balanceado? " + arbol.esBalanceado());

        ArbolBinarioBusqueda desbalanceado = new ArbolBinarioBusqueda();
        int[] valoresDesbalanceados = { 1, 2, 3, 4, 5 };
        for (int v : valoresDesbalanceados) {
            desbalanceado.insertar(v);
        }
        System.out.println("Arbol 1,2,3,4,5 balanceado? " + desbalanceado.esBalanceado());
        System.out.println("Representacion del arbol desbalanceado:");
        desbalanceado.imprimirArbol();

        // Problema 3: validar BST correcto y BST roto manualmente.
        System.out.println("\n--- Problema 3: esBSTValido() ---");
        System.out.println("Arbol principal es BST valido? " + arbol.esBSTValido());

        ArbolBinarioBusqueda arbolRoto = new ArbolBinarioBusqueda();
        arbolRoto.insertar(50);
        arbolRoto.insertar(30);
        arbolRoto.insertar(70);
        arbolRoto.getRaiz().izquierdo.derecho = new Nodo(999); // Rompe la regla: 999 queda al lado izquierdo de 50.
        System.out.println("Arbol roto es BST valido? " + arbolRoto.esBSTValido());
        System.out.println("Representacion del arbol roto:");
        arbolRoto.imprimirArbol();

        // Problema 4: ancestro comun mas bajo.
        System.out.println("\n--- Problema 4: ancestroComunMasBajo() ---");
        System.out.println("LCA(10, 40): " + arbol.ancestroComunMasBajo(10, 40));
        System.out.println("LCA(10, 80): " + arbol.ancestroComunMasBajo(10, 80));
        System.out.println("LCA(60, 80): " + arbol.ancestroComunMasBajo(60, 80));
        try {
            System.out.println("LCA(10, 99): " + arbol.ancestroComunMasBajo(10, 99));
        } catch (IllegalArgumentException e) {
            System.out.println("LCA(10, 99): " + e.getMessage());
        }

        // Problema 5: invertir el arbol como espejo.
        System.out.println("\n--- Problema 5: invertir() ---");
        System.out.println("Antes de invertir:");
        arbol.imprimirArbol();
        System.out.print("InOrden antes:   ");
        arbol.inOrden();

        arbol.invertir();

        System.out.println("Despues de invertir:");
        arbol.imprimirArbol();
        System.out.print("InOrden despues: ");
        arbol.inOrden();

        // Prueba adicional del problema 1 despues de eliminar nodos.
        System.out.println("\n--- Validacion despues de eliminar nodos ---");
        ArbolBinarioBusqueda arbolEliminacion = new ArbolBinarioBusqueda();
        for (int v : valores) {
            arbolEliminacion.insertar(v);
        }

        System.out.println("Antes de eliminar, contarNodos(): " + arbolEliminacion.contarNodos());
        System.out.println("Antes de eliminar, tamanio():      " + arbolEliminacion.tamanio());
        arbolEliminacion.eliminar(20);
        arbolEliminacion.eliminar(30);
        arbolEliminacion.eliminar(50);
        System.out.println("Despues de eliminar 20, 30 y 50:");
        System.out.print("InOrden: ");
        arbolEliminacion.inOrden();
        System.out.println("contarNodos(): " + arbolEliminacion.contarNodos());
        System.out.println("tamanio():      " + arbolEliminacion.tamanio());
        System.out.println("Coinciden?      " + (arbolEliminacion.contarNodos() == arbolEliminacion.tamanio()));
    }
}
