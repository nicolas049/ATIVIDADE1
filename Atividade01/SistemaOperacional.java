public class SistemaOperacional {
    private Computador computador;

    public SistemaOperacional(Computador computador) {
        this.computador = computador;
    }

    public boolean executarPrograma(Programa p) {
        // Verificar SSD suficiente
        if (p.getSSDOcupado() > computador.getSSD()) {
            System.out.println("Erro na instalação: espaço em SSD insuficiente.");
            return false;
        }

        // Verificar memória RAM suficiente
        if (p.getMemoriaRAMAlocada() > computador.getMemoriaRAM()) {
            System.out.println("Erro na execução: memória RAM insuficiente.");
            return false;
        }

        // Execução bem-sucedida
        float tempoExecucao = p.getQuantidadeOperacoes() /
                (computador.getOperacoesPorSegundo() * computador.getNucleos());

        System.out.println("Programa executado com sucesso!");
        System.out.printf("Tempo estimado de execução: %.2f segundos%n", tempoExecucao);

        return true;
    }

    public Computador getComputador() {
        return computador;
    }

    public void setComputador(Computador computador) {
        this.computador = computador;
    }
}
