public class Imobiliaria {
	
	private Imovel[]  imoveis;
	
	public Imobiliaria(){
		imoveis = new Imovel[10];
	}
	
	public boolean adicionaImovel(Residencial r){
		for(int i = 0; i < imoveis.length; i++) {
			if(imoveis[i] == null) {
				imoveis[i] = r;
				return true;
			}
		}
		return false;
	}
	
	public boolean adicionaImovel(Comercial c){
		for(int i = 0; i < imoveis.length; i++) {
			if(imoveis[i] == null) {
				imoveis[i] = c;
				return true;
			}
		}
		return false;
	}
	
	public boolean excluiImovel(String descricao) {
		for (int i = 0; i < imoveis.length; i++) {
			if(imoveis[i] != null) {
				if(this.imoveis[i].getDescricao().equalsIgnoreCase(descricao)) {
					this.imoveis[i] = null;
					return true;
				}
				continue;
			}
		}
		return false;
	}
	
	public Imovel[] disponiveis(){
		return imoveis; 
	}
	
	
	public Residencial[] residenciais(){
        int cont = 0;
        for(int i = 0; i < imoveis.length; i++) {
            if(imoveis[i] instanceof Residencial) {
                cont++;
            }
        }
        
        Residencial[] imoveisResidenciais = new Residencial[cont];
        
        int idcR = 0; 
        for(int i = 0; i < imoveis.length; i++) {
            if(imoveis[i] instanceof Residencial) {
                imoveisResidenciais[idcR] = (Residencial) imoveis[i];
                idcR++;
            }
        }
        return imoveisResidenciais;
    }
    
    
    public Comercial[] comerciais(){
        int cont = 0;
        for(int i = 0; i < imoveis.length; i++) {
            if(imoveis[i] instanceof Comercial) {
                cont++;
            }
        }
        
        Comercial[] imoveisComerciais = new Comercial[cont];
        
        int idcC = 0; 
        for(int i = 0; i < imoveis.length; i++) {
            if(imoveis[i] instanceof Comercial) {
                imoveisComerciais[idcC] = (Comercial) imoveis[i];
                idcC++;
            }
        }
        return imoveisComerciais;
    }
    
	
	public Imovel buscaImovel(String descricao){
		for(int i = 0; i < imoveis.length; i++) {
			if(imoveis[i] != null) {
				if(imoveis[i].getDescricao().equalsIgnoreCase(descricao)) { 
					return imoveis[i];
				}
			}
		}
		return null;
	}
	
	
	
	
	
	
	public Imovel[] getImoveis(){
		return imoveis; 
	}
	
	public void setImoveis(Imovel[] imoveis){
		this.imoveis = imoveis;
	}
	
}
