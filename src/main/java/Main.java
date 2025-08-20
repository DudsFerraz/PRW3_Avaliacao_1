import DAO.StudentDAO;
import Model.Student;
import Util.InputUtil;
import Util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        StudentDAO studentDAO = new StudentDAO(em);


        Scanner sc = new Scanner(System.in);
        Integer n = 0;
        while(n!=6){

            System.out.println("""
               
                ** CADASTRO DE ALUNOS **
                
                1 - Cadastrar aluno
                2 - Excluir aluno
                3 - Alterar aluno
                4 - Buscar aluno pelo nome
                5 - Listar alunos (com status aprovação)
                6 - FIM
                """);
            n = InputUtil.readInt(sc,"Escolha uma opcao:");
            assert n != null;

            if(n.equals(1)){
                System.out.println("CADASTRO DE ALUNO:\n");

                System.out.println("Digite o nome:");
                String name = sc.nextLine();
                System.out.println("Digite o RA:");
                String ra = sc.nextLine();
                System.out.println("Digite o email:");
                String email = sc.nextLine();
                Double grade1 = InputUtil.readDouble(sc,"Digite a nota 1:");
                Double grade2 = InputUtil.readDouble(sc,"Digite a nota 2:");
                Double grade3 = InputUtil.readDouble(sc,"Digite a nota 3:");

                Student newStudent = new Student(name,ra,email,grade1,grade2,grade3);

                em.getTransaction().begin();
                studentDAO.save(newStudent);
                em.getTransaction().commit();

            }

            if(n.equals(2)){
                System.out.println("EXCLUIR ALUNO:\n");

                System.out.println("Digite o nome:");
                String name = sc.nextLine();

                Student student = studentDAO.findByName(name);
                if(student!=null){
                    em.getTransaction().begin();
                    studentDAO.delete(student);
                    em.getTransaction().commit();
                    System.out.println("Aluno removido com sucesso!");
                }else{
                    System.out.println("Aluno não encontrado!");
                }

            }

            if(n.equals(3)){
                System.out.println("ALTERAR ALUNO:\n");
                System.out.println("Digite o nome:");
                String name = sc.nextLine();
                Student student = studentDAO.findByName(name);
                if(student!=null){
                    System.out.println(student);

                    em.getTransaction().begin();
                    studentDAO.save(student);
                    System.out.println("\n NOVOS DADOS:\n");
                    System.out.println("Digite o nome:");
                    student.setName(sc.nextLine());
                    System.out.println("Digite o RA:");
                    student.setRa(sc.nextLine());
                    System.out.println("Digite o email:");
                    student.setEmail(sc.nextLine());
                    student.setGrade1(InputUtil.readDouble(sc,"Digite a nota 1:"));
                    student.setGrade2(InputUtil.readDouble(sc,"Digite a nota 2:"));
                    student.setGrade3(InputUtil.readDouble(sc,"Digite a nota 3:"));
                    em.getTransaction().commit();

                }else{
                    System.out.println("Aluno não encontrado!");
                }
            }

            if(n.equals(4)){
                System.out.println("CONSULTAR ALUNO:\n");
                System.out.println("Digite o nome:");
                String name = sc.nextLine();

                Student student = studentDAO.findByName(name);
                if(student!=null){
                    System.out.println("DADOS DO ALUNO:");
                    System.out.println(student);
                }else{
                    System.out.println("Aluno não encontrado!");
                }

            }

            if(n.equals(5)){
                System.out.println("EXIBINDO TODOS OS ALUNOS:\n");

                List<Student> students = studentDAO.findAll();
                for(Student student : students){
                    System.out.println(student);
                    System.out.println("Status: "+student.getStatus()+"\n");
                }
            }

        }

        em.close();
    }
}
