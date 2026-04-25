public class ArvoreAVL {
    private NoAVL raiz;

    public NoAVL getRaiz() {
        return raiz;
    }

    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    public boolean buscar(int valor) {
        NoAVL atual = raiz;
        while (atual != null) {
            if (valor < atual.valor) {
                atual = atual.esquerdo;
            } else if (valor > atual.valor) {
                atual = atual.direito;
            } else {
                return true;
            }
        }
        return false;
    }

    private NoAVL inserir(NoAVL no, int valor) {
        if (no == null) {
            return new NoAVL(valor);
        }

        if (valor < no.valor) {
            no.esquerdo = inserir(no.esquerdo, valor);
        } else if (valor > no.valor) {
            no.direito = inserir(no.direito, valor);
        } else {
            return no;
        }

        atualizarAltura(no);
        return balancearNoInsercao(no, valor);
    }

    private NoAVL remover(NoAVL no, int valor) {
        if (no == null) {
            return null;
        }

        if (valor < no.valor) {
            no.esquerdo = remover(no.esquerdo, valor);
        } else if (valor > no.valor) {
            no.direito = remover(no.direito, valor);
        } else {
            if (no.esquerdo == null && no.direito == null) {
                return null;
            }
            if (no.esquerdo == null) {
                return no.direito;
            }
            if (no.direito == null) {
                return no.esquerdo;
            }

            NoAVL sucessor = menorNo(no.direito);
            no.valor = sucessor.valor;
            no.direito = remover(no.direito, sucessor.valor);
        }

        atualizarAltura(no);
        return balancearNoRemocao(no);
    }

    private NoAVL menorNo(NoAVL no) {
        NoAVL atual = no;
        while (atual.esquerdo != null) {
            atual = atual.esquerdo;
        }
        return atual;
    }

    private int altura(NoAVL no) {
        return no == null ? 0 : no.altura;
    }

    private void atualizarAltura(NoAVL no) {
        no.altura = 1 + Math.max(altura(no.esquerdo), altura(no.direito));
    }

    private int fatorBalanceamento(NoAVL no) {
        return no == null ? 0 : altura(no.esquerdo) - altura(no.direito);
    }

    private NoAVL rotacaoDireita(NoAVL y) {
        NoAVL x = y.esquerdo;
        NoAVL t2 = x.direito;

        x.direito = y;
        y.esquerdo = t2;

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    private NoAVL rotacaoEsquerda(NoAVL x) {
        NoAVL y = x.direito;
        NoAVL t2 = y.esquerdo;

        y.esquerdo = x;
        x.direito = t2;

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }

    private NoAVL balancearNoInsercao(NoAVL no, int valorInserido) {
        int fb = fatorBalanceamento(no);

        if (fb > 1 && valorInserido < no.esquerdo.valor) {
            return rotacaoDireita(no);
        }

        if (fb < -1 && valorInserido > no.direito.valor) {
            return rotacaoEsquerda(no);
        }

        if (fb > 1 && valorInserido > no.esquerdo.valor) {
            no.esquerdo = rotacaoEsquerda(no.esquerdo);
            return rotacaoDireita(no);
        }

        if (fb < -1 && valorInserido < no.direito.valor) {
            no.direito = rotacaoDireita(no.direito);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    private NoAVL balancearNoRemocao(NoAVL no) {
        int fb = fatorBalanceamento(no);

        if (fb > 1) {
            if (fatorBalanceamento(no.esquerdo) >= 0) {
                return rotacaoDireita(no);
            }
            no.esquerdo = rotacaoEsquerda(no.esquerdo);
            return rotacaoDireita(no);
        }

        if (fb < -1) {
            if (fatorBalanceamento(no.direito) <= 0) {
                return rotacaoEsquerda(no);
            }
            no.direito = rotacaoDireita(no.direito);
            return rotacaoEsquerda(no);
        }

        return no;
    }
}
