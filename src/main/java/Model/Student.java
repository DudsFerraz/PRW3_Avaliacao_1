package Model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String ra;
    private String email;
    private double grade1;
    private double grade2;
    private double grade3;

    public Student() {}

    public Student(String name, String ra, String email, double grade1, double grade2, double grade3) {
        this.name = name;
        this.ra = ra;
        this.email = email;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGrade1() {
        return grade1;
    }

    public void setGrade1(double grade1) {
        this.grade1 = grade1;
    }

    public double getGrade2() {
        return grade2;
    }

    public void setGrade2(double grade2) {
        this.grade2 = grade2;
    }

    public double getGrade3() {
        return grade3;
    }

    public void setGrade3(double grade3) {
        this.grade3 = grade3;
    }

    public double getAverageGrade() {
        return (grade1 + grade2 + grade3) / 3;
    }

    public String getStatus(){
        double averageGrade = getAverageGrade();
        return averageGrade >= 6 ? "Aprovado" : averageGrade >= 4 ? "Recuperacao" : "Reprovado";
    }


    @Override
    public String toString(){
        return String.format("""
               Nome: %s
               Email: %s
               RA: %s
               Notas: %.2f -- %.2f -- %.2f""",
                this.getName(),this.getEmail(),this.getRa(),this.getGrade1(),
                this.getGrade2(),this.getGrade3());
    }

}
