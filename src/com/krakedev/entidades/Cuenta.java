package com.krakedev.entidades;

public class Cuenta {

	private String id;
	private double SaldoActual;
	private String tipo;
	private Cliente propietario;
	
	
	public Cuenta(String id) {
		this.id = id;
		this.SaldoActual=0;
		this.tipo="A";
		propietario=new Cliente();
		
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public double getSaldoActual() {
		return SaldoActual;
	}

	public void setSaldoActual(double saldoActual) {
		SaldoActual = saldoActual;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public Cliente getPropietario() {
		return propietario;
	}

	public void setPropietario(Cliente propietario) {
		this.propietario = propietario;
	}

	public void imprimir() {
		String mensaje;
		mensaje= " Id : " + id + " Saldo Actual es: " +SaldoActual + " Tipo: " +tipo + "Cedula Cliente Propietario: " +propietario.getCedula() ; 
		
		System.out.println(mensaje);
	}
	
	
	
	
}
