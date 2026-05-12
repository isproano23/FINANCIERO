package com.krakedev.Junit.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.entidades.Cliente;
import com.krakedev.entidades.Cuenta;
import com.krakedev.financiero.servicio.Banco;

public class TestRetirar {
	
	@Test
    public void retirarDinero() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("175866369", "Maria", "Lopez");
        Cuenta cuenta = banco.crearCuenta(cliente);
        cuenta.setSaldoActual(1000.0);

        banco.Retirar(300.0, cuenta);

        // Validación con assertEquals
        assertEquals(700.0, cuenta.getSaldoActual());
    }

}
