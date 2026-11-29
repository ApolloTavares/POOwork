/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

    // 'throws ParseException' para converter a String da data para Date
    public static Aluno criarAluno(int matricula, String nome, int idade, String dataNascimento, String telefone, String CPF) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dataConvertida = sdf.parse(dataNascimento);
        
        Aluno aluno = new Aluno(matricula, nome, idade, dataConvertida, telefone, CPF);
        return aluno;
    }
    // 'throws IOException' caso ocorra falha de escrita no disco.
    public static void salvarAlunosEmCSV(List<Aluno> listaAlunos) throws IOException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        
        try (FileWriter fw = new FileWriter("ListagemAlunos.csv", false);
             PrintWriter pw = new PrintWriter(fw)) {

            for (Aluno aluno : listaAlunos) {
                String dataFormatada = "";
                if (aluno.getData() != null) { //Verifica se a data não é nula antes de converte-la para String, evitando o erro NullPointerException
                    dataFormatada = sdf.format(aluno.getData());
                }
                
                String linha = aluno.getMatricula() + ";" +
                               aluno.getNome() + ";" +
                               aluno.getIdade() + ";" +
                               dataFormatada + ";" +
                               aluno.getTelefone() + ";" +
                               aluno.getCPF();

                pw.println(linha); //Escreve o conteúdo de 'linha' em cada linha do arquivo de texto(.cvs)
            }
        }
    }

    public static List<Aluno> carregarAlunosDoCSV() {
        List<Aluno> listaCarregada = new ArrayList<>();
        File arquivo = new File("ListagemAlunos.csv");
        
        //Verifica se o arquivo está vazio, se sim, returna a lista vazia
        if (!arquivo.exists()) {
            return listaCarregada;
        }
        //Define o formato de data usado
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
                    
                    // Converte String para int
                    aluno.setMatricula(Integer.parseInt(dados[0].trim())); 
                    aluno.setNome(dados[1].trim());
                    aluno.setIdade(Integer.parseInt(dados[2].trim()));
                    
                    if (!dados[3].trim().isEmpty()) {
                        aluno.setData(sdf.parse(dados[3].trim()));
                    }
                    
                    aluno.setTelefone(dados[4].trim());
                    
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
    
    public static void validarMatriculaDuplicada(List<Aluno> listaAlunos, int matricula) throws verificarAlunoDuplicado {
        for (Aluno a : listaAlunos) {
            if (a.getMatricula() == matricula) {
                throw new verificarAlunoDuplicado("Já existe um aluno cadastrado com a matrícula " + matricula + "!");
            }
        }
    }
    public static Aluno buscarAlunoPorMatricula(List<Aluno> listaAlunos, int matricula) {
        for (Aluno a : listaAlunos) {
            if (a.getMatricula() == matricula) {
                return a; // Retorna o objeto Aluno encontrado
            }
        }
        return null; // Retorna null se não encontrar ninguém
    }
    public static String encontrarMaisNovoEMaisVelho(List<Aluno> listaAlunos) {
        if (listaAlunos == null || listaAlunos.isEmpty()) {
            return "A lista de alunos está vazia!";
        }

        // Inicializa ambos assumindo que o primeiro aluno é o mais novo e o mais velho
        Aluno maisNovo = listaAlunos.get(0);
        Aluno maisVelho = listaAlunos.get(0);

        // Percorre toda a lista comparando as idades
        for (Aluno a : listaAlunos) {
            if (a.getIdade() < maisNovo.getIdade()) {
                maisNovo = a;
            }
            if (a.getIdade() > maisVelho.getIdade()) {
                maisVelho = a;
            }
        }

        return "Aluno Mais Novo:\n"
             + "Nome: " + maisNovo.getNome() + " | Matrícula: " + maisNovo.getMatricula() + " | Idade: " + maisNovo.getIdade() + " anos\n\n"
             + "Aluno Mais Velho:\n"
             + "Nome: " + maisVelho.getNome() + " | Matrícula: " + maisVelho.getMatricula() + " | Idade: " + maisVelho.getIdade() + " anos";
    }
    public static void inserirAlunoNaPosicao(List<Aluno> listaAlunos, Aluno novoAluno, int posicao) throws IndexOutOfBoundsException {
        int indice = posicao - 1; // Converte posição humana (1, 2, 3...) para índice Java (0, 1, 2...)

        // Valida se a posição informada é válida (entre 1 e tamanho + 1)
        if (indice < 0 || indice > listaAlunos.size()) {
            throw new IndexOutOfBoundsException(
                "Posição inválida! Informe um número entre 1 e " + (listaAlunos.size() + 1) + "."
            );
        }

        listaAlunos.add(indice, novoAluno);
    }
}