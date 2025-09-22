
 public class PilhaInversao {

    static class Pilha {
        private char[] elementos;
        private int topo;

        public Pilha(int capacidade) {
            elementos = new char[capacidade];
            topo = -1;
        }

        public void push(char c) {
            elementos[++topo] = c;
        }

        public char pop() {
            return elementos[topo--];
        }

        public boolean isEmpty() {
            return topo == -1;
        }
    }

    public static String inverterPalavras(String frase) {
        StringBuilder resultado = new StringBuilder();
        Pilha pilha = new Pilha(frase.length());

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            if (c != ' ') {
                pilha.push(c);
            } else {
                while (!pilha.isEmpty()) {
                    resultado.append(pilha.pop());
                }
                resultado.append(' ');
            }
        }

        while (!pilha.isEmpty()) {
            resultado.append(pilha.pop());
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        String exemplo1 = "UM CIENTISTA DA COMPUTACAO E UM TECNOLOGO EM SISTEMAS PARA INTERNET DEVEM RESOLVER OS PROBLEMAS LOGICAMENTE";
        String exemplo2 = "ESARF :ATERCES ODALERAHCAB ME AICNEIC AD OACATUPMOC E O OGOLONCET ME SAMETSIS ARAP TENRETNI OD FI ONAIOG SUPMAC SOHNIRROM OAS SO SEROHLEM SOSRUC ED OACATUPMOC OD ODATSE ED .SAIOG";

        System.out.println(inverterPalavras(exemplo1));
        System.out.println(inverterPalavras(exemplo2));
    }
}


