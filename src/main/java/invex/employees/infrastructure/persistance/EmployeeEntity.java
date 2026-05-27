package invex.employees.infrastructure.persistance;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
public  class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String firstName;
    private  String middleName;
    private  String mothersLastName;
    private  String fathersLastName;
    private  int age;
    private  char sex;
    private  LocalDate dateOfBirth;
    private  int positionId;
    private  boolean status;

    public EmployeeEntity() {
        super();
    }

    public EmployeeEntity(Long id, String firstName, String middleName, String mothersLastName, String fathersLastName, int age, char sex, LocalDate dateOfBirth, int positionId, boolean status) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.mothersLastName = mothersLastName;
        this.fathersLastName = fathersLastName;
        this.age = age;
        this.sex = sex;
        this.dateOfBirth = dateOfBirth;
        this.positionId = positionId;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getMothersLastName() {
        return mothersLastName;
    }

    public String getFathersLastName() {
        return fathersLastName;
    }

    public int getAge() {
        return age;
    }

    public char getSex() {
        return sex;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public int getPositionId() {
        return positionId;
    }

    public boolean isStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setMothersLastName(String mothersLastName) {
        this.mothersLastName = mothersLastName;
    }

    public void setFathersLastName(String fathersLastName) {
        this.fathersLastName = fathersLastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
