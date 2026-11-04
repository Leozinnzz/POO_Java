public class Comercial extends Edificacao {
	
	private String localizacao; 
	
	public Comercial(String localizacao, String disponibilidade, Double preco, String descricao,boolean ativo) {
		super(disponibilidade, preco, descricao, ativo);
		this.localizacao = localizacao; 
		this.setTipo('C'); 
	}
	
	@Override 
	public Double calculaPreco() {
		if(this.localizacao.equalsIgnoreCase("BAIRRO") && this.getDisponibilidade().equalsIgnoreCase("LOCAÇÃO"))
			return super.calculaPreco() * 1.05;
		
		else if(this.localizacao.equalsIgnoreCase("BAIRRO") && this.getDisponibilidade().equalsIgnoreCase("COMPRA"))
			return super.calculaPreco() * 1.07;
			
		else if (this.localizacao.equalsIgnoreCase("CENTRO") && this.getDisponibilidade().equalsIgnoreCase("LOCAÇÃO"))
			return super.calculaPreco() * 1.15; 
			
		else if (this.localizacao.equalsIgnoreCase("CENTRO") && this.getDisponibilidade().equalsIgnoreCase("COMPRA"))
			return super.calculaPreco() * 1.20;
		return super.calculaPreco();
	}
	
	public String getLocalizacao(){
		return localizacao;
	}
	
	public void setLocalizacao(String localizacao){
		this.localizacao = localizacao;
	}
	
}
