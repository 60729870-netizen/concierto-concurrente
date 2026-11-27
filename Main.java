public class Main {
    public static void main(String[] args) {
        // 1. Iniciar con 6 entradas disponibles
        VentaEntradas sistema = new VentaEntradas(6);

        // 7. Establecer cantidades de compra y devolución antes de iniciar
        // Formato: (Nombre, Sistema, CompraFase1, DevolucionFase2, CompraFase3)
        Comprador c1 = new Comprador("Comprador 1", sistema, 3, 2, 1);
        Comprador c2 = new Comprador("Comprador 2", sistema, 2, 1, 1);
        Comprador c3 = new Comprador("Comprador 3", sistema, 1, 0, 1);

        try {
            // ================= FASE 1: COMPRAS INICIALES =================
            System.out.println("=== INICIANDO FASE 1: COMPRAS INICIALES ===");
            c1.setFaseActual(1);
            c2.setFaseActual(1);
            c3.setFaseActual(1);

            c1.start();
            c2.start();
            c3.start();

            c1.join();
            c2.join();
            c3.join();
            sistema.mostrarEstadoFase("Fase 1");

            // ================= FASE 2: CANCELACIONES =================
            System.out.println("\n=== INICIANDO FASE 2: CANCELACIONES ===");
            // En Java un Thread no se puede reiniciar con start(), creamos nuevos hilos
            // que ejecutan la siguiente fase sobre el mismo objeto Comprador
            c1.setFaseActual(2);
            c2.setFaseActual(2);
            c3.setFaseActual(2);

            Thread t1Fase2 = new Thread(c1);
            Thread t2Fase2 = new Thread(c2);
            Thread t3Fase2 = new Thread(c3);

            t1Fase2.start();
            t2Fase2.start();
            t3Fase2.start();

            t1Fase2.join();
            t2Fase2.join();
            t3Fase2.join();
            sistema.mostrarEstadoFase("Fase 2");

            // ================= FASE 3: SEGUNDA COMPRA =================
            System.out.println("\n=== INICIANDO FASE 3: SEGUNDA COMPRA ===");
            c1.setFaseActual(3);
            c2.setFaseActual(3);
            c3.setFaseActual(3);

            Thread t1Fase3 = new Thread(c1);
            Thread t2Fase3 = new Thread(c2);
            Thread t3Fase3 = new Thread(c3);

            t1Fase3.start();
            t2Fase3.start();
            t3Fase3.start();

            t1Fase3.join();
            t2Fase3.join();
            t3Fase3.join();
            sistema.mostrarEstadoFase("Fase 3");

            // ================= RESULTADO FINAL =================
            System.out.println("\n==========================================");
            System.out.println("RESULTADO AL FINALIZAR LA SIMULACIÓN:");
            System.out.println("- Compras realizadas: " + sistema.getComprasRealizadas() + " entradas.");
            System.out.println("- Entradas canceladas: " + sistema.getEntradasCanceladas() + " entradas.");
            System.out.println("- Entradas vendidas netas: " + sistema.getVentasNetas() + " entradas.");
            System.out.println("- Entradas disponibles: " + sistema.getEntradasDisponibles() + ".");
            System.out.println("==========================================");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("La simulación fue interrumpida.");
        }
    }
}