/*
 * TAD Reserva
 *
 * Datos:
 *   - sala: Sala
 *   - cliente: String
 *   - personas: int
 *   - horaInicio: int
 *   - horaFin: int
 *
 * Operaciones:
 *   - Reserva(sala, cliente, personas, horaInicio, horaFin): crea la reserva
 *   - getSala(): recibe nada, devuelve Sala
 *   - getCliente(): recibe nada, devuelve String
 *   - getHoraInicio(): recibe nada, devuelve int
 *   - getHoraFin(): recibe nada, devuelve int
 *   - calcularDuracion(): recibe nada, devuelve int (horas)
 *   - calcularCosto(): recibe nada, devuelve double (pesos, con descuento si dura 4h o mas)
 *   - seCruzaCon(otra): recibe una Reserva, devuelve boolean
 */
package evaluacion_2.ej1;

public class Reserva {

    private Sala sala;
    private String cliente;
    private int personas;
    private int horaInicio;
    private int horaFin;

    public Reserva(Sala sala, String cliente, int personas, int horaInicio, int horaFin) {
        this.sala = sala;
        this.cliente = cliente;
        this.personas = personas;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public Sala getSala() {
        return sala;
    }

    public String getCliente() {
        return cliente;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getHoraFin() {
        return horaFin;
    }

    public int calcularDuracion() {
        return horaFin - horaInicio;
    }

    public double calcularCosto() {
        double costo = calcularDuracion() * sala.getPrecioHora();
        if (calcularDuracion() >= 4) {
            costo = costo * 0.9;
        }
        return costo;
    }

    public boolean seCruzaCon(Reserva otra) {
        if (this.sala != otra.sala) {
            return false;
        }
        return this.horaInicio < otra.horaFin && otra.horaInicio < this.horaFin;
    }
}
