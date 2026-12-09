package Juego;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

public class PanelJuego extends JPanel implements Runnable{
	
	//Hilo que usare + los FPS para hacer los calculos
	private Thread hilo;
	private final int FPS = 60;
	
	private Teclado teclado = new Teclado();
	private Bala bala = null;
	private Jugador jugador = new Jugador(50, 50, Color.ORANGE, 40, 250, 6, teclado);
	
	public PanelJuego() {
		/* Coloco un tamaño preferido y lo dimensiono para que el JFrame
		 * no tenga que tener un tamaño especifico si no se adapte a sus 
		 * componentes 
		 */
		setPreferredSize(new Dimension(800,600));
		setBackground(Color.BLACK);	
		addKeyListener(teclado);
		setFocusable(true);
		
		/*
		 * Agregaremos un listener al mouse para crear la bala y y calculamoremos la posicion
		 * del jugador para determinar de donde saldra la bala, luego con ese calculo se lo 
		 * pasaremos a la creacion de la bala
		 */
		
		addMouseListener(new MouseAdapter() {

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub
				super.mousePressed(e);
				double centroX = jugador.getX() + jugador.getAncho() / 2.0;
				double centroY = jugador.getY() + jugador.getAlto() / 2.0;
				
				bala = new Bala(centroX, centroY, e.getX(), e.getY(), 7.0, 14, 14, Color.CYAN);
			}
			
		});
		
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
	
	
	//Aqui es donde se actualiza tanto el personaje y la bala y las demas cosas que se vayan agregando

	public void actualizar() {
		jugador.actualizar(getHeight(), getWidth());
		//Verificamos que la bala no sea nula para evitar errores
		if(bala != null) {
			bala.actualizar(getWidth(), getHeight());
			
		}
		
		if(bala != null && bala.getTiempoGracia() == 0 && bala.getHitBox().intersects(jugador.getHitBox())) {
			if(jugador.isEscudo()) {
				bala.setVx(-bala.getVx() * 1.15);
				bala.setVy(-bala.getVy() * 1.15);
				bala.setTiempoGracia(15);
				System.out.println("Escudo");
			}else {
				System.out.println("Has chocado!");
			}
			
		}
			
		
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
				
				Thread.sleep((long) tiempoRestante);
				
				siguienteDibujo += intervalo;
			}catch(InterruptedException e) {
				e.printStackTrace();
			}		
		}
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D) g;
		
		//Aqui dibujamos todo lo que son los graficos
		jugador.dibujar(g2);
		if(bala != null) {
			bala.dibujar(g2);
			
		}
		
	}
}
