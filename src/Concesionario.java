import java.util.concurrent.Semaphore;

public class Concesionario {
    private static final int NUM_VEHICULOS = 4;
    private static final int NUM_CLIENTES = 9;
    private static Semaphore semaforo = new Semaphore(NUM_VEHICULOS);
    private static boolean[] vehiculosDisponibles = new boolean[NUM_VEHICULOS];

    public static void main(String[] args) {
        // Inicializar todos los vehículos 
        for (int i = 0; i < NUM_VEHICULOS; i++) {
            vehiculosDisponibles[i] = true;
        }
        System.out.println("=== SIMULACIÓN CONCESIONARIO ===");
        System.out.println("Vehículos disponibles: " + NUM_VEHICULOS);
        System.out.println("Clientes en espera: " + NUM_CLIENTES);
        System.out.println("Iniciando simulacion...\n");
        
        // Crear y iniciar los hilos 
        for (int i = 1; i <= NUM_CLIENTES; i++) {
            new Thread(new Cliente("Cliente_" + i, semaforo)).start();
            try {
                // Pausa 
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
         } }}

    public static synchronized int asignarVehiculo() {
        for (int i = 0; i < NUM_VEHICULOS; i++) {
            if (vehiculosDisponibles[i]) {
                vehiculosDisponibles[i] = false;
                return i + 1; // Los vehículos se numeran del 1 al 4
            }
        }
        return -1; 
    }
    public static synchronized void liberarVehiculo(int numeroVehiculo) {
        vehiculosDisponibles[numeroVehiculo - 1] = true;
    }
    static class Cliente implements Runnable {
        private String nombre;
        private Semaphore semaforo;
        private int vehiculoAsignado;

        public Cliente(String nombre, Semaphore semaforo) {
            this.nombre = nombre;
            this.semaforo = semaforo;
        }
        @Override
        public void run() {
            try {
                System.out.println(nombre + " llega al concesionario y espera...");
               
                semaforo.acquire();
   
                vehiculoAsignado = asignarVehiculo();
          
                System.out.println(nombre + " ... probando vehiculo ... " + vehiculoAsignado);
        
                int tiempoPrueba = (int) (Math.random() * 3000) + 2000;
                Thread.sleep(tiempoPrueba);
               
                System.out.println(nombre + " ... termino de probar el vehiculo ... " + vehiculoAsignado);
                
                liberarVehiculo(vehiculoAsignado);
                
                semaforo.release();
             
            } catch (InterruptedException e) {
                System.out.println(nombre + " fue interrumpido durante la prueba");
                Thread.currentThread().interrupt();
                }  } }}