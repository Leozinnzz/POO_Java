public class Pickup extends Carro {
	private int capacidadeCarga; 
	private int pesoCarga; 
	
	public Pickup(int passageiros, int combustivel, Double rendimento,boolean cambioAutomatico, int capacidadeCarga, int pesoCarga){
		super(passageiros, combustivel, rendimento,cambioAutomatico);
		this.capacidadeCarga = capacidadeCarga; 
		
		if(pesoCarga > capacidadeCarga)
			this.pesoCarga = this.capacidadeCarga;
		else 
			this.pesoCarga = pesoCarga;
	}
	
	@Override
	public Double autonomia() {
		if(pesoCarga == capacidadeCarga)
			return super.autonomia() / 2.0;
		if(pesoCarga > 0 && pesoCarga < capacidadeCarga)
			return super.autonomia() * 0.75;
		
		return super.autonomia();
	}
	
	public int getCapacidadeCarga(){
		return capacidadeCarga;
	}
	
	public void setCapacidadeCarga(int capacidadeCarga){
		this.capacidadeCarga = capacidadeCarga;
	}
	
	public int getPesoCarga(){
		return pesoCarga;
	}
	
	public void setPesoCarga(int pesoCarga){
		if(pesoCarga > capacidadeCarga)
			this.pesoCarga = this.capacidadeCarga;
		else 
			this.pesoCarga = pesoCarga;
	}
	
	
	
	
}
