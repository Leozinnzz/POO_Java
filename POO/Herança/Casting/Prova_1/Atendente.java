public class Atendente extends Funcionario {
	private String turno; 
	
	public Atendente(int registro, String turno, String nome, Double salario){
		super(nome, salario, registro);
		this.turno = turno;
	}
	
	@Override
	public Double calculaSalario(){
		if(this.turno.equalsIgnoreCase("MANHA"))
		
			return super.calculaSalario();
			
		else if(this.turno.equalsIgnoreCase("NOITE"))
		
			return super.calculaSalario() + (super.calculaSalario() * 0.2);
		else
			return null;
	}
	
	public String atenderUsuario(String nome) {
		return "Usuário [" + nome + "] atendido no turno [" + turno + "].";
	}
	
	
	public String getTurno(){
		return turno;
	}
	
	public void setTurno(String turno){
		this.turno = turno;
	}
}
