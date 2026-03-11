import java.util.*;

public class MenuConsola {

    private Scanner scanner;
    private List<Criatura> criaturas;
    private Map<Integer, EstrategiaBatalla> estrategias;

    public MenuConsola() {
        scanner = new Scanner(System.in);
        criaturas = new ArrayList<>();
        estrategias = new HashMap<>();
        cargarEstrategias();
    }

    private void cargarEstrategias() {
        estrategias.put(1, new ComportamientoAgresivo());
        estrategias.put(2, new ComportamientoDefensivo());
        estrategias.put(3, new ComportamientoCurativo());
        estrategias.put(4, new ComportamientoEvasivo());
        estrategias.put(5, new ComportamientoEnvenenador());
        estrategias.put(6, new ComportamientoAletargador());
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Crear criatura");
            System.out.println("2. Listar criaturas");
            System.out.println("3. Iniciar batalla");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1: crearCriatura(); break;
                case 2: listarCriaturas(); break;
                case 3: iniciarBatalla(); break;
                case 4: System.out.println("Saliendo..."); return;
                default: System.out.println("Opción inválida");
            }
        }
    }

    private void crearCriatura() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Vida: ");
        int vida = scanner.nextInt();
        System.out.print("Ataque: ");
        int ataque = scanner.nextInt();
        System.out.print("Defensa: ");
        int defensa = scanner.nextInt();
        
        mostrarEstrategias();
        System.out.print("Estrategia: ");
        int estrategiaId = scanner.nextInt();
        scanner.nextLine();
        
        EstrategiaBatalla estrategia = estrategias.getOrDefault(estrategiaId, new ComportamientoAgresivo());
        criaturas.add(new Criatura(nombre, vida, ataque, defensa, estrategia));
        System.out.println("Criatura creada!");
    }

    private void listarCriaturas() {
        if (criaturas.isEmpty()) {
            System.out.println("No hay criaturas.");
            return;
        }
        for (int i = 0; i < criaturas.size(); i++) {
            Criatura c = criaturas.get(i);
            System.out.println((i + 1) + ". " + c.getNombre() + " - Vida: " + c.getVida() + 
                             " - Ataque: " + c.getAtaque() + " - Estrategia: " + c.getEstrategia().getNombre());
        }
    }

    private void mostrarEstrategias() {
        System.out.println("\nEstrategias disponibles:");
        for (Map.Entry<Integer, EstrategiaBatalla> entry : estrategias.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue().getNombre());
        }
    }

    private void iniciarBatalla() {
        if (criaturas.size() < 2) {
            System.out.println("Necesitas al menos 2 criaturas.");
            return;
        }
        
        listarCriaturas();
        System.out.print("Selecciona criatura 1: ");
        int idx1 = scanner.nextInt() - 1;
        System.out.print("Selecciona criatura 2: ");
        int idx2 = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (idx1 >= 0 && idx1 < criaturas.size() && idx2 >= 0 && idx2 < criaturas.size() && idx1 != idx2) {
            ArenaDeBatalla arena = new ArenaDeBatalla(criaturas.get(idx1), criaturas.get(idx2));
            arena.iniciarBatalla();
        } else {
            System.out.println("Selección inválida.");
        }
    }
}
