package com.gasolinera.corte_turno.service;

import com.gasolinera.corte_turno.model.Corte;
import com.gasolinera.corte_turno.repository.CorteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CorteService {

    @Autowired
    private CorteRepository corteRepository;

    public Corte calcularYGuardarCorte(Corte corte) {
        // 1. Calcular litros consumidos por manguera y tipo
        double ltsMagna = (corte.getM1_magna_fin() - corte.getM1_magna_inicio()) 
                        + (corte.getM2_magna_fin() - corte.getM2_magna_inicio());
        
        double ltsPremium = (corte.getM1_premium_fin() - corte.getM1_premium_inicio()) 
                          + (corte.getM2_premium_fin() - corte.getM2_premium_inicio());

        // 2. Calcular Venta Bruta (Lo que marcaron los carretes en $)
        double dineroMagna = ltsMagna * corte.getPrecio_magna();
        double dineroPremium = ltsPremium * corte.getPrecio_premium();
        
        double ventaTotalBruta = dineroMagna + dineroPremium;
        
        // Redondeamos el subtotal a 2 decimales
        ventaTotalBruta = Math.round(ventaTotalBruta * 100.0) / 100.0;
        
        // Guardamos el subtotal en el objeto para mostrarlo en el JSP
        corte.setSubtotal(ventaTotalBruta);

        // 3. Calcular Deducciones (Lo que no es efectivo)
        // Multiplicamos por 1000 porque el formulario pide "Cantidad de folios"
        double dineroFolios = corte.getFolios_mil() * 1000.0;
        double totalDeducciones = corte.getPagos_tarjeta() + corte.getGastos_dev() + dineroFolios;

        // 4. Efectivo Final (Lo que el despachador entrega en mano)
        double totalEfectivo = ventaTotalBruta - totalDeducciones;
        
        // Redondeo final para evitar formatos científicos (E7)
        totalEfectivo = Math.round(totalEfectivo * 100.0) / 100.0;
        
        corte.setTotal_final(totalEfectivo);

        // 5. Guardar en la base de datos
        return corteRepository.save(corte);
    }

    public List<Corte> obtenerTodos() {
        return corteRepository.findAll();
    }
}