/*
 * Pregunta escrita
 *
 * 1. Por que esta clase no tiene setSaldo?
 *    Porque el saldo es dinero real y solo debe cambiar por las reglas del negocio
 *    (recargar y pagarViaje). Con un setSaldo cualquier parte del programa podria
 *    escribir un saldo inventado, saltandose los limites de recarga, el cobro del
 *    viaje y el control del viaje de emergencia.
 *
 * 2. Que pasaria en la prueba de encapsulamiento si getViajes() devolviera la lista original?
 *    El main hace historial.clear() sobre lo que le devolvieron. Si fuera la lista original,
 *    esa llamada vaciaria el historial real de la tarjeta y la ultima linea diria
 *    "Viajes en la tarjeta: 0" en vez de 6. Con la copia solo se vacia la copia.
 */
package evaluacion_2.ej2;

import java.util.ArrayList;

public class TarjetaTransporte {

	public static final int TARIFA = 3000;
	public static final int TARIFA_TRANSBORDO = 500;
	public static final int VENTANA_TRANSBORDO = 60;
	public static final int SALDO_MAXIMO = 50000;
	public static final int RECARGA_MINIMA = 2000;

	private String codigo;
	private String titular;
	private int saldo;
	private boolean emergenciaUsada;
	private ArrayList<Viaje> viajes;

	public TarjetaTransporte(String codigo, String titular) {
		this.codigo = codigo;
		this.saldo = 0;
		this.emergenciaUsada = false;
		this.viajes = new ArrayList<>();
		setTitular(titular);
	}

	public String getCodigo() {
		return codigo;
	}

	public String getTitular() {
		return titular;
	}

	public int getSaldo() {
		return saldo;
	}

	public boolean isEmergenciaUsada() {
		return emergenciaUsada;
	}

	public ArrayList<Viaje> getViajes() {
		return new ArrayList<>(viajes);
	}

	public void setTitular(String titular) {
		if (titular == null) {
			return;
		}
		String limpio = titular.trim();
		if (limpio.length() >= 3) {
			this.titular = limpio;
		}
	}

	public boolean recargar(int monto) {
		if (monto < RECARGA_MINIMA || monto % 1000 != 0 || saldo + monto > SALDO_MAXIMO) {
			return false;
		}
		saldo += monto;
		if (saldo >= 0) {
			emergenciaUsada = false;
		}
		return true;
	}

	public boolean pagarViaje(String linea, int minuto) {
		Viaje ultimo = ultimoViaje();
		if (ultimo != null && minuto <= ultimo.getMinuto()) {
			return false;
		}

		int costo = calcularTarifa(linea, minuto);

		if (saldo >= costo) {
			String tipo = (costo == TARIFA_TRANSBORDO) ? "TRANSBORDO" : "NORMAL";
			saldo -= costo;
			viajes.add(new Viaje(linea, minuto, costo, tipo));
			return true;
		}
		if (!emergenciaUsada) {
			saldo -= costo;
			emergenciaUsada = true;
			viajes.add(new Viaje(linea, minuto, costo, "EMERGENCIA"));
			return true;
		}
		return false;
	}

	private Viaje ultimoViaje() {
		if (viajes.isEmpty()) {
			return null;
		}
		return viajes.get(viajes.size() - 1);
	}

	private int calcularTarifa(String linea, int minuto) {
		Viaje ultimo = ultimoViaje();
		if (ultimo != null && minuto - ultimo.getMinuto() <= VENTANA_TRANSBORDO && !ultimo.getLinea().equals(linea)) {
			return TARIFA_TRANSBORDO;
		}
		return TARIFA;
	}

	public int calcularTotalGastado() {
		int total = 0;
		for (Viaje v : viajes) {
			total += v.getValorCobrado();
		}
		return total;
	}

	public int contarViajes(String tipo) {
		int cantidad = 0;
		for (Viaje v : viajes) {
			if (v.getTipo().equals(tipo)) {
				cantidad++;
			}
		}
		return cantidad;
	}
}
