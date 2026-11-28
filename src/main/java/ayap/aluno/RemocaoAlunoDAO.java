/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayap.aluno;

/**
 *
 * @author ollopo
 */
import java.util.List;

public class RemocaoAlunoDAO implements AlunoDAO {

    @Override
    public List removerAluno(List alunos, Aluno a) {
        if (alunos != null && a != null) {
            alunos.remove(a);
        }
        return alunos;
    }
}