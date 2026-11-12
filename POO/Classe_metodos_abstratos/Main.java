public class Main{
	public static void main(String[] args){
		DiaDosNamorados d = new DiaDosNamorados("destinario namorada");
		Natal n = new Natal("Destinatario natalino");
		Aniversario a = new Aniversario("Destinatario sortudo aniversariante");
		
		
		System.out.println("Dia dos namorados: " + d.showMessage());
		System.out.println("Natal: " + n.showMessage());
		System.out.println("Aniversario: " + a.showMessage());
	}
}
