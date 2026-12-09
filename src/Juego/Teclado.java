package Juego;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Teclado implements KeyListener{

	public boolean arriba, abajo, espacio, derecha, izquierda;
	
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		// Este metodo es obligatorio tenerlo
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
		//Aqui obtengo la tecla pulsada, y lo comparo con otras teclas, para hacer la bandera booleana
		int codigo = e.getKeyCode();
		
		if(codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) {
			arriba = true;
		}
		
		if(codigo == KeyEvent.VK_S || codigo == KeyEvent.VK_DOWN) {
			abajo = true;
		}
		
		if(codigo == KeyEvent.VK_D || codigo == KeyEvent.VK_RIGHT) {
			derecha = true;
		}
			
		if(codigo == KeyEvent.VK_A || codigo == KeyEvent.VK_LEFT) {
			izquierda = true;
		}
			
		if(codigo == KeyEvent.VK_SPACE) {
			espacio = true;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
		//Aqui hago lo mismo que en Pressed pero cambio la bandera a false
		int codigo = e.getKeyCode();
		
		if(codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) {
			arriba = false;
		}
		
		if(codigo == KeyEvent.VK_S || codigo == KeyEvent.VK_DOWN) {
			abajo = false;
		}
		
		if(codigo == KeyEvent.VK_D || codigo == KeyEvent.VK_RIGHT) {
			derecha = false;
		}
		
		if(codigo == KeyEvent.VK_A || codigo == KeyEvent.VK_LEFT) {
			izquierda = false;
		}
			
		if(codigo == KeyEvent.VK_SPACE) {
			espacio = false;
		}
	}
	
	
	
}
