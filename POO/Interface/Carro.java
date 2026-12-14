public class Carro extends Veiculo implements Manutencao, Seguro{ 
	private boolean arCondicionado;
	
	public Carro(String modelo, int ano, double consumo, boolean arCondicionado) {
		super(modelo, ano, consumo);
		this.arCondicionado = arCondicionado;
	}
	
	
	public boolean isArCondicionado() {
		return arCondicionado;
	}
	
	public void setArCondicionado(boolean arCondicionado) {
		this.arCondicionado = arCondicionado;
	}
	
	@Override
	public double calcularCusto(double distancia, double precoCombustivel){
		if(arCondicionado) {
			double aumento = distancia / this.getConsumo() * 1.1; 
			return ((distancia / this.getConsumo()) * precoCombustivel) + aumento;
		}
		return (distancia / this.getConsumo()) * precoCombustivel;
	}
	
	@Override
	public double calcularPremioSeguro() {
		return  2000.0 + (2025 - this.getAno()) * 50.0;
	}
	
	@Override
	public String renovarSeguro() {
		return  "Seguro do carro " + this.getModelo() + " renovado com sucesso!";
	}
	
	@Override
	public double custoManutencao(){
		return 500.0 + ( 50.0 * (2025 - this.getAno()));
	}
	
	@Override
	public boolean precisaManutencao(int kmRodados) {
		if(kmRodados > 10000)
			return true;
		return false;
	}
	
}
