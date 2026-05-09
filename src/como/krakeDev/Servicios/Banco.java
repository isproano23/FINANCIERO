package como.krakeDev.Servicios;

import com.krakedev.entidades.Cliente;
import com.krakedev.entidades.Cuenta;

public class Banco {

	private int ultimoCodigo = 1000;

	public Banco() {
	}

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}
	
	public Cuenta crearCuenta(Cliente cliente) {
		
		String codigoStr=ultimoCodigo+"";
		ultimoCodigo++;
		Cuenta cuentanueva=new Cuenta("A");
		
		cuentanueva.setPropietario(cliente);
		
		return cuentanueva;
	}
	
	public boolean agregarDinero(double monto, Cuenta cuenta) {
		
		if(monto<=0) {
			return false;
				
		}
		
		double nuevosaldo=cuenta.getSaldoActual()+monto;
		cuenta.setSaldoActual(nuevosaldo);
		return true;
		
	}
	
	public boolean Retirar(double monto, Cuenta cuenta) {
		 if(monto<=0) {
			 
		 }else if(monto > cuenta.getSaldoActual()) {
			 
			 return false;
		 }
			
			double nuevosaldo=cuenta.getSaldoActual()-monto;
			cuenta.setSaldoActual(nuevosaldo);
		
		
		return true;
		
	}
	
	
	  public boolean transferirDinero(Cuenta origen, Cuenta destino, double monto) {
	        if (monto <= 0) {
	            return false;
	        }

	        if (monto > origen.getSaldoActual()) {
	            return false;
	        }
	        double nuevoSaldoOrigen = origen.getSaldoActual() - monto;
	        origen.setSaldoActual(nuevoSaldoOrigen);

	   
	        double nuevoSaldoDestino = destino.getSaldoActual() + monto;
	        destino.setSaldoActual(nuevoSaldoDestino);

	        return true;
	    }
}
