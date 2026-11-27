public class PruebaVentaEntradas {
    public static void main(String[] args) {
        VentaEntradas sistema = new VentaEntradas(6);
        Comprador c1 = new Comprador("Test 1", sistema, 4, 2, 1);

        // Fase 1: Compra 4 (límite máximo)
        c1.setFaseActual(1);
        c1.run();
        assert sistema.getComprasRealizadas() == 4 : "Debió comprar 4";
        assert sistema.getEntradasDisponibles() == 2 : "Debieron quedar 2 disponibles";

        // Fase 2: Devuelve 2
        c1.setFaseActual(2);
        c1.run();
        assert sistema.getEntradasCanceladas() == 2 : "Debió cancelar 2";
        assert sistema.getEntradasDisponibles() == 4 : "Debieron quedar 4 disponibles";

        // Fase 3: Intenta comprar 1 más, pero ya alcanzó su límite histórico de 4
        c1.setFaseActual(3);
        c1.run();
        assert c1.getTotalHistoricoComprado() == 4 : "No debe superar el límite histórico de 4";
        assert sistema.getComprasRealizadas() == 4 : "No debió permitir una 5ta compra";

        // Prueba de devolución excesiva (tiene 2, intenta devolver 5)
        int devueltas = sistema.cancelarCompra(c1, 5);
        assert devueltas == 2 : "Solo debía permitir devolver las 2 que conservaba";
        assert c1.getEntradasActuales() == 0 : "Debe quedar con 0 entradas en su poder";

        System.out.println("Todas las pruebas unitarias pasaron correctamente.");
    }
}