package com.krakedev.Junit.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.entidades.Cliente;
import com.krakedev.entidades.Cuenta;
import com.krakedev.financiero.servicio.Banco;



public class TestCrearCuenta {
	
	    @Test
	    public void crearCuenta() {
	        Banco banco = new Banco();
	        Cliente cliente = new Cliente("175866369", "Juan", "Perez");

	        Cuenta nuevaCuenta = banco.crearCuenta(cliente);

	        // Validaciones con assertEquals
	        assertEquals(cliente, nuevaCuenta.getPropietario());
	        assertEquals("1000", nuevaCuenta.getId());       
	        assertEquals(0.0, nuevaCuenta.getSaldoActual()); 
	        assertEquals(null, nuevaCuenta.getTipo());       
	    }

}
