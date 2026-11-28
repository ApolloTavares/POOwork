/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayap.aluno;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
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
@Entity
@Table(name = "ALUNO")
public class Aluno {
    @Temporal(TemporalType.DATE)
    @Column(name = "DATA_NASCIMENTO")
    private Date dataNascimento;
    
    @Id
    @Column(name = "MATRICULA")
    private int matricula;
    
    @Column(name = "NOME", nullable = false, length = 100)
    private String nome;
    
    @Column(name = "IDADE")
    private int idade;
    
    @Column(name = "TELEFONE", length = 20)
    private String telefone;
    
    @Column(name = "CPF", length = 14)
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
