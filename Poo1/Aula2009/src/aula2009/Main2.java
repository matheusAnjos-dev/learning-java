package aula2009;

import javax.swing.JOptionPane;

public class Main2 {

	public static void main(String[] args) {
		String s  = JOptionPane.showInputDialog("Digite um texto:");
		int i = Integer.parseInt(JOptionPane.showInputDialog("Digite um inteiro:"));
		float f = Float.parseFloat(JOptionPane.showInputDialog("Digite um float:"));
		double d = Double.parseDouble(JOptionPane.showInputDialog("Digite um double:"));
		
		JOptionPane.showMessageDialog(null, "Variaveis lidas"
				+"\nString:" + s
				+"\nInteiro:" + i
				+"\nFloat:" + f
				+"\nDouble:" + d,
				"Retorno das variveis lidas", JOptionPane.ERROR_MESSAGE);
				
		
		

	}

}
 