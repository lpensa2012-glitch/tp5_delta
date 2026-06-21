package unlar.edu.ar.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Producto {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Categoria categoria;
    private AtomicInteger stock;

    public Producto() {
    }

    public Producto(Long id, String nombre, String descripcion,
                    Double precio, Categoria categoria, Integer stockInicial) {

        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = new AtomicInteger(stockInicial);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public AtomicInteger getStock() {
        return stock;
    }

    public void setStock(AtomicInteger stock) {
        this.stock = stock;
    }
}