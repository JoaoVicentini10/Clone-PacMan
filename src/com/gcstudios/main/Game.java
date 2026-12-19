package com.gcstudios.main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JFrame;


import com.gcstudios.entities.Enemy;
import com.gcstudios.entities.Entity;
import com.gcstudios.entities.Player;
import com.gcstudios.graficos.Spritesheet;
import com.gcstudios.graficos.UI;
import com.gcstudios.world.World;

public class Game extends Canvas implements Runnable,KeyListener,MouseListener,MouseMotionListener{

	private static final long serialVersionUID = 1L;
	public static JFrame frame;
	private Thread thread;
	private volatile boolean isRunning = true;
	public static final int WIDTH = 432;
	public static final int HEIGHT = 472;
	public static final int SCALE = 1;
	
	private BufferedImage image;
	

	public static List<Entity> entities;
	public static Spritesheet spritesheet;
	public static World world;
	public static Player player;
	
	public UI ui;
	
	public enum Estado { JOGANDO, DERROTA, VITORIA }
	public static Estado estado = Estado.JOGANDO;
	//Marcado pelo teclado e tratado no tick, para reiniciar sempre na thread do jogo.
	private volatile boolean reiniciar = false;
	
	public static int frutaAtual = 0;
	public static int frutasContagem = 0;
	public static int frutasPonto = 0;
	public static int frutãoAtual = 0;
	public static int frutãoContagem = 0;
	public static int frutãoPonto = 0;
	
	public Game(){
		addKeyListener(this);
		addMouseListener(this);
		addMouseMotionListener(this);
		setPreferredSize(new Dimension(WIDTH*SCALE,HEIGHT*SCALE));
		image = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB);
		
		//Inicializando objetos.
		spritesheet = new Spritesheet("/spritesheet.png");
		ui = new UI();
		iniciarPartida();
		//A janela só abre com tudo pronto, pois o teclado já usa o player.
		initFrame();
	}
	
	private void iniciarPartida() {
		frutaAtual = 0;
		frutasContagem = 0;
		frutasPonto = 0;
		frutãoAtual = 0;
		frutãoContagem = 0;
		frutãoPonto = 0;
		
		entities = new ArrayList<Entity>();
		player = new Player(0,0,16,16,1,spritesheet.getSprite(80, 0,16,16));
		world = new World("/level1.png");
		entities.add(player);
		
		reiniciar = false;
		estado = Estado.JOGANDO;
	}
	
	public void initFrame(){
		frame = new JFrame("Pac-Man");
		frame.add(this);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	
	public synchronized void start(){
		thread = new Thread(this);
		isRunning = true;
		thread.start();
	}
	
	public synchronized void stop(){
		isRunning = false;
		//A thread do jogo não pode esperar por ela mesma.
		if(Thread.currentThread() == thread)
			return;
		try {
			thread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String args[]){
		Game game = new Game();
		game.start();
	}
	
	public void tick(){
		if(estado != Estado.JOGANDO) {
			if(reiniciar)
				iniciarPartida();
			return;
		}
		
		for(int i = 0; i < entities.size(); i++) {
			Entity e = entities.get(i);
			e.tick();
		}
		
		verificaFimDeJogo();
	}
	
	private void verificaFimDeJogo() {
		if(frutaAtual == frutasContagem && frutãoAtual == frutãoContagem) {
			estado = Estado.VITORIA;
			return;
		}
		
		for(int i = 0; i < entities.size(); i++) {
			Entity e = entities.get(i);
			if(e instanceof Enemy && ((Enemy) e).encostouNoJogador()) {
				estado = Estado.DERROTA;
				return;
			}
		}
	}
	


	
	public void render(){
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null){
			this.createBufferStrategy(3);
			return;
		}
		Graphics g = image.getGraphics();
		g.setColor(new Color(0,0,0));
		g.fillRect(0, 0,WIDTH,HEIGHT);
		
		/*Renderiza��o do jogo*/
		//Graphics2D g2 = (Graphics2D) g;
		world.render(g);
		Collections.sort(entities,Entity.nodeSorter);
		for(int i = 0; i < entities.size(); i++) {
			Entity e = entities.get(i);
			e.render(g);
		}
		/***/
		g.dispose();
		g = bs.getDrawGraphics();
		g.drawImage(image, 0, 0,WIDTH*SCALE,HEIGHT*SCALE,null);
		ui.render(g);
		bs.show();
	}
	
	public void run() {
		long lastTime = System.nanoTime();
		double amountOfTicks = 60.0;
		double ns = 1000000000 / amountOfTicks;
		double delta = 0;
		int frames = 0;
		double timer = System.currentTimeMillis();
		requestFocus();
		while(isRunning){
			long now = System.nanoTime();
			delta+= (now - lastTime) / ns;
			lastTime = now;
			if(delta >= 1) {
				tick();
				render();
				frames++;
				delta--;
			}else {
				//Descansa até o próximo tick, para não ocupar um núcleo inteiro da CPU.
				try {
					Thread.sleep(1);
				} catch (InterruptedException e) {
					isRunning = false;
				}
			}
			
			if(System.currentTimeMillis() - timer >= 1000){
				System.out.println("FPS: "+ frames);
				frames = 0;
				timer+=1000;
			}
			
		}
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if(estado != Estado.JOGANDO && e.getKeyCode() == KeyEvent.VK_ENTER) {
			reiniciar = true;
			return;
		}
		
		switch(e.getKeyCode()) {
		case KeyEvent.VK_RIGHT: case KeyEvent.VK_D:
			player.pedeDirecao(Player.right_dir);
			break;
		case KeyEvent.VK_LEFT: case KeyEvent.VK_A:
			player.pedeDirecao(Player.left_dir);
			break;
		case KeyEvent.VK_UP: case KeyEvent.VK_W:
			player.pedeDirecao(Player.up_dir);
			break;
		case KeyEvent.VK_DOWN: case KeyEvent.VK_S:
			player.pedeDirecao(Player.down_dir);
			break;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseClicked(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {	
	}

	@Override
	public void mouseReleased(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseDragged(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
	
	}

	
}
