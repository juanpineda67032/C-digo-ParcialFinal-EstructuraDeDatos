import java.util.*;

class Evaluacion {
    String codigo;
    int estudiantes;
    String franja;
    boolean requiereComputador;
    boolean asignada;
    Sala salaAsignada;
    
    public Evaluacion(String codigo, int estudiantes, String franja, boolean requiereComputador) {
        this.codigo = codigo;
        this.estudiantes = estudiantes;
        this.franja = franja;
        this.requiereComputador = requiereComputador;
        this.asignada = false;
        this.salaAsignada = null;
    }
    
    @Override
    public String toString() {
        String estado = asignada ? "✓ Asignada a " + salaAsignada.codigo : "✗ Sin asignar";
        return codigo + " (" + estudiantes + " est, " + franja + ", " + 
               (requiereComputador ? "computador" : "sin computador") + ") - " + estado;
    }
}

class Sala {
    String codigo;
    int capacidad;
    Set<String> disponibilidad;
    boolean tieneComputador;
    Map<String, Integer> franjasOcupadas; // franja -> número de evaluaciones ocupando esa franja
    
    public Sala(String codigo, int capacidad, String[] disponibilidad, boolean tieneComputador) {
        this.codigo = codigo;
        this.capacidad = capacidad;
        this.disponibilidad = new HashSet<>(Arrays.asList(disponibilidad));
        this.tieneComputador = tieneComputador;
        this.franjasOcupadas = new HashMap<>();
    }
    
    public boolean estaDisponible(String franja) {
        return franjasOcupadas.getOrDefault(franja, 0) == 0;
    }
    
    public void ocuparFranja(String franja) {
        franjasOcupadas.put(franja, franjasOcupadas.getOrDefault(franja, 0) + 1);
    }
    
    public void liberarFranja(String franja) {
        int actual = franjasOcupadas.getOrDefault(franja, 0);
        if (actual > 0) {
            franjasOcupadas.put(franja, actual - 1);
        }
    }
    
    @Override
    public String toString() {
        return codigo + " (cap: " + capacidad + ", disp: " + disponibilidad + 
               ", " + (tieneComputador ? "computador" : "sin computador") + ")";
    }
}

public class Ejercicio4 {
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("SISTEMA DE ASIGNACIÓN MANUAL DE SALAS\n");
        
        // Datos del ejemplo
        List<Evaluacion> evaluaciones = new ArrayList<>();
        evaluaciones.add(new Evaluacion("EDA", 30, "18:00-20:00", true));
        evaluaciones.add(new Evaluacion("BD", 25, "18:00-20:00", true));
        evaluaciones.add(new Evaluacion("CALC", 40, "20:00-22:00", false));
        
        List<Sala> salas = new ArrayList<>();
        salas.add(new Sala("A101", 35, new String[]{"18:00-20:00", "20:00-22:00"}, true));
        salas.add(new Sala("A102", 30, new String[]{"18:00-20:00"}, true));
        salas.add(new Sala("B201", 50, new String[]{"20:00-22:00"}, false));
        
        // Mostrar estado inicial
        mostrarEstado(evaluaciones, salas);
        
        // Proceso de asignación
        while (true) {
            System.out.println("\n MENÚ:");
            System.out.println("  1. Asignar evaluación a sala");
            System.out.println("  2. Ver asignaciones actuales");
            System.out.println("  3. Finalizar y mostrar resultado");
            System.out.print("Opción: ");
            
            int opcion = leerEntero();
            
            if (opcion == 1) {
                asignarEvaluacion(evaluaciones, salas);
            } else if (opcion == 2) {
                mostrarEstado(evaluaciones, salas);
            } else if (opcion == 3) {
                break;
            } else {
                System.out.println("Opción inválida");
            }
        }
        
        // Resultado final
        System.out.println("\n RESULTADO FINAL ");
        mostrarEstado(evaluaciones, salas);
        
        int asignadas = 0;
        for (Evaluacion e : evaluaciones) {
            if (e.asignada) asignadas++;
        }
        
