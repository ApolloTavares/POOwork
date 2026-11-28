/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayap.aluno;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AlunoHibernateDAO {

    // Salva um novo aluno no banco de dados
    public void salvar(Aluno aluno) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(aluno);
            session.flush();
            session.createNativeQuery("CHECKPOINT", Void.class).executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    // Atualiza os dados de um aluno existente no banco (pela matrícula/@Id)
    public void atualizar(Aluno aluno) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(aluno);
            session.flush();
            session.createNativeQuery("CHECKPOINT", Void.class).executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    // Sincroniza o banco exatamente com o conteúdo atual do CSV (apaga antigos e grava os atuais)
    public void sincronizarComCSV(List<Aluno> alunos) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // 1. Apaga os registros antigos da tabela ALUNO
            session.createMutationQuery("delete from Aluno").executeUpdate();

            // 2. Insere todos os alunos lidos do ListagemAlunos.csv
            for (Aluno aluno : alunos) {
                session.persist(aluno);
            }

            // 3. Descarrega imediatamente para o arquivo banco_alunos.script no disco
            session.flush();
            session.createNativeQuery("CHECKPOINT", Void.class).executeUpdate();

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}