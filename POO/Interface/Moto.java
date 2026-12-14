public class Moto extends Veiculo implements Seguro {
	
	private boolean partidaEletrica;
	
	public Moto(String modelo, int ano, double consumo, boolean partidaEletrica){
		super(modelo, ano, consumo);
		this.partidaEletrica = partidaEletrica;
	}	
	
	@Override
	public double calcularCusto(double distancia, double precoCombustivel){
		if(partidaEletrica) {
			double aumento = distancia / this.getConsumo() * 1.05; 
			return ((distancia / this.getConsumo()) * precoCombustivel) + aumento;
		}
		return (distancia / this.getConsumo()) * precoCombustivel;
	}
	
	@Override
	public double calcularPremioSeguro(){
		return 800.0 + (2025 - this.getAno()) * 30.0;
	}
	
	@Override
	public String renovarSeguro() {
		return  "Seguro da moto " + this.getModelo() + " renovado com sucesso!";
	}
	
	public boolean isPartidaEletrica(){
		return partidaEletrica;
	}
	
	public void setPartidaEletrica(boolean partidaEletrica){
		this.partidaEletrica = partidaEletrica;
	}
	
	
}
