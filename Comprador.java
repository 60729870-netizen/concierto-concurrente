public class Comprador extends Thread {
    private final String nombre;
    private final VentaEntradas sistema;

    // Cantidades configurables desde Main
    private final int compraFase1;
    private final int devolucionFase2;
    private final int compraFase3;

    // Contadores individuales
    private int totalHistoricoComprado = 0;
    private int entradasActuales = 0;
    private int faseActual = 1;

    public Comprador(String nombre, VentaEntradas sistema, int compraFase1, int devolucionFase2, int compraFase3) {
        this.nombre = nombre;
        this.sistema = sistema;
        this.compraFase1 = compraFase1;
        this.devolucionFase2 = devolucionFase2;
        this.compraFase3 = compraFase3;
    }

    public void setFaseActual(int faseActual) {
        this.faseActual = faseActual;
    }

    @Override
    public void run() {
        switch (faseActual) {
            case 1:
                if (compraFase1 > 0) {
                    sistema.comprarEntradas(this, compraFase1);
                }
                break;
            case 2:
                if (devolucionFase2 > 0) {
                    sistema.cancelarCompra(this, devolucionFase2);
                } else {
                    System.out.println(nombre + " no realiza devoluciones.");
                }
                break;
            case 3:
                if (compraFase3 > 0) {
                    sistema.comprarEntradas(this, compraFase3);
                }
                break;
        }
    }

    public synchronized void registrarCompra(int cantidad) {
        this.totalHistoricoComprado += cantidad;
        this.entradasActuales += cantidad;
    }

    public synchronized void registrarDevolucion(int cantidad) {
        this.entradasActuales -= cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public synchronized int getTotalHistoricoComprado() {
        return totalHistoricoComprado;
    }

    public synchronized int getEntradasActuales() {
        return entradasActuales;
    }
}