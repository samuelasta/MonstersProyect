public class ComportamientoEvasivo implements EstrategiaBatalla {
    @Override
    public void ejecutar(Criatura atacante, Criatura defensor) {
        atacante.setEvasionActiva(true);
        System.out.println(atacante.getNombre() + " se prepara para evadir el próximo ataque!");
        int dano = atacante.getAtaque() - 8;
        defensor.recibirDano(Math.max(0, dano));
    }

    @Override
    public String getNombre() {
        return "Evasivo";
    }
}
