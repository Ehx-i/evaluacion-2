package evaluacion_2.ej3;

public abstract class Personaje {

    private String nombre;
    private int vidaMaxima;
    private int vida;
    private int ataque;
    private int defensa;

    public Personaje(String nombre, int vidaMaxima, int ataque, int defensa) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public abstract String getTipo();

    protected abstract int calcularDanio(Personaje objetivo);

    public int atacar(Personaje objetivo) {
        int danio = calcularDanio(objetivo);
        return objetivo.recibirDanio(danio);
    }

    public int recibirDanio(int danio) {
        if (danio < 0) {
            danio = 0;
        }
        vida = Math.max(0, vida - danio);
        return danio;
    }

    public void curar(int puntos) {
        if (!estaVivo()) {
            return;
        }
        vida = Math.min(vidaMaxima, vida + puntos);
    }

    public void curar() {
        curar(10);
    }

    @Override
    public String toString() {
        return nombre + " [" + getTipo() + "] " + vida + "/" + vidaMaxima;
    }
}
