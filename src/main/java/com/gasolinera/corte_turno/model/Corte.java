package com.gasolinera.corte_turno.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cortes")
public class Corte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fecha;
    
    // Nombre del despachador responsable
    private String empleado;

    // --- BOMBA 1 ---
    private Double m1_magna_inicio;
    private Double m1_magna_fin;
    private Double m1_premium_inicio;
    private Double m1_premium_fin;

    // --- BOMBA 2 ---
    private Double m2_magna_inicio;
    private Double m2_magna_fin;
    private Double m2_premium_inicio;
    private Double m2_premium_fin;

    // --- PRECIOS ---
    private Double precio_magna;
    private Double precio_premium;

    // --- DEDUCCIONES (Lo que resta del efectivo) ---
    private Double pagos_tarjeta;
    private Double gastos_dev;
    private Integer folios_mil; 

    // --- TOTALES ---
    private Double subtotal;    // Venta Bruta (Suma de mangueras * precio)
    private Double total_final; // Efectivo neto a entregar

    @PrePersist
    protected void onCreate() {
        this.fecha = LocalDateTime.now();
    }

    public Corte() {}

    // --- GETTERS Y SETTERS ---
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getEmpleado() { return empleado; }
    public void setEmpleado(String empleado) { this.empleado = empleado; }
    
    public Double getM1_magna_inicio() { return m1_magna_inicio; }
    public void setM1_magna_inicio(Double m1_magna_inicio) { this.m1_magna_inicio = m1_magna_inicio; }
    
    public Double getM1_magna_fin() { return m1_magna_fin; }
    public void setM1_magna_fin(Double m1_magna_fin) { this.m1_magna_fin = m1_magna_fin; }
    
    public Double getM1_premium_inicio() { return m1_premium_inicio; }
    public void setM1_premium_inicio(Double m1_premium_inicio) { this.m1_premium_inicio = m1_premium_inicio; }
    
    public Double getM1_premium_fin() { return m1_premium_fin; }
    public void setM1_premium_fin(Double m1_premium_fin) { this.m1_premium_fin = m1_premium_fin; }
    
    public Double getM2_magna_inicio() { return m2_magna_inicio; }
    public void setM2_magna_inicio(Double m2_magna_inicio) { this.m2_magna_inicio = m2_magna_inicio; }
    
    public Double getM2_magna_fin() { return m2_magna_fin; }
    public void setM2_magna_fin(Double m2_magna_fin) { this.m2_magna_fin = m2_magna_fin; }
    
    public Double getM2_premium_inicio() { return m2_premium_inicio; }
    public void setM2_premium_inicio(Double m2_premium_inicio) { this.m2_premium_inicio = m2_premium_inicio; }
    
    public Double getM2_premium_fin() { return m2_premium_fin; }
    public void setM2_premium_fin(Double m2_premium_fin) { this.m2_premium_fin = m2_premium_fin; }
    
    public Double getPrecio_magna() { return precio_magna; }
    public void setPrecio_magna(Double precio_magna) { this.precio_magna = precio_magna; }
    
    public Double getPrecio_premium() { return precio_premium; }
    public void setPrecio_premium(Double precio_premium) { this.precio_premium = precio_premium; }
    
    public Double getPagos_tarjeta() { return pagos_tarjeta; }
    public void setPagos_tarjeta(Double pagos_tarjeta) { this.pagos_tarjeta = pagos_tarjeta; }
    
    public Double getGastos_dev() { return gastos_dev; }
    public void setGastos_dev(Double gastos_dev) { this.gastos_dev = gastos_dev; }
    
    public Integer getFolios_mil() { return folios_mil; }
    public void setFolios_mil(Integer folios_mil) { this.folios_mil = folios_mil; }

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }

    public Double getTotal_final() { return total_final; }
    public void setTotal_final(Double total_final) { this.total_final = total_final; }
}