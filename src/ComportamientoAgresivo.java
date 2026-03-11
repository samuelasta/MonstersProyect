public class ComportamientoAgresivo implements EstrategiaBatalla {

    @Override
    public void ejecutar(Criatura atacante, Criatura defensor) {
        int dano = atacante.getAtaque() + 10;
        System.out.println(atacante.getNombre() + " ataca agresivamente!");
        defensor.recibirDano(dano);
    }

    @Override
    public String getNombre() {
        return "Agresivo";
    }
}
