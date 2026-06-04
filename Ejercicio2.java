import java.util.*;

class Accion {
    String tipo;
    int numeroPregunta;
    
    public Accion(String tipo, int numeroPregunta) {
        this.tipo = tipo;
        this.numeroPregunta = numeroPregunta;
    }
    
    public Accion(String tipo) {
        this(tipo, -1);
    }
    
    @Override
    public String toString() {
        if (numeroPregunta != -1) {
            return tipo + "(" + numeroPregunta + ")";
        }
        return tipo;
    }
}

public class Ejercicio2 {
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("VALIDADOR DE TRAZAS DE NAVEGACIÓN");
        System.out.println("Acciones disponibles:");
        System.out.println("  1. ABRIR_PREGUNTA(n)");
        System.out.println("  2. RESPONDER(n)");
        System.out.println("  3. GUARDAR(n)");
        System.out.println("  4. VOLVER");
        System.out.println("  5. ENVIAR");
        System.out.println("  6. TERMINAR (validar la traza ingresada)");
        System.out.println();
        
        Queue<Accion> colaAcciones = new LinkedList<>();
        
        // Menú para ingresar acciones
        while (true) {
            System.out.println("\n--- ACCIÓN " + (colaAcciones.size() + 1) + " ---");
            System.out.print("Elija opción (1-6): ");
            int opcion = leerEntero();
            
            if (opcion == 6) {
                break;
            }
            
            Accion nuevaAccion = null;
            
            switch (opcion) {
                case 1: // ABRIR_PREGUNTA
                    System.out.print("Número de pregunta: ");
                    int numAbrir = leerEntero();
                    nuevaAccion = new Accion("ABRIR_PREGUNTA", numAbrir);
                    break;
                    
                case 2: // RESPONDER
                    System.out.print("Número de pregunta a responder: ");
                    int numResponder = leerEntero();
                    nuevaAccion = new Accion("RESPONDER", numResponder);
                    break;
                    
                case 3: // GUARDAR
                    System.out.print("Número de pregunta a guardar: ");
                    int numGuardar = leerEntero();
                    nuevaAccion = new Accion("GUARDAR", numGuardar);
                    break;
                    
                case 4: // VOLVER
                    nuevaAccion = new Accion("VOLVER");
                    break;
                    
                case 5: // ENVIAR
                    nuevaAccion = new Accion("ENVIAR");
                    break;
                    
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    continue;
            }
            
            colaAcciones.add(nuevaAccion);
            System.out.println("Acción agregada: " + nuevaAccion);
        }
        
        // Mostrar la traza ingresada
        System.out.println("\n TRAZA INGRESADA:");
        int i = 1;
        for (Accion a : colaAcciones) {
            System.out.println("   " + i + ". " + a);
            i++;
        }
        
        // Validar la traza
        System.out.println("\n VALIDANDO TRAZA...\n");
        validarTraza(colaAcciones);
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
    
    public static void validarTraza(Queue<Accion> colaAcciones) {
        Stack<Integer> pilaContexto = new Stack<>();
        int paso = 1;
        
        // Crear una copia para no destruir la original al mostrarla
        Queue<Accion> copia = new LinkedList<>(colaAcciones);
        
        while (!copia.isEmpty()) {
            Accion accion = copia.poll();
            
            System.out.print("Paso " + paso + ": " + accion);
            
            switch (accion.tipo) {
                case "ABRIR_PREGUNTA":
                    pilaContexto.push(accion.numeroPregunta);
                    System.out.println(" Pregunta " + accion.numeroPregunta + " abierta. Pila: " + pilaContexto);
                    break;
                    
                case "RESPONDER":
                    if (pilaContexto.isEmpty()) {
                        System.out.println(" ERROR: No hay pregunta abierta para responder.");
                        return;
                    }
                    int preguntaActual = pilaContexto.peek();
                    if (preguntaActual == accion.numeroPregunta) {
                        System.out.println(" Respuesta correcta a pregunta " + accion.numeroPregunta);
                    } else {
                        System.out.println(" ERROR: Se intenta responder pregunta " + accion.numeroPregunta + 
                                         " pero la pregunta activa es " + preguntaActual);
                        return;
                    }
                    break;
                    
                case "GUARDAR":
                    if (pilaContexto.isEmpty()) {
                        System.out.println(" ERROR: No hay pregunta abierta para guardar.");
                        return;
                    }
                    int preguntaGuardar = pilaContexto.peek();
                    if (preguntaGuardar == accion.numeroPregunta) {
                        System.out.println(" Guardado correcto de pregunta " + accion.numeroPregunta);
                    } else {
                        System.out.println(" ERROR: Se intenta guardar pregunta " + accion.numeroPregunta + 
                                         " pero la pregunta activa es " + preguntaGuardar);
                        return;
                    }
                    break;
                    
                case "VOLVER":
                    if (pilaContexto.isEmpty()) {
                        System.out.println(" ERROR: No hay pregunta a la que volver (pila vacía).");
                        return;
                    }
                    int preguntaCerrada = pilaContexto.pop();
                    System.out.println(" Se cerró pregunta " + preguntaCerrada + 
                                     ". Pila restante: " + pilaContexto);
                    break;
                    
                case "ENVIAR":
                    if (pilaContexto.isEmpty()) {
                        System.out.println(" ENVIAR válido. No hay preguntas abiertas.");
                    } else {
                        System.out.println(" ERROR: Hay preguntas abiertas sin cerrar: " + pilaContexto);
                        return;
                    }
                    break;
                    
                default:
                    System.out.println("  ERROR: Acción desconocida: " + accion.tipo);
                    return;
            }
            paso++;
        }
        
        // Si terminó el bucle sin errores
        if (pilaContexto.isEmpty()) {
            System.out.println("\n RESULTADO: TRAZA VÁLIDA");
        } else {
            System.out.println("\n RESULTADO: TRAZA INVÁLIDA - Quedaron preguntas abiertas sin cerrar: " + pilaContexto);
        }
    }
}