import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

// Clase que representa una solicitud
class Solicitud {
    int idSolicitud;
    int codigoEstudiante;
    String tipo;
    String prioridad;
    String fechaRegistro;
    String estado;
    Solicitud siguiente;

    public Solicitud(int idSolicitud, int codigoEstudiante, String tipo, 
                     String prioridad, String fechaRegistro, String estado) {
        this.idSolicitud = idSolicitud;
        this.codigoEstudiante = codigoEstudiante;
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
        this.siguiente = null;
    }

    @Override
    public String toString() {
        return "[" + idSolicitud + ", " + codigoEstudiante + ", " + tipo + 
               ", " + prioridad + ", " + fechaRegistro + ", " + estado + "]";
    }
}

// Clase que maneja la lista enlazada
class ListaSolicitudes {
    private Solicitud cabeza;

    public ListaSolicitudes() {
        this.cabeza = null;
    }

    // 1. Insertar al final
    public void insertarAlFinal(Solicitud nueva) {
        if (cabeza == null) {
            cabeza = nueva;
            return;
        }
        Solicitud actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nueva;
    }

    // 2. Eliminar duplicados por idSolicitud
    public void eliminarDuplicados() {
        if (cabeza == null) return;
        
        Set<Integer> idsVistos = new HashSet<>();
        Solicitud actual = cabeza;
        Solicitud anterior = null;
        
        while (actual != null) {
            if (idsVistos.contains(actual.idSolicitud)) {
                // Eliminar actual
                anterior.siguiente = actual.siguiente;
            } else {
                idsVistos.add(actual.idSolicitud);
                anterior = actual;
            }
            actual = actual.siguiente;
        }
    }

    // 3. Mover prioridad alta al inicio (sin sort)
    public void moverAltasAlInicio() {
        if (cabeza == null) return;
        
        ListaSolicitudes altas = new ListaSolicitudes();
        ListaSolicitudes noAltas = new ListaSolicitudes();
        
        Solicitud actual = cabeza;
        while (actual != null) {
            // Crear copia para no modificar la original
            Solicitud copia = new Solicitud(actual.idSolicitud, actual.codigoEstudiante,
                                           actual.tipo, actual.prioridad, 
                                           actual.fechaRegistro, actual.estado);
            if (actual.prioridad.equals("alta")) {
                altas.insertarAlFinal(copia);
            } else {
                noAltas.insertarAlFinal(copia);
            }
            actual = actual.siguiente;
        }
        
        // Concatenar: altas + noAltas
        if (altas.cabeza == null) {
            this.cabeza = noAltas.cabeza;
        } else {
            Solicitud ultimaAlta = altas.cabeza;
            while (ultimaAlta.siguiente != null) {
                ultimaAlta = ultimaAlta.siguiente;
            }
            ultimaAlta.siguiente = noAltas.cabeza;
            this.cabeza = altas.cabeza;
        }
    }

    // 4. Eliminar solicitudes con estado "cancelada"
    public void eliminarCanceladas() {
        while (cabeza != null && cabeza.estado.equals("cancelada")) {
            cabeza = cabeza.siguiente;
        }
        
        if (cabeza == null) return;
        
        Solicitud actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.estado.equals("cancelada")) {
                actual.siguiente = actual.siguiente.siguiente;
            } else {
                actual = actual.siguiente;
            }
        }
    }

    // Mostrar lista
    public void mostrar() {
        if (cabeza == null) {
            System.out.println("La lista está vacía");
            return;
        }
        Solicitud actual = cabeza;
        int contador = 1;
        while (actual != null) {
            System.out.println(contador + ". " + actual);
            actual = actual.siguiente;
            contador++;
        }
        System.out.println("Total: " + (contador-1) + " solicitudes");
        System.out.println("------------------------");
    }
}

// Clase principal
public class Ejercicio1 {
    private static Scanner sc = new Scanner(System.in);
    
    // Listas de valores válidos para validación
    private static final Set<String> TIPOS_VALIDOS = Set.of(
        "homologacion", "cancelacion", "supletorio", "reingreso", "validacion"
    );
    private static final Set<String> PRIORIDADES_VALIDAS = Set.of("alta", "media", "baja");
    private static final Set<String> ESTADOS_VALIDOS = Set.of("activa", "cancelada");
    
    public static void main(String[] args) {
        ListaSolicitudes lista = new ListaSolicitudes();
        
        // Menú de opciones para ingresar datos
        System.out.println("=== SISTEMA DE SOLICITUDES ACADÉMICAS ===");
        System.out.println("¿Cómo desea ingresar las solicitudes?");
        System.out.println("1. Usar ejemplo del enunciado");
        System.out.println("2. Ingresar manualmente por consola");
        System.out.println("3. Salir");
        System.out.print("Opción: ");
        
        int opcion = leerEntero();
        
        switch(opcion) {
            case 1:
                cargarEjemplo(lista);
                break;
            case 2:
                ingresarManual(lista);
                break;
            case 3:
                System.out.println("Saliendo...");
                return;
            default:
                System.out.println("Opción inválida. Usando ejemplo por defecto.");
                cargarEjemplo(lista);
        }
        
        // Procesar la lista
        System.out.println("\nLISTA ORIGINAL ");
        lista.mostrar();
        
        System.out.println("\n PASO 1: ELIMINAR DUPLICADOS (por idSolicitud)");
        lista.eliminarDuplicados();
        lista.mostrar();
        
        System.out.println("\n PASO 2: MOVER PRIORIDAD ALTA AL INICIO");
        lista.moverAltasAlInicio();
        lista.mostrar();
        
        System.out.println("\n PASO 3: ELIMINAR SOLICITUDES CANCELADAS");
        lista.eliminarCanceladas();
        lista.mostrar();
        
        System.out.println("\n PROCESO COMPLETADO CON ÉXITO");
    }
    
    // Método para leer enteros con validación básica
    private static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Error: Ingrese un número válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
    
    // Método para leer String no vacío
    private static String leerStringNoVacio(String mensaje) {
        String entrada;
        do {
            System.out.print(mensaje);
            entrada = sc.nextLine().trim().toLowerCase();
            if (entrada.isEmpty()) {
                System.out.println("Error: No puede estar vacío.");
            }
        } while (entrada.isEmpty());
        return entrada;
    }
    
    // Validar tipo de solicitud
    private static String validarTipo() {
        String tipo;
        do {
            tipo = leerStringNoVacio("Tipo (Homologacion/Cancelacion/Supletorio/Reingreso/Validacion): ");
            if (!TIPOS_VALIDOS.contains(tipo)) {
                System.out.println("Error: Tipo inválido. Opciones: Homologacion, Cancelacion, Supletorio, Reingreso, Validacion");
            }
        } while (!TIPOS_VALIDOS.contains(tipo));
        return tipo;
    }
    
    // Validar prioridad
    private static String validarPrioridad() {
        String prioridad;
        do {
            prioridad = leerStringNoVacio("Prioridad (alta/media/baja): ");
            if (!PRIORIDADES_VALIDAS.contains(prioridad)) {
                System.out.println("Error: Prioridad inválida. Opciones: alta, media, baja");
            }
        } while (!PRIORIDADES_VALIDAS.contains(prioridad));
        return prioridad;
    }
    
    // Validar estado
    private static String validarEstado() {
        String estado;
        do {
            estado = leerStringNoVacio("Estado (activa/cancelada): ");
            if (!ESTADOS_VALIDOS.contains(estado)) {
                System.out.println("Error: Estado inválido. Opciones: activa, cancelada");
            }
        } while (!ESTADOS_VALIDOS.contains(estado));
        return estado;
    }
    
    // Validar fecha (formato YYYY-MM-DD simple)
    private static String validarFecha() {
        String fecha;
        boolean fechaValida;
        do {
            fecha = leerStringNoVacio("Fecha (YYYY-MM-DD): ");
            fechaValida = fecha.matches("\\d{4}-\\d{2}-\\d{2}");
            if (!fechaValida) {
                System.out.println("Error: Formato de fecha inválido. Use YYYY-MM-DD (ej: 2026-06-01)");
            }
        } while (!fechaValida);
        return fecha;
    }
    
    // Cargar el ejemplo del enunciado
    private static void cargarEjemplo(ListaSolicitudes lista) {
        System.out.println("\nCargando ejemplo del enunciado...");
        lista.insertarAlFinal(new Solicitud(101, 20241001, "homologacion", "media", "2026-06-01", "activa"));
        lista.insertarAlFinal(new Solicitud(102, 20241002, "cancelacion", "alta", "2026-06-01", "activa"));
        lista.insertarAlFinal(new Solicitud(101, 20241001, "homologacion", "media", "2026-06-01", "activa")); // duplicado
        lista.insertarAlFinal(new Solicitud(103, 20241003, "supletorio", "alta", "2026-06-02", "cancelada"));
        lista.insertarAlFinal(new Solicitud(104, 20241004, "reingreso", "baja", "2026-06-02", "activa"));
        lista.insertarAlFinal(new Solicitud(105, 20241005, "validacion", "alta", "2026-06-03", "activa"));
        System.out.println("Ejemplo cargado correctamente.");
    }
    
    // Ingresar solicitudes manualmente con validaciones
    private static void ingresarManual(ListaSolicitudes lista) {
        System.out.print("\n¿Cuántas solicitudes va a ingresar? ");
        int cantidad = leerEntero();
        
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida. No se ingresaron solicitudes.");
            return;
        }
        
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n SOLICITUD " + (i+1) + ":");
            
            System.out.print("ID Solicitud (entero positivo): ");
            int id = leerEntero();
            
            System.out.print("Código Estudiante (entero): ");
            int codigo = leerEntero();
            
            String tipo = validarTipo();
            
            String prioridad = validarPrioridad();
            
            String fecha = validarFecha();
            
            String estado = validarEstado();
            
            lista.insertarAlFinal(new Solicitud(id, codigo, tipo, prioridad, fecha, estado));
            System.out.println(" Solicitud " + (i+1) + " registrada.");
        }
        System.out.println("\n Se ingresaron " + cantidad + " solicitudes correctamente.");
    }
}