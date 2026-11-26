/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayap.aluno;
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
    private Calendar dataNascimento;
    private int matricula;
    private String nome;
    private int idade;
    private String telefone;
    private String CPF;
    
    public static void main(String args[]){
        Calendar dataNascimento = Calendar.getInstance();
        dataNascimento.set(2006, 01, 04);
        System.out.println("Data Agora: "+dataNascimento.get(Calendar.YEAR));
        System.out.println("Ola mundo");
    }
    public void setMatricula(int valor){
        matricula = valor;
    }
    public void setNome(String valor){
        nome = valor;
    }
    public void setIdade(int valor){
        idade = valor;
    }
    public void setTelefone(String valor){
        telefone = valor;
    }
    public void setCPF(int valor){
        matricula = valor;
    }
    public int getMatricula(){
        return matricula;
    }
    public String getNome(){
        return nome;
    }
    public int getIdade(){
        return idade;
    }
    public String getTelefone(){
        return telefone;
    }
    public int getCPF(){
        return matricula;
    }
}
