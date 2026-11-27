public class VentaEntradas {
    private int entradasDisponibles;
    private int comprasRealizadas = 0;
    private int entradasCanceladas = 0;

    public VentaEntradas(int stockInicial) {
        this.entradasDisponibles = stockInicial;
    }

    // Operación de compra protegida con synchronized
    public synchronized int comprarEntradas(Comprador comprador, int cantidadSolicitada) {
        int compradasEnEstaOperacion = 0;

        for (int i = 0; i < cantidadSolicitada; i++) {
            // Verifica que haya stock y que el comprador no supere el máximo de 4 históricas
            if (entradasDisponibles > 0 && comprador.getTotalHistoricoComprado() < 4) {
                entradasDisponibles--;
                comprasRealizadas++;
                comprador.registrarCompra(1);
                compradasEnEstaOperacion++;
            } else {
                break;
            }
        }

        System.out.println(comprador.getNombre() + " intentó comprar " + cantidadSolicitada +
                " -> compró " + compradasEnEstaOperacion +
                " (Histórico: " + comprador.getTotalHistoricoComprado() + "/4, En poder: " + comprador.getEntradasActuales() + ")");
        return compradasEnEstaOperacion;
    }

    // Operación de cancelación protegida con synchronized
    public synchronized int cancelarCompra(Comprador comprador, int cantidadADevolver) {
        int devueltasEnEstaOperacion = 0;

        for (int i = 0; i < cantidadADevolver; i++) {
            // Impide devolver más entradas de las que conserva actualmente
            if (comprador.getEntradasActuales() > 0) {
                entradasDisponibles++;
                entradasCanceladas++;
                comprador.registrarDevolucion(1);
                devueltasEnEstaOperacion++;
            } else {
                break;
            }
        }

        System.out.println(comprador.getNombre() + " intentó devolver " + cantidadADevolver +
                " -> devolvió " + devueltasEnEstaOperacion +
                " (En poder: " + comprador.getEntradasActuales() + ")");
        return devueltasEnEstaOperacion;
    }

    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    public synchronized int getComprasRealizadas() {
        return comprasRealizadas;
    }

    public synchronized int getEntradasCanceladas() {
        return entradasCanceladas;
    }

    public synchronized int getVentasNetas() {
        return comprasRealizadas - entradasCanceladas;
    }

    public synchronized void mostrarEstadoFase(String nombreFase) {
        System.out.println("--- Resumen " + nombreFase + " ---");
        System.out.println("Stock disponible: " + getEntradasDisponibles());
        System.out.println("Ventas netas: " + getVentasNetas());
        System.out.println("--------------------------------");
    }
}