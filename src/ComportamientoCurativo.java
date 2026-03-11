import java.util.Random;

public class ComportamientoCurativo implements EstrategiaBatalla {
    private Random random = new Random();

    @Override
    public void ejecutar(Criatura atacante, Criatura defensor) {
        int curacion = 10 + random.nextInt(11);
        atacante.setVida(atacante.getVida() + curacion);
        System.out.println(atacante.getNombre() + " se cura " + curacion + " puntos de vida. Vida: " + atacante.getVida());
    }

    @Override
    public String getNombre() {
        return "Curativo";
    }
}
