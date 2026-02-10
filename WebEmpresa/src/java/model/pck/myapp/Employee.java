
package model.pck.myapp;

public class Employee {
    
    private int id;
    private String nombre;
    private String departamento;

    public Employee(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }
}
