package com.gcstudios.entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.gcstudios.main.Game;
import com.gcstudios.world.Camera;
import com.gcstudios.world.World;

public class Player extends Entity{
	
	public static final int idle_dir = 0, right_dir = 1, left_dir = 2, up_dir = 3, down_dir = 4;
	//Quantos pixels antes ou depois da entrada a curva ainda é aceita (máximo 7).
	private static final int TOLERANCIA_CURVA = 6;
	
	public int dir = idle_dir;
	//Última direção pedida no teclado; fica guardada até dar para virar.
	private volatile int proxDir = idle_dir;
	public int lastDir = idle_dir;
	
	private int frames = 0, maxFrames = 7, index = 0, maxIndex = 1;
	public boolean moved = false;
	
	private BufferedImage[] rightPlayer, leftPlayer, upPlayer, downPlayer;
	private BufferedImage idlePlayer;

	public Player(int x, int y, int width, int height, double speed,BufferedImage sprite) {
		super(x, y, width, height,speed,sprite);
		
		rightPlayer = new BufferedImage[4];
		leftPlayer = new BufferedImage[4];
		upPlayer = new BufferedImage[4];
		downPlayer = new BufferedImage[4];
		
		idlePlayer = Game.spritesheet.getSprite(80, 0, 16, 16);
		
		for(int i = 0; i < 2; i++) {
			rightPlayer[i] = Game.spritesheet.getSprite(96 + (i * 16), 0, 16, 16);
			leftPlayer[i] = Game.spritesheet.getSprite(96 + (i * 16), 16, 16, 16);
			upPlayer[i] = Game.spritesheet.getSprite(128 + (i * 16), 0, 16, 16);
			downPlayer[i] = Game.spritesheet.getSprite(128 + (i * 16), 16, 16, 16);
		}
	}
	
	public void tick(){
		depth = 2;
		moved = false;
		if(!alinhaParaCurva()) {
			anda();
		}
		
		atravessaTunel();
		
		if (moved) {
			frames++;
			if (frames == maxFrames) {
				frames = 0;
				index++;
				if (index > maxIndex) index = 0;
			}
		}
		
		verificaPegaFruta();
		verificaPegaFrutão();
	}
	
	public void pedeDirecao(int direcao) {
		proxDir = direcao;
	}
	
	//Vira para a direção pedida se houver entrada. Retorna true se gastou o tick
	//se ajustando até a entrada, e false se o jogador deve andar normalmente.
	private boolean alinhaParaCurva() {
		int pedida = proxDir;
		if(pedida == idle_dir)
			return false;
		
		boolean vertical = pedida == up_dir || pedida == down_dir;
		double pos = vertical ? x : y;
		double entrada = Math.round(pos/World.TILE_SIZE)*World.TILE_SIZE;
		double falta = entrada - pos;
		if(Math.abs(falta) > TOLERANCIA_CURVA)
			return false;
		if(!caminhoLivre(pedida, vertical ? entrada : x, vertical ? y : entrada))
			return false;
		
		if(falta == 0) {
			dir = pedida;
			return false;
		}
		
		double passo = Math.signum(falta)*Math.min(speed, Math.abs(falta));
		if(vertical) {
			x += passo;
		}else {
			y += passo;
		}
		moved = true;
		return true;
	}
	
	private void anda() {
		if(dir == idle_dir || !caminhoLivre(dir, x, y))
			return;
		x += passoX(dir);
		y += passoY(dir);
		lastDir = dir;
		moved = true;
	}
	
	private boolean caminhoLivre(int direcao, double px, double py) {
		return World.isFree((int) (px + passoX(direcao)), (int) (py + passoY(direcao)));
	}
	
	private double passoX(int direcao) {
		return direcao == right_dir ? speed : direcao == left_dir ? -speed : 0;
	}
	
	private double passoY(int direcao) {
		return direcao == down_dir ? speed : direcao == up_dir ? -speed : 0;
	}
	
	//Ao passar metade do corpo pela borda, continua do lado oposto do mapa.
	private void atravessaTunel() {
		int larguraMapa = World.WIDTH*World.TILE_SIZE;
		int metade = width/2;
		if(x < -metade) {
			x += larguraMapa;
		}else if(x >= larguraMapa - metade) {
			x -= larguraMapa;
		}
	}
	
	public void verificaPegaFruta() {
		for(int i = 0; i < Game.entities.size(); i++) {
			Entity current = Game.entities.get(i);
			if(current instanceof Fruta) {
				if(Entity.isColidding(this, current)) {
					Game.frutaAtual++;
					Game.frutasPonto = Game.frutaAtual;
					Game.entities.remove(i);
					return;
				}
			}
		}
	}
	
	public void verificaPegaFrutão() {
		for(int i = 0; i < Game.entities.size(); i++) {
			Entity current = Game.entities.get(i);
			if(current instanceof Frutão) {
				if(Entity.isColidding(this, current)) {
					Game.frutãoAtual++;
					Game.frutãoPonto = Game.frutãoAtual*5;
					Game.entities.remove(i);
					return;
				}
			}
		}
	}

	public void render(Graphics g) {
	    BufferedImage spriteAtual = null;
	    
	    // Escolhe a animação baseada na direção (usando lastDir para não sumir quando parar)
	    if(lastDir == idle_dir) {
	    	spriteAtual = idlePlayer;
	    }else if (lastDir == right_dir) {
	        spriteAtual = rightPlayer[index];
	    } else if (lastDir == left_dir) {
	        spriteAtual = leftPlayer[index];
	    } else if (lastDir == up_dir) {
	        spriteAtual = upPlayer[index];
	    } else if (lastDir == down_dir) {
	        spriteAtual = downPlayer[index];
	    }

	    // Desenha com o ajuste da câmera (se o seu motor usar camera)
	    g.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y, null);
	    
	    // No túnel, a parte que sai por um lado aparece no outro
	    int larguraMapa = World.WIDTH*World.TILE_SIZE;
	    if(this.getX() < 0) {
	    	g.drawImage(spriteAtual, this.getX() + larguraMapa - Camera.x, this.getY() - Camera.y, null);
	    }else if(this.getX() + width > larguraMapa) {
	    	g.drawImage(spriteAtual, this.getX() - larguraMapa - Camera.x, this.getY() - Camera.y, null);
	    }
	}


}
