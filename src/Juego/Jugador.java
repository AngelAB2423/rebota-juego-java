package Juego;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Jugador {
	private int ancho;
	private int alto;
	private Color color;
	private int x;
	private int y;
	private int velocidad;
	private Teclado teclado;
	private boolean escudo;
	private int tiempoEscudo = 0;
	private int cooldownEscudo = 0;
	
	public Jugador(int ancho, int alto, Color color, int x, int y, int velocidad, Teclado teclado) {
		this.ancho = ancho;
		this.alto = alto;
		this.color = color;
		this.x = x;
		this.y = y;
		this.velocidad = velocidad;
		this.teclado = teclado;
	}

	public void actualizar(int altoPantalla, int anchoPantalla) {
		if(teclado.arriba) {
			y -= velocidad;
		}
		if(teclado.abajo) {
			y +=velocidad;
		}
		
		if(teclado.izquierda) {
			x -= velocidad;
		}
		
		if(teclado.derecha) {
			x += velocidad;
		}
		
		if(y < 0) {
			y = 0;
		}
		if(y > altoPantalla - alto) {
			y = altoPantalla - alto;
		}
		
		if(x < 0) {
			x = 0;
		}
		
		if(x > anchoPantalla - ancho) {
			x = anchoPantalla - ancho;
		}
		
		/*
		 * Escudo para que la bala rebote, verificaremos que el se presione la tecla espacio
		 * y que el escudo este en false y que el cooldown este en 0 o si no podriamos siempre
		 * dar clic en espacio asi que controlamos un tiempo de enfriamento
		 */
		if(teclado.espacio && escudo == false && cooldownEscudo == 0) {
			escudo = true;
			tiempoEscudo = 24;
			cooldownEscudo = 72;
		}
		
		/*
		 * Aqui vemos que si el escudo esta en true o sea activo le pondremos un tiempo
		 * para que desaparezca.
		 */
		if(escudo == true) {
			tiempoEscudo--;
			if(tiempoEscudo <= 0) {
				escudo = false;
			}
		}
		
		/*
		 * Aqui hacemos el calculo de enfriamiento para el escudo
		 */
		if(cooldownEscudo > 0) {
			cooldownEscudo--;
		}
		
	}
	
	public void dibujar(Graphics2D g2) {
		g2.setColor(color);
		g2.fillOval(x, y, ancho, alto);
		
		
		/*
		 * Dibujamos un escudo si esta activo, color azul y sera un ovalo
		 * el colocaremos la posicion x del jugador -10 tanto el x como y,
		 * esa sera la distancia de nuestro personaje, luego hacemos el circulo
		 * pero sumandole 20, porque si solo sumamos 10 queda otra vez pegado al cuerpo
		 * es el doble de la resta anterior
		 */
		if(escudo == true) {
			g2.setColor(Color.BLUE);
			g2.drawOval(x - 10, y - 10, ancho + 20, alto + 20);
		}
		
	}

	
	
	public boolean isEscudo() {
		return escudo;
	}

	public void setEscudo(boolean escudo) {
		this.escudo = escudo;
	}

	public int getTiempoEscudo() {
		return tiempoEscudo;
	}

	public void setTiempoEscudo(int tiempoEscudo) {
		this.tiempoEscudo = tiempoEscudo;
	}

	public int getCooldownEscudo() {
		return cooldownEscudo;
	}

	public void setCooldownEscudo(int cooldownEscudo) {
		this.cooldownEscudo = cooldownEscudo;
	}

	public int getAncho() {
		return ancho;
	}

	public void setAncho(int ancho) {
		this.ancho = ancho;
	}

	public int getAlto() {
		return alto;
	}

	public void setAlto(int alto) {
		this.alto = alto;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}

	public Teclado getTeclado() {
		return teclado;
	}

	public void setTeclado(Teclado teclado) {
		this.teclado = teclado;
	}
	
	/*
	 * Esta clase Rectangle sirve para las colisiones y esta tanto en personaje
	 * como en la bala para que haga sus calculos internos y pueda con la hitbox
	 * ver la colision.
	 */
	public Rectangle getHitBox() {
		return new Rectangle(x - 10, y - 10, ancho + 20, alto + 20);
	}
	
}