        if (asignadas == evaluaciones.size()) {
            System.out.println("\n ÉXITO: Todas las evaluaciones fueron asignadas correctamente.");
        } else {
            System.out.println("\n ADVERTENCIA: Quedaron " + (evaluaciones.size() - asignadas) + 
                             " evaluación(es) sin asignar.");
            System.out.println("   Puede continuar asignando o revisar las restricciones.");
        }
    }
    
    private static void asignarEvaluacion(List<Evaluacion> evaluaciones, List<Sala> salas) {
        // Mostrar evaluaciones no asignadas
        System.out.println("\n EVALUACIONES SIN ASIGNAR:");
        List<Evaluacion> noAsignadas = new ArrayList<>();
        for (int i = 0; i < evaluaciones.size(); i++) {
            if (!evaluaciones.get(i).asignada) {
                noAsignadas.add(evaluaciones.get(i));
                System.out.println("  " + (i+1) + ". " + evaluaciones.get(i));
            }
        }
        
        if (noAsignadas.isEmpty()) {
            System.out.println("  Todas las evaluaciones ya están asignadas.");
            return;
        }
        
        // Elegir evaluación
        System.out.print("\nElija evaluación (número): ");
        int idxEval = leerEntero() - 1;
        
        if (idxEval < 0 || idxEval >= evaluaciones.size() || evaluaciones.get(idxEval).asignada) {
            System.out.println(" Evaluación inválida o ya asignada.");
            return;
        }
        
        Evaluacion eval = evaluaciones.get(idxEval);
        
        // Mostrar salas disponibles (solo las que cumplen restricciones básicas)
        System.out.println("\n🏢 SALAS DISPONIBLES PARA " + eval.codigo + ":");
        List<Sala> salasPosibles = new ArrayList<>();
        for (int i = 0; i < salas.size(); i++) {
            Sala sala = salas.get(i);
            
            // Verificar restricciones
            boolean capacidadOk = sala.capacidad >= eval.estudiantes;
            boolean franjaOk = sala.disponibilidad.contains(eval.franja);
            boolean computadorOk = !eval.requiereComputador || sala.tieneComputador;
            boolean horarioLibre = sala.estaDisponible(eval.franja);
            
            if (capacidadOk && franjaOk && computadorOk && horarioLibre) {
                salasPosibles.add(sala);
                System.out.println("  " + (i+1) + ". " + sala);
            } else {
                System.out.println("  " + (i+1) + ". " + sala + "  NO VÁLIDA");
                if (!capacidadOk) System.out.println("       - Capacidad insuficiente");
                if (!franjaOk) System.out.println("       - Franja no disponible");
                if (!computadorOk) System.out.println("       - Requiere computador y sala no tiene");
                if (!horarioLibre) System.out.println("       - Sala ya ocupada en esa franja");
            }
        }
        
        if (salasPosibles.isEmpty()) {
            System.out.println("\n No hay salas válidas para " + eval.codigo);
            System.out.println("   Revise si puede reasignar otras evaluaciones.");
            return;
        }
        
        // Elegir sala
        System.out.print("\nElija sala (número): ");
        int idxSala = leerEntero() - 1;
        
        if (idxSala < 0 || idxSala >= salas.size()) {
            System.out.println(" Sala inválida.");
            return;
        }
        
        Sala sala = salas.get(idxSala);
        
        // Validar nuevamente (por si el usuario eligió una no válida)
        boolean capacidadOk = sala.capacidad >= eval.estudiantes;
        boolean franjaOk = sala.disponibilidad.contains(eval.franja);
        boolean computadorOk = !eval.requiereComputador || sala.tieneComputador;
        boolean horarioLibre = sala.estaDisponible(eval.franja);
        
        if (!capacidadOk || !franjaOk || !computadorOk || !horarioLibre) {
            System.out.println("\n Asignación inválida. La sala no cumple los requisitos.");
            System.out.println("   Por favor, elija una sala válida de la lista.");
            return;
        }
        
        // Realizar asignación
        eval.asignada = true;
        eval.salaAsignada = sala;
        sala.ocuparFranja(eval.franja);
        
        System.out.println("\n Asignación exitosa: " + eval.codigo + " → Sala " + sala.codigo);
    }
    
    private static void mostrarEstado(List<Evaluacion> evaluaciones, List<Sala> salas) {
        System.out.println("\n ESTADO ACTUAL");
        
        System.out.println("\n EVALUACIONES:");
        for (Evaluacion e : evaluaciones) {
            System.out.println("  " + e);
        }
        
        System.out.println("\n SALAS (con ocupación):");
        for (Sala s : salas) {
            System.out.print("  " + s);
            if (!s.franjasOcupadas.isEmpty()) {
                System.out.print(" → Ocupada: " + s.franjasOcupadas);
            }
            System.out.println();
        }
    }
    
    private static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}
