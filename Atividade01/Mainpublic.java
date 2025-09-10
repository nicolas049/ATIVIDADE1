public class Mainpublic  {
    public static void main(String[] args) {
        // Criando um computador
        Computador pc = new Computador(16, 500, 2.5f, 4);
        SistemaOperacional so = new SistemaOperacional(pc);

        // Criando programas
        Programa p1 = new Programa(8, 100, 10000);   // Deve executar com sucesso
        Programa p2 = new Programa(4, 600, 5000);    // SSD insuficiente
        Programa p3 = new Programa(32, 100, 20000);  // RAM insuficiente

        System.out.println("=== Tentando executar Programa 1 ===");
        so.executarPrograma(p1);

        System.out.println("\n=== Tentando executar Programa 2 ===");
        so.executarPrograma(p2);

        System.out.println("\n=== Tentando executar Programa 3 ===");
        so.executarPrograma(p3);
    }
}
