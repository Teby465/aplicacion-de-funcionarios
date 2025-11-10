package model;

public class Funcionario {
    private int id;
    private String nombre;
    private String cargo;
    private double salario;

    public Funcionario() {}

    public Funcionario(int id, String nombre, String cargo, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    @Override
    public String toString() {
        return "Funcionario [id=" + id + ", nombre=" + nombre + ", cargo=" + cargo + ", salario=" + salario + "]";
    }
}