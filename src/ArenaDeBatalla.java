public class ArenaDeBatalla {
    private Criatura criatura1;
    private Criatura criatura2;
    private RegistroBatalla registro;

    public ArenaDeBatalla(Criatura c1, Criatura c2) {
        this.criatura1 = c1;
        this.criatura2 = c2;
        this.registro = new RegistroBatalla();
    }

    public void iniciarBatalla() {
        System.out.println("\n=== BATALLA INICIADA ===");
        System.out.println(criatura1.getNombre() + " VS " + criatura2.getNombre());
        registro.escribir("=== BATALLA: " + criatura1.getNombre() + " VS " + criatura2.getNombre() + " ===");
        
        int turno = 1;
        while (criatura1.estaVivo() && criatura2.estaVivo()) {
            System.out.println("\n--- Turno " + turno + " ---");
            registro.escribir("Turno " + turno);
            
            criatura1.aplicarEfectosTurno();
            if (criatura1.estaVivo()) {
                criatura1.atacar(criatura2);
                registro.escribir(criatura1.getNombre() + " usa " + criatura1.getEstrategia().getNombre());
            }
            
            if (!criatura2.estaVivo()) break;
            
            criatura2.aplicarEfectosTurno();
            if (criatura2.estaVivo()) {
                criatura2.atacar(criatura1);
                registro.escribir(criatura2.getNombre() + " usa " + criatura2.getEstrategia().getNombre());
            }
            
            turno++;
        }
        
        String ganador = criatura1.estaVivo() ? criatura1.getNombre() : criatura2.getNombre();
        System.out.println("\n=== " + ganador + " GANA LA BATALLA ===");
        registro.escribir("GANADOR: " + ganador);
        registro.cerrar();
    }
}
