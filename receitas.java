import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class receitas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<String> ingredientes = new ArrayList<>();
        ArrayList<String> passos = new ArrayList<>();

        System.out.println("=== LIVRO DE RECEITAS ===");

        // Nome da receita
        System.out.print("Nome da receita: ");
        String nomeReceita = entrada.nextLine();

        // Ingredientes
        System.out.println("\n--- INGREDIENTES ---");

        while (true) {

            System.out.print("Descrição do ingrediente (ou 'fim'): ");
            String descricao = entrada.nextLine();

            if (descricao.equalsIgnoreCase("fim")) {
                break;
            }

            System.out.print("Quantidade: ");
            String quantidade = entrada.nextLine();

            ingredientes.add(descricao + " - " + quantidade);
        }

        // Passos
        System.out.println("\n--- MODO DE PREPARO ---");

        int passo = 1;

        while (true) {

            System.out.print("Passo " + passo + " (ou 'fim'): ");
            String instrucao = entrada.nextLine();

            if (instrucao.equalsIgnoreCase("fim")) {
                break;
            }

            passos.add(instrucao);
            passo++;
        }

        // Nome do arquivo
        String nomeArquivo = nomeReceita.replace(" ", "_") + ".txt";

        // Criar arquivo
        try {

            FileWriter writer = new FileWriter(nomeArquivo);

            writer.write(nomeReceita + "\n\n");

            writer.write("INGREDIENTES:\n");

            for (int i = 0; i < ingredientes.size(); i++) {
                writer.write((i + 1) + ". " + ingredientes.get(i) + "\n");
            }

            writer.write("\nMODO DE PREPARO:\n");

            for (int i = 0; i < passos.size(); i++) {
                writer.write((i + 1) + ". " + passos.get(i) + "\n");
            }

            writer.close();

            System.out.println("\nArquivo criado com sucesso!");
            System.out.println("Arquivo: " + nomeArquivo);

        } catch (IOException e) {

            System.out.println("Erro ao criar arquivo.");
        }

        entrada.close();
    }
}