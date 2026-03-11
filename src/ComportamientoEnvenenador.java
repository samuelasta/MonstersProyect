import java.util.Random;

public class ComportamientoEnvenenador implements EstrategiaBatalla {
    private Random random = new Random();

    @Override
    public void ejecutar(Criatura atacante, Criatura defensor) {
        int danoVeneno = 5 + random.nextInt(6);
        defensor.envenenar(3, danoVeneno);
        System.out.println(atacante.getNombre() + " envenena a " + defensor.getNombre() + "! Perderá " + danoVeneno + " de vida por 3 turnos.");
    }

    @Override
    public String getNombre() {
        return "Envenenador";
    }
}
