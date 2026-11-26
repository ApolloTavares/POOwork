/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayap;
import java.util.Calendar;
/**
 *
 * @author ollopo
 */

/*
matrícula, nome, idade, dataNascimento onde
deve ser do tipo date e armazenar no nosso formato dd/mm/yyyy, telefone, CPF.matrícula, nome, idade, dataNascimento onde
deve ser do tipo date e armazenar no nosso formato dd/mm/yyyy, telefone, CPF.
*/
public class Aluno {
    Calendar dataNascimento;
    int matricula;
    String nome;
    int idade;
    int telefone;
    String CPF;
    
    public static void main(String args[]){
        Calendar dataNascimento = Calendar.getInstance();
        dataNascimento.set(2006, 01, 04);
        System.out.println("Data Agora: "+dataNascimento.get(Calendar.YEAR));
        System.out.println("Ola mundo");
    }
    public void SetMatricula(int valor){
        matricula = valor;
    }
    public void SetNome(String valor){
        nome = valor;
    }
    public void SetIdade(int valor){
        idade = valor;
    }
    public void SetTelefone(int valor){
        telefone = valor;
    }
    public void SetCPF(int valor){
        matricula = valor;
    }
}
