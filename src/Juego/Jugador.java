package Juego;

import java.awt.Color;
import java.awt.Graphics2D;

public class Jugador {
	private int ancho;
	private int alto;
	private Color color;
	private int x;
	private int y;
	private int velocidad;
	private Teclado teclado;
	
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
		
	}
	
	public void dibujar(Graphics2D g2) {
		g2.setColor(color);
		g2.fillOval(x, y, ancho, alto);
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
	
}
