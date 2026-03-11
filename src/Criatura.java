public class Criatura {
    private String nombre;
    private int vida;
    private int ataque;
    private int defensa;
    private EstrategiaBatalla estrategia;
    private boolean evasionActiva = false;
    private int turnosEnvenenado = 0;
    private int danoVeneno = 0;
    private int turnosAletargado = 0;
    private int reduccionAtaque = 0;

    public Criatura(String nombre, int vida, int ataque, int defensa, EstrategiaBatalla estrategia) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.estrategia = estrategia;
    }

    public void atacar(Criatura enemigo) {
        estrategia.ejecutar(this, enemigo);
    }

    public void recibirDano(int dano) {
        if (evasionActiva) {
            System.out.println(nombre + " evade el ataque!");
            evasionActiva = false;
            return;
        }
        int danoReal = Math.max(0, dano - defensa);
        vida -= danoReal;
        System.out.println(nombre + " recibe " + danoReal + " de daño. Vida restante: " + vida);
    }

    public void aplicarEfectosTurno() {
        if (turnosEnvenenado > 0) {
            vida -= danoVeneno;
            System.out.println(nombre + " pierde " + danoVeneno + " de vida por veneno. Vida: " + vida);
            turnosEnvenenado--;
        }
        if (turnosAletargado > 0) {
            turnosAletargado--;
            if (turnosAletargado == 0) {
                System.out.println(nombre + " recupera su fuerza de ataque.");
            }
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void setEstrategia(EstrategiaBatalla estrategia) {
        this.estrategia = estrategia;
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = vida; }
    public int getAtaque() { return turnosAletargado > 0 ? Math.max(0, ataque - reduccionAtaque) : ataque; }
    public int getDefensa() { return defensa; }
    public EstrategiaBatalla getEstrategia() { return estrategia; }
    public void setEvasionActiva(boolean activa) { this.evasionActiva = activa; }
    public void envenenar(int turnos, int dano) { 
        this.turnosEnvenenado = turnos; 
        this.danoVeneno = dano;
    }
    public void aletargar(int turnos, int reduccion) {
        this.turnosAletargado = turnos;
        this.reduccionAtaque = reduccion;
    }
}
