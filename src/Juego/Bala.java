package Juego;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Bala {
	
	private double x, y, vx, vy, velocidad;
	private int ancho, alto;
	private Color color;
	private int tiempoGracia = 10;
	
	public Bala(double x, double y, double vx, double vy, double velocidad, int ancho, int alto, Color color) {
		this.x = x;
		this.y = y;
		this.velocidad = velocidad;
		this.ancho = ancho;
		this.alto = alto;
		this.color = color;
		
		
		/*
		 * Calculos para ver donde va ir la bala Math.atan2 resta las coordenadas
		 * del destino - las del origen, origen es la posicion el centro de nuesto
		 * personaje para formar un triangulo rectangulo, y sacar el angulo exacto
		 * en radianes hacia el raton.
		 * 
		 * 
		 */
		double angulo = Math.atan2(vy - y, vx - x);
		this.vx = Math.cos(angulo) * velocidad;
		this.vy = Math.sin(angulo) * velocidad;
		
	}
	
	public void actualizar(int anchoPantalla, int altoPantalla) {
		/*
		 * damos la posicion x e y y la sumamos desde donde salga con los calculos anteriores,
		 * comparamos que la x sea menor o igual a 0, o que x sea mayor igual al ancho de la pantalla
		 * menos el ancho de la bala, lo mismo con la y, esto para que no se salga del recuadro
		 */
		
		x += vx;
		y += vy;
		
		if(x <= 0 || x >= anchoPantalla - ancho) {
			vx = -vx;
		}
		if(y <= 0 || y >= altoPantalla - alto) {
			vy = -vy;
		}
		
		/*
		 * Aqui haremos que la bala no tenga colision durante los primeros segundos
		 * para que al salir del centro del personaje pueda tener como unos frames
		 * de inmunidad para que no se muera solo al salir la bala
		 */
		if(tiempoGracia > 0) {
			tiempoGracia--;
		}
	}
	
	public void dibujar(Graphics2D g2) {
		g2.setColor(color);
		g2.fillRect((int) x,(int) y, ancho, alto);
	}
	
	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

	public double getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(double velocidad) {
		this.velocidad = velocidad;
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
	
	public Rectangle getHitBox() {
		return new Rectangle((int)x, (int)y, ancho, alto);
	}

	public double getVx() {
		return vx;
	}

	public void setVx(double vx) {
		this.vx = vx;
	}

	public double getVy() {
		return vy;
	}

	public void setVy(double vy) {
		this.vy = vy;
	}

	public int getTiempoGracia() {
		return tiempoGracia;
	}

	public void setTiempoGracia(int tiempoGracia) {
		this.tiempoGracia = tiempoGracia;
	}
	
	
}
