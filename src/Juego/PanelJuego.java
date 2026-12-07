package Juego;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class PanelJuego extends JPanel implements Runnable{
	
	//Hilo que usare + los FPS para hacer los calculos
	private Thread hilo;
	private final int FPS = 60;
	
	private Teclado teclado;
	private Jugador jugador;
	
	public PanelJuego() {
		/* Coloco un tamaño preferido y lo dimensiono para que el JFrame
		 * no tenga que tener un tamaño especifico si no se adapte a sus 
		 * componentes 
		 */
		setPreferredSize(new Dimension(800,600));
		setBackground(Color.BLACK);		
	}

	/* Metodo importante para iniciar el hilo, se llamara desde el main
	 * no se inicia en el main porque debemos esperar a que cargue primero
	 * el JFrame, con la variable global del hilo la iniciamos y la tarea
	 * que le damos sera referente a esta misma clase al run(),
	 * y aqui mismo lo iniciamos cuando la llamemos
	 */
	public void iniciarJuego() {
		hilo = new Thread(this);
		hilo.start();
	}
	
	@Override
	public void run() {
		/*
		 * 1 segundo en nanosegundos dividido entre 60 FPS; para que el juego 
		 * corra bien.
		 */
		double intervalo = 1000000000.0 / FPS;
		/*
		 * Siguiente dibujo suma el nanoTimepo del sistema y se lo suma al intervalo
		 * para calcular cuanto tiempo dura cada cosa y que no bajen los FPS, si
		 * un intervalo dura 16mls y otros metodos usan milisengundos en actuar,
		 * se le suma el tiempo para que llege a los 16 y no se pase
		 */
		double siguienteDibujo = System.nanoTime() + intervalo;
		
		while(hilo != null) {
			actualizar();
			
			repaint();
			
			try {
				double tiempoRestante = (siguienteDibujo - System.nanoTime()) / 1000000.0;
				
				if(tiempoRestante < 0) {
					tiempoRestante = 0;
				}
				
				hilo.sleep((long) tiempoRestante);
				
				siguienteDibujo += intervalo;
			}catch(InterruptedException e) {
				e.getMessage();
			}		
		}
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(Color.WHITE);
		g2.fillRect(40, 250, 20, 100);;
		
		
	}
}
