/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package ayap.aluno;
//
//import java.io.FileWriter;
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.io.BufferedReader;
//import java.io.File;
//import java.io.FileReader;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.List;
//
///**
// *
// * @author ollopo
// */
//public class operacoes {
//    public static Aluno criarAluno(int matricula, String nome, int idade, String dataNascimento, String telefone, String CPF){
//        Aluno aluno = new Aluno(matricula, nome, idade, dataNascimento, telefone, CPF);
//        return aluno;
//    }
//    public static void salvarAlunosEmCSV(List<Aluno> listaAlunos) throws IOException {
//        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//        // O bloco try-with-resources fecha o arquivo automaticamente após gravar,
//        // evitando que o arquivo fique travado ou corrompido.
//        // O parâmetro 'false' no FileWriter indica que o arquivo será sobrescrito com a lista atualizada.
//        try (FileWriter fw = new FileWriter("ListagemAlunos.txt", false);
//            PrintWriter pw = new PrintWriter(fw)) {
//
//            for (Aluno aluno : listaAlunos) {
//                // Converte o objeto Date para String formatada
//                String dataFormatada = "";
//                if (aluno.getData() != null) {
//                    dataFormatada = sdf.format(aluno.getData());
//                }
//                // Monta a linha separada por ponto e vírgula
//                String linha = aluno.getMatricula() + ";" +
//                               aluno.getNome() + ";" +
//                               aluno.getIdade() + ";" +
//                               dataFormatada + ";" +
//                               aluno.getTelefone() + ";" +
//                               aluno.getCPF();
//
//                // Escreve a linha no arquivo e pula para a próxima
//                pw.println(linha);
//            }
//        }
//    }
//    // Adicione este método dentro da sua classe operacoes:
//public static List<Aluno> carregarAlunosDoCSV() {
//    List<Aluno> listaCarregada = new ArrayList<>();
//    File arquivo = new File("ListagemAlunos.txt");
//
//    // Se o arquivo ainda não existir, apenas retorna a lista vazia sem dar erro
//    if (!arquivo.exists()) {
//        return listaCarregada;
//    }
//
//    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//
//    try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
//        String linha;
//
//        while ((linha = br.readLine()) != null) {
//            // Ignora linhas em branco caso existam no final do arquivo
//            if (linha.trim().isEmpty()) {
//                continue;
//            }
//
//            // Quebra a linha nos pontos e vírgulas
//            String[] dados = linha.split(";");
//
//            // Garante que a linha possui os 6 campos esperados
//            if (dados.length == 6) {
//                Aluno aluno = new Aluno();
//                
//                // Ajuste o tipo da matrícula conforme você criou na classe Aluno (String ou int)
//                aluno.setMatricula(dados[0].trim()); 
//                // Se matrícula for int na sua classe Aluno, use: Integer.parseInt(dados[0].trim())
//                
//                aluno.setNome(dados[1].trim());
//                aluno.setIdade(Integer.parseInt(dados[2].trim()));
//                
//                // Converte o texto "dd/MM/yyyy" de volta para java.util.Date
//                if (!dados[3].trim().isEmpty()) {
//                    aluno.setData(sdf.parse(dados[3].trim()));
//                }
//                
//                aluno.setTelefone(dados[4].trim());
//                aluno.setCpf(dados[5].trim());
//
//                listaCarregada.add(aluno);
//            }
//        }
//    } catch (Exception ex) {
//        javax.swing.JOptionPane.showMessageDialog(
//            null, 
//            "Erro ao carregar dados anteriores do CSV: " + ex.getMessage(), 
//            "Erro de Leitura", 
//            javax.swing.JOptionPane.ERROR_MESSAGE
//        );
//    }
//
//    return listaCarregada;
//}
//}
//
package ayap.aluno;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author ollopo
 */
public class operacoes {

    // Adicionei 'throws ParseException' para converter a String da data para Date
    public static Aluno criarAluno(int matricula, String nome, int idade, String dataNascimento, String telefone, String CPF) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dataConvertida = sdf.parse(dataNascimento);
        
        Aluno aluno = new Aluno(matricula, nome, idade, dataConvertida, telefone, CPF);
        return aluno;
    }

    public static void salvarAlunosEmCSV(List<Aluno> listaAlunos) throws IOException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        // Corrigido para "ListagemAlunos.txt" conforme exigido na Questão 2
        try (FileWriter fw = new FileWriter("ListagemAlunos.txt", false);
             PrintWriter pw = new PrintWriter(fw)) {

            for (Aluno aluno : listaAlunos) {
                String dataFormatada = "";
                if (aluno.getData() != null) {
                    dataFormatada = sdf.format(aluno.getData());
                }
                
                String linha = aluno.getMatricula() + ";" +
                               aluno.getNome() + ";" +
                               aluno.getIdade() + ";" +
                               dataFormatada + ";" +
                               aluno.getTelefone() + ";" +
                               aluno.getCPF();

                pw.println(linha);
            }
        }
    }

    public static List<Aluno> carregarAlunosDoCSV() {
        List<Aluno> listaCarregada = new ArrayList<>();
        File arquivo = new File("ListagemAlunos.txt");

        if (!arquivo.exists()) {
            return listaCarregada;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");

                if (dados.length == 6) {
                    Aluno aluno = new Aluno();
                    
                    // Corrigido para converter String para int
                    aluno.setMatricula(Integer.parseInt(dados[0].trim())); 
                    aluno.setNome(dados[1].trim());
                    aluno.setIdade(Integer.parseInt(dados[2].trim()));
                    
                    if (!dados[3].trim().isEmpty()) {
                        aluno.setData(sdf.parse(dados[3].trim()));
                    }
                    
                    aluno.setTelefone(dados[4].trim());
                    
                    // Corrigido para setCPF (em maiúsculo)
                    aluno.setCPF(dados[5].trim());

                    listaCarregada.add(aluno);
                }
            }
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(
                null, 
                "Erro ao carregar dados anteriores do CSV: " + ex.getMessage(), 
                "Erro de Leitura", 
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        } 

        return listaCarregada;
    }
}