package com.example.models;

import java.io.Serializable;
import java.util.Calendar;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import org.eclipse.persistence.nosql.annotations.DataFormatType;
import org.eclipse.persistence.nosql.annotations.NoSql;

@NoSql(dataFormat=DataFormatType.MAPPED)
@Embeddable
@XmlRootElement
public class Producto implements Serializable {

    private String nombre;
    private String marca;

    @Column(name = "fecha_compra")
    @Temporal(TemporalType.DATE)
    private Calendar fechaCompra;

    public Producto() {}

    @PrePersist
    private void creationTimestamp() {
        this.fechaCompra = Calendar.getInstance();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public Calendar getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(Calendar fechaCompra) { this.fechaCompra = fechaCompra; }
}