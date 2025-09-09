/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

/**
 *
 * @author afker
 */
public class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private String accountType;
    private String username;
    private String password;


    
    public Employee(int id, String firstName, String lastName, String accountType, String username, String password){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountType = accountType;
        this.username = username;
        this.password = password;
    }
    
    public Employee (Employee employee){
        this.id = employee.id;
        this.firstName = employee.firstName;
        this.lastName = employee.lastName;
        this.accountType = employee.accountType;
        this.username = employee.username;
        this.password = employee.password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public static Employee currentEmployee;
}
