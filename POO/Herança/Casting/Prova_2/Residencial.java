public class Residencial extends Edificacao {
	
	private String tipoResidencia;
	
	public Residencial(String tipoResidencia, String disponibilidade, Double preco, String descricao, boolean ativo){
		super(disponibilidade, preco, descricao, ativo);
		this.tipoResidencia = tipoResidencia;
		this.setTipo('R');
	}
	
	@Override
	public Double calculaPreco(){
		if(this.tipoResidencia.equalsIgnoreCase("CASA") && this.getDisponibilidade().equalsIgnoreCase("LOCAÇÃO"))
			return super.calculaPreco() * 1.1;
		
		else if(this.tipoResidencia.equalsIgnoreCase("CASA") && this.getDisponibilidade().equalsIgnoreCase("COMPRA"))
			return super.calculaPreco() * 1.05;
			
		else if (this.tipoResidencia.equalsIgnoreCase("APARTAMENTO") && this.getDisponibilidade().equalsIgnoreCase("LOCAÇÃO"))
			return super.calculaPreco() * 1.15; 
			
		else if (this.tipoResidencia.equalsIgnoreCase("APARTAMENTO") && this.getDisponibilidade().equalsIgnoreCase("COMPRA"))
			return super.calculaPreco() * 1.03;
			
		return super.calculaPreco();
	}
	
	public String getTipoResidencia(){
		return tipoResidencia;
	}
	
	public void setTipoResidencia(String tipoResidencia){
		this.tipoResidencia = tipoResidencia;
	}
	
}
