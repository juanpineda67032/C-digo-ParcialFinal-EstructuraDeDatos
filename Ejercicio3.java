import java.util.*;

// Clase que representa un nodo en la estructura jerárquica
class Nodo {
    String nombre;
    String tipo; // Programa, Semestre, Curso, Unidad, Actividad
    List<Nodo> hijos;
    
    public Nodo(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.hijos = new ArrayList<>();
    }
    
    public void agregarHijo(Nodo hijo) {
        this.hijos.add(hijo);
    }
    
    @Override
    public String toString() {
        return nombre + " (" + tipo + ")";
    }
}

public class Ejercicio3 {
    
    public static void main(String[] args) {
        // Construir la estructura del ejemplo
        Nodo programa = new Nodo("Ingeniería", "Programa");
        
        Nodo semestre1 = new Nodo("Semestre 1", "Semestre");
        Nodo curso1 = new Nodo("Programación", "Curso");
        Nodo unidad1 = new Nodo("Introducción", "Unidad");
        unidad1.agregarHijo(new Nodo("Taller 1", "Actividad"));
        unidad1.agregarHijo(new Nodo("Quiz 1", "Actividad"));
        curso1.agregarHijo(unidad1);
        
        Nodo curso2 = new Nodo("Matemáticas", "Curso");
        Nodo unidad2 = new Nodo("Funciones", "Unidad");
        unidad2.agregarHijo(new Nodo("Taller 2", "Actividad"));
        curso2.agregarHijo(unidad2);
        
        semestre1.agregarHijo(curso1);
        semestre1.agregarHijo(curso2);
        
        programa.agregarHijo(semestre1);
        
        // Ejercicio 3.1: Contar actividades
        int totalActividades = contarActividades(programa);
        System.out.println(" EJERCICIO 3.1 ");
        System.out.println("Total de actividades: " + totalActividades);
        
        // Ejercicio 3.2: Profundidad máxima
        int profundidad = calcularProfundidadMaxima(programa);
        System.out.println("\n EJERCICIO 3.2");
        System.out.println("Profundidad máxima: " + profundidad);
        
        // Ejercicio 3.3: Buscar actividad
        String nombreBuscar = "Quiz 1";
        boolean existe = buscarActividad(programa, nombreBuscar);
        System.out.println("\n EJERCICIO 3.3");
        System.out.println("¿Existe la actividad '" + nombreBuscar + "'? " + (existe ? "Sí" : "No"));
        
        nombreBuscar = "Taller 3";
        existe = buscarActividad(programa, nombreBuscar);
        System.out.println("¿Existe la actividad '" + nombreBuscar + "'? " + (existe ? "Sí" : "No"));
        
        // Ejercicio 3.4: Imprimir estructura con indentación
        System.out.println("\n EJERCICIO 3.4");
        imprimirEstructura(programa, 0);
    }
    
    // 3.1 Contar el número total de actividades
    public static int contarActividades(Nodo nodo) { //Caso base 1: Si el nodo es null, no hay actividades
        if (nodo == null) return 0;
        
        int contador = 0;
        
        // Si este nodo es una actividad, cuenta 1
        if (nodo.tipo.equals("Actividad")) {
            contador = 1;
        }
        
        // Recursivamente contar actividades en los hijos
        for (Nodo hijo : nodo.hijos) {
            contador += contarActividades(hijo);
        }
        
        return contador;
    }
    
    // 3.2 Calcular la profundidad máxima
    public static int calcularProfundidadMaxima(Nodo nodo) {
        if (nodo == null) return 0; // Caso base 2: Si el nodo es null, la profundidad es 0
        
        
        if (nodo.hijos.isEmpty()) {
            return 1;
        }
        
        int maxProfundidadHijos = 0;
        for (Nodo hijo : nodo.hijos) {
            int profHijo = calcularProfundidadMaxima(hijo);
            if (profHijo > maxProfundidadHijos) {
                maxProfundidadHijos = profHijo;
            }
        }
        
        // 1 (este nodo) + la máxima profundidad de sus hijos
        return 1 + maxProfundidadHijos;
    }
    
    // 3.3 Buscar si existe una actividad con un nombre dado
    public static boolean buscarActividad(Nodo nodo, String nombre) { // Caso base 3: Si el nodo es null, no se encontró la actividad
        if (nodo == null) return false;
        
        // Si este nodo es una actividad y coincide el nombre
        if (nodo.tipo.equals("Actividad") && nodo.nombre.equals(nombre)) {
            return true;
        }
        
        // Buscar recursivamente en los hijos
        for (Nodo hijo : nodo.hijos) {
            if (buscarActividad(hijo, nombre)) {
                return true;
            }
        }
        
        return false;
    }
    
    // 3.4 Imprimir la estructura con indentación
    public static void imprimirEstructura(Nodo nodo, int nivel) {
        if (nodo == null) return; // Caso base 4: Si el nodo es null, no hay nada que imprimir
        
        // Imprimir indentación según el nivel
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        
        // Imprimir el nodo
        System.out.println(nodo);
        
        // Recursivamente imprimir los hijos con un nivel más
        for (Nodo hijo : nodo.hijos) {
            imprimirEstructura(hijo, nivel + 1);
        }
    }
}