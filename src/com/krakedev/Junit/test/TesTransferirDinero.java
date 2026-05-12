package com.krakedev.Junit.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.entidades.Cliente;
import com.krakedev.entidades.Cuenta;
import com.krakedev.financiero.servicio.Banco;

public class TesTransferirDinero {
	
	 @Test
	    public void transferirDinero() {
	        Banco banco = new Banco();
	        Cliente cliente1 = new Cliente("175866369", "Carlos", "Diaz");
	        Cliente cliente2 = new Cliente("124533369", "Ana", "Torres");

	        Cuenta cuentaOrigen = banco.crearCuenta(cliente1);
	        Cuenta cuentaDestino = banco.crearCuenta(cliente2);

	        cuentaOrigen.setSaldoActual(1000.0);
	        cuentaDestino.setSaldoActual(500.0);

	        banco.transferirDinero(cuentaOrigen, cuentaDestino, 200.0);

	        // Validaciones con assertEquals
	        assertEquals(800.0, cuentaOrigen.getSaldoActual());
	        assertEquals(700.0, cuentaDestino.getSaldoActual());
	    }

}
