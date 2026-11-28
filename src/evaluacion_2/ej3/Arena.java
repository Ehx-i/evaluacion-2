package evaluacion_2.ej3;

import java.util.ArrayList;

public class Arena {

    private String nombreA;
    private String nombreB;
    private ArrayList<Personaje> equipoA;
    private ArrayList<Personaje> equipoB;

    public Arena(String nombreA, String nombreB) {
        this.nombreA = nombreA;
        this.nombreB = nombreB;
        this.equipoA = new ArrayList<>();
        this.equipoB = new ArrayList<>();
    }

    public void agregar(Personaje p, String equipo) {
        if (equipo.equals(nombreA)) {
            equipoA.add(p);
        } else if (equipo.equals(nombreB)) {
            equipoB.add(p);
        }
    }

    public void mostrarEquipos() {
        mostrarEquipo(nombreA, equipoA);
        mostrarEquipo(nombreB, equipoB);
    }

    public String combatir(int maxRondas) {
        for (int ronda = 1; ronda <= maxRondas; ronda++) {
            System.out.println("--- Ronda " + ronda + " ---");
            if (turno(equipoA, equipoB)) {
                return nombreA;
            }
            if (turno(equipoB, equipoA)) {
                return nombreB;
            }
        }
        return "EMPATE";
    }

    // Ataca cada integrante vivo de "atacantes". Devuelve true si "defensores" se quedo sin vivos.
    private boolean turno(ArrayList<Personaje> atacantes, ArrayList<Personaje> defensores) {
        for (Personaje atacante : atacantes) {
            if (!atacante.estaVivo()) {
                continue;
            }
            Personaje objetivo = buscarPrimerVivo(defensores);
            if (objetivo == null) {
                break;
            }
            int danio = atacante.atacar(objetivo);
            System.out.printf("%s (%s) -> %s: %d de danio [%d/%d]%n",
                    atacante.getNombre(), atacante.getTipo(), objetivo.getNombre(),
                    danio, objetivo.getVida(), objetivo.getVidaMaxima());
            if (!objetivo.estaVivo()) {
                System.out.println("   " + objetivo.getNombre() + " ha caido");
            }
        }
        return buscarPrimerVivo(defensores) == null;
    }

    private Personaje buscarPrimerVivo(ArrayList<Personaje> equipo) {
        for (Personaje p : equipo) {
            if (p.estaVivo()) {
                return p;
            }
        }
        return null;
    }

    private void mostrarEquipo(String nombre, ArrayList<Personaje> equipo) {
        System.out.println(nombre + ":");
        for (Personaje p : equipo) {
            System.out.println("  " + p);
        }
    }
}
