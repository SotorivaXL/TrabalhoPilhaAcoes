public class PilhaAcoes {
    private final Acao[] elementos;
    private int topo;

    public PilhaAcoes(int capacidade) {
        elementos = new Acao[capacidade];
        topo = -1;
    }

    public boolean inserir(Acao acao) {
        if (estaCheia()) {
            return false;
        }

        topo++;
        elementos[topo] = acao;
        return true;
    }

    public Acao desfazer() {
        if (estaVazia()) {
            return null;
        }

        Acao acaoRemovida = elementos[topo];
        elementos[topo] = null;
        topo--;
        return acaoRemovida;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == elementos.length - 1;
    }

    public int getQuantidade() {
        return topo + 1;
    }

    public int getCapacidade() {
        return elementos.length;
    }

    public String listarAcoesParaDesfazer() {
        if (estaVazia()) {
            return "Nao ha acoes disponiveis para desfazer.";
        }

        StringBuilder resultado = new StringBuilder();
        resultado.append("Acoes disponiveis para desfazer:\n");

        for (int i = topo; i >= 0; i--) {
            resultado.append("- ").append(elementos[i].getDescricao()).append('\n');
        }

        return resultado.toString();
    }
}
