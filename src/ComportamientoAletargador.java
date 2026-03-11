public class ComportamientoAletargador implements EstrategiaBatalla {
    @Override
    public void ejecutar(Criatura atacante, Criatura defensor) {
        int reduccion = 15;
        defensor.aletargar(2, reduccion);
        System.out.println(atacante.getNombre() + " aletarga a " + defensor.getNombre() + "! Su ataque se reduce en " + reduccion + " por 2 turnos.");
    }

    @Override
    public String getNombre() {
        return "Aletargador";
    }
}
