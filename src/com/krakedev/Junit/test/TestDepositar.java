package com.krakedev.Junit.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.entidades.Cliente;
import com.krakedev.entidades.Cuenta;
import com.krakedev.financiero.servicio.Banco;

public class TestDepositar {
	
	@Test
    public void depositarDinero() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("175866369", "Juan", "Perez");
        Cuenta cuenta = banco.crearCuenta(cliente);
        cuenta.setSaldoActual(500.0);

        banco.agregarDinero(200.0, cuenta);

        // Validación con assertEquals
        assertEquals(700.0, cuenta.getSaldoActual());
    }

}
