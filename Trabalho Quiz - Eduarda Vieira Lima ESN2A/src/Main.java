import java.util.ArrayList;
import java.util.List;

/**
 * Quiz de perguntas e respostas (tema: conceitos básicos de Java).
 * Executa no console, apresenta 15 questões e mostra o desempenho final.
 */
public class Main {

    // ===== DADOS DO CABEÇALHO (altere para os seus dados) =====
    private static final String NOME_ALUNO = "Eduarda Vieira Lima";
    private static final String NOME_PROFESSOR = "Brenno Pimenta";
    private static final String NOME_FACULDADE = "Centro Universitário Alfredo Nasser - UNIFAN";

    public static void main(String[] args) {
        exibirCabecalho();

        // Lista (Collection) que armazena as 15 questões
        List<Questao> questoes = criarQuestoes();

        int acertos = 0;

        // Percorre todas as questões, mostrando e corrigindo uma por vez
        for (int i = 0; i < questoes.size(); i++) {
            Questao questao = questoes.get(i);

            System.out.println("---------- Questão " + (i + 1) + " de " + questoes.size() + " ----------");
            questao.escrevaQuestao();

            String resposta = questao.leiaResposta(); // já valida A, B, C, D ou E

            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        exibirResultado(acertos, questoes.size());
    }

    /** Mostra o cabeçalho do sistema. */
    private static void exibirCabecalho() {
        System.out.println("==================================================");
        System.out.println("                 QUIZ DE JAVA");
        System.out.println("==================================================");
        System.out.println("Aluno     : " + NOME_ALUNO);
        System.out.println("Professor : " + NOME_PROFESSOR);
        System.out.println("Faculdade : " + NOME_FACULDADE);
        System.out.println("==================================================");
        System.out.println();
    }

    /** Mostra acertos, porcentagem (2 casas decimais) e mensagem final. */
    private static void exibirResultado(int acertos, int total) {
        double porcentagem = (acertos * 100.0) / total;

        System.out.println("==================================================");
        System.out.println("                 RESULTADO FINAL");
        System.out.println("==================================================");
        System.out.println("Total de questões : " + total);
        System.out.println("Acertos           : " + acertos);
        System.out.println("Erros             : " + (total - acertos));
        System.out.printf("Porcentagem       : %.2f%%%n", porcentagem);
        System.out.println();

        // Mensagem de acordo com o desempenho
        if (porcentagem >= 70) {
            System.out.println("Excelente desempenho!");
        } else if (porcentagem >= 50) {
            System.out.println("Bom desempenho, continue estudando!");
        } else {
            System.out.println("Não desanime, revise o conteúdo e tente novamente!");
        }

        System.out.println();
        System.out.println("Obrigado por participar do Quiz!");
    }

    /** Cria um objeto Questao já preenchido. */
    private static Questao criarQuestao(String pergunta, String a, String b, String c,
                                        String d, String e, String correta) {
        Questao q = new Questao();
        q.setPergunta(pergunta);
        q.setOpcaoA("A) " + a);
        q.setOpcaoB("B) " + b);
        q.setOpcaoC("C) " + c);
        q.setOpcaoD("D) " + d);
        q.setOpcaoE("E) " + e);
        q.setCorreta(correta);
        return q;
    }

    /** Monta a lista com as 15 questões do quiz. */
    private static List<Questao> criarQuestoes() {
        List<Questao> lista = new ArrayList<>();

        lista.add(criarQuestao("1 - Qual palavra-chave é usada para criar um objeto em Java?",
                "new", "create", "object", "make", "alloc", "A"));

        lista.add(criarQuestao("2 - Qual tipo primitivo armazena números inteiros?",
                "String", "double", "boolean", "int", "char", "D"));

        lista.add(criarQuestao("3 - Qual modificador permite acesso a um atributo somente dentro da própria classe?",
                "public", "protected", "private", "static", "final", "C"));

        lista.add(criarQuestao("4 - Qual é o nome do método onde começa a execução de um programa Java?",
                "start()", "main()", "run()", "init()", "execute()", "B"));

        lista.add(criarQuestao("5 - Qual estrutura de repetição é normalmente usada quando se conhece o número de repetições?",
                "if", "switch", "for", "try", "catch", "C"));

        lista.add(criarQuestao("6 - Qual classe do Java Collections implementa uma lista redimensionável?",
                "int[]", "ArrayList", "String", "Scanner", "Math", "B"));

        lista.add(criarQuestao("7 - Qual palavra-chave é usada para indicar herança entre classes?",
                "implements", "inherits", "super", "extends", "import", "D"));

        lista.add(criarQuestao("8 - Qual é o resultado de 10 / 4 quando ambos são do tipo int?",
                "2.5", "3", "2", "2.0", "4", "C"));

        lista.add(criarQuestao("9 - Para que serve a classe Scanner?",
                "Ler dados de entrada", "Desenhar gráficos", "Compilar o código", "Criar threads", "Conectar a banco de dados", "A"));

        lista.add(criarQuestao("10 - Para que serve um método getter?",
                "Alterar o valor de um atributo", "Obter o valor de um atributo", "Destruir um objeto", "Criar herança", "Compilar a classe", "B"));

        lista.add(criarQuestao("11 - Qual tipo armazena apenas os valores true ou false?",
                "int", "char", "String", "float", "boolean", "E"));

        lista.add(criarQuestao("12 - Qual operador compara a igualdade entre dois valores primitivos?",
                "=", "==", ":=", "=>", "!=", "B"));

        lista.add(criarQuestao("13 - Qual é a extensão de um arquivo de código-fonte Java?",
                ".class", ".jar", ".java", ".js", ".exe", "C"));

        lista.add(criarQuestao("14 - Qual palavra-chave indica que um método não retorna valor?",
                "null", "empty", "static", "void", "none", "D"));

        lista.add(criarQuestao("15 - Qual método de String compara textos ignorando maiúsculas e minúsculas?",
                "equalsIgnoreCase()", "equals()", "matches()", "length()", "trim()", "A"));

        return lista;
    }
}