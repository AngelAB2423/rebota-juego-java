package Juego;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App extends JFrame{
	
	/* El JFrame que contendra el panel del juego, se instancia una variable
	 * PanelJuego, y se agrega, luego usamos pack() para lo del tamaño de los 
	 * componentes, lo colocamos en posicion null, para que aparezca en el 
	 * centro, y decimos que no queremos que sea reajustable, por ultimo 
	 * usamos el metodo de iniciar el juego, una vez se haya configurado el JFrame
	 */
	PanelJuego panel;
	public App() {
		setTitle("Rebota");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		panel = new PanelJuego();
		add(panel);
		pack();
		setLocationRelativeTo(null);
		setResizable(false);
	}
	
	/* Crearemos un arrancador para llamarlo en el main cuando se carge el JFrame,
	 * y cuando sea visible arrancamos el juego
	 */
	public void arrancar() {
		panel.iniciarJuego();
	}
	
	/* En el main quien ejecuta todo, usamos el metodo de SwingUtilities.invokelater()
	 * y creamos el JFrame, y colocamos que sea visible
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			App app = new App();
			app.setVisible(true);
			app.arrancar();
		});
	}
	
	
}
