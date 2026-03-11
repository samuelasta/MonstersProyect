public class ComportamientoDefensivo implements EstrategiaBatalla {
    @Override
    public void ejecutar(Criatura atacante, Criatura defensor) {
        int dano = atacante.getAtaque() - 5;
        System.out.println(atacante.getNombre() + " ataca defensivamente.");
        defensor.recibirDano(Math.max(0, dano));
    }

    @Override
    public String getNombre() {
        return "Defensivo";
    }
}
