public class Hatch extends Carro{
	private int bagageiro; 
	
	public Hatch(int passageiros, int combustivel, Double rendimento, boolean cambioAutomatico, int bagageiro) {
		super(passageiros, combustivel, rendimento, cambioAutomatico);
		this.bagageiro = bagageiro;
	}
	
	@Override
	public Double autonomia() {
		return super.autonomia();
	}
	
	public Double calculaVolume(int passageiro) {
		Double volume = (double)bagageiro;
		if(this.getPassageiros() < 3) 
			return volume * 2.0; 
		else if(this.getPassageiros() == 3)
			return volume * 1.5;
		return volume;
	}
	
	public int getBagageiro(){
		return bagageiro;
	}
	
	public void setBagageiro(int bagageiro){
		this.bagageiro = bagageiro;
	}
	
}
