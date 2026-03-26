package Principal;

import Dominio.Dados;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Main {

    static ArrayList<Dados> listaPessoa = new ArrayList<>();

    public static void main(String[] args) {

        String[] opcoes = {"Inserir", "Mostrar", "Sair"};

        while (true) {
            int lido = JOptionPane.showOptionDialog(
                    null,
                    "Escolha uma opção",
                    "Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (lido == 0) {
                inserir();
            } else if (lido == 1) {
                mostrar();
            } else if (lido == 2 || lido == -1) {
                System.exit(0);
            } else {
                JOptionPane.showMessageDialog(null, "Opção inválida");
            }
        }
    }

    public static void inserir() {

        Dados pessoa = new Dados();

        pessoa.setNome(JOptionPane.showInputDialog("Nome:"));
        pessoa.setCPF(JOptionPane.showInputDialog("CPF:"));

        try {
            pessoa.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Peso:")));
            pessoa.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Altura:")));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: digite números válidos");
            return;
        }

        listaPessoa.add(pessoa);
    }

    public static void mostrar() {

        if (listaPessoa.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum dado cadastrado.");
            return;
        }

        int abaixo = 0;
        int saudavel = 0;
        int sobrepeso = 0;
        int obesidade = 0;
        int obesidade2 = 0;

        String resultado = "";

        for (Dados pessoa : listaPessoa) {
            resultado += pessoa.toString() + "\n";
            String status = pessoa.status();

            if (status.equals("Abaixo do peso")) {
                abaixo++;
            } else if (status.equals("Saudável")) {
                saudavel++;
            } else if (status.equals("Sobrepeso")) {
                sobrepeso++;
            } else if (status.equals("Obesidade")) {
                obesidade++;
            } else {
                obesidade2++;
            }
        }

        int total = listaPessoa.size();

        resultado += "\nTotal: " + total + "\n";
        resultado += "Abaixo do peso: " + (abaixo * 100 / total) + "%\n";
        resultado += "Saudáveis: " + (saudavel * 100 / total) + "%\n";
        resultado += "Sobrepeso: " + (sobrepeso * 100 / total) + "%\n";
        resultado += "Obesidade: " + (obesidade * 100 / total) + "%\n";
        resultado += "Obesidade II: " + (obesidade2 * 100 / total) + "%\n";

        JOptionPane.showMessageDialog(null, resultado);
    }
}
