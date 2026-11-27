/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayap.aluno;
import java.util.Date;
//import java.util.Calendar;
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
    private Date dataNascimento;
    private int matricula;
    private String nome;
    private int idade;
    private String telefone;
    private String CPF;
    
    public Aluno(){
        
    }
    public Aluno(int matricula, String nome, int idade, Date dataNascimento, String telefone, String CPF){
        this.matricula = matricula;
        this.nome = nome;
        this.idade = idade;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.CPF = CPF;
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
    public void setCPF(String valor){
        CPF = valor;
    }
    public void setData(Date valor){
        dataNascimento = valor;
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
    public String getCPF(){
        return CPF;
    }
    public Date getData(){
        return dataNascimento;
    }
}
