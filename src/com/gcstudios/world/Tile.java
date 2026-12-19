package com.gcstudios.world;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.gcstudios.main.Game;

public class Tile {
	
	public static BufferedImage TILE_FLOOR = Game.spritesheet.getSprite(16, 16, 16, 16);
	
	public static BufferedImage PAREDE_ESQUERDA = Game.spritesheet.getSprite(0,16,16,16);
	public static BufferedImage PAREDE_DIREITA = Game.spritesheet.getSprite(32,16,16,16);
	public static BufferedImage PAREDE_CIMA = Game.spritesheet.getSprite(16,0,16,16);
	public static BufferedImage PAREDE_BAIXO = Game.spritesheet.getSprite(16,32,16,16);
	
	public static BufferedImage PAREDE_CANTO_ESQ_BAIXO = Game.spritesheet.getSprite(0, 32,16,16);
	public static BufferedImage PAREDE_CANTO_ESQ_CIMA = Game.spritesheet.getSprite(0,0,16,16);
	public static BufferedImage PAREDE_CANTO_DIR_BAIXO = Game.spritesheet.getSprite(32,32,16,16);
	public static BufferedImage PAREDE_CANTO_DIR_CIMA = Game.spritesheet.getSprite(32,0,16,16);
	
	public static BufferedImage PAREDE_QUINA_ESQUERDA = Game.spritesheet.getSprite(0,64,16,16);
	public static BufferedImage PAREDE_QUINA_DIREITA = Game.spritesheet.getSprite(32,64,16,16);
	public static BufferedImage PAREDE_QUINA_CIMA = Game.spritesheet.getSprite(16,48,16,16);
	public static BufferedImage PAREDE_QUINA_BAIXO = Game.spritesheet.getSprite(16,80,16,16);
	
	public static BufferedImage PAREDE_DUPLA_RETA = Game.spritesheet.getSprite(0,112,16,16);
	public static BufferedImage PAREDE_DUPLA_DEITADA = Game.spritesheet.getSprite(0, 96,16,16);
	
	public static BufferedImage PAREDE_CANTO_DUPLO_ESQ_BAIXO = Game.spritesheet.getSprite(16, 112,16,16);
	public static BufferedImage PAREDE_CANTO_DUPLO_ESQ_CIMA = Game.spritesheet.getSprite(16,96,16,16);
	public static BufferedImage PAREDE_CANTO_DUPLO_DIR_BAIXO = Game.spritesheet.getSprite(32,112,16,16);
	public static BufferedImage PAREDE_CANTO_DUPLO_DIR_CIMA = Game.spritesheet.getSprite(32, 96,16,16);

	public static BufferedImage PAREDE_4_CANTOS = Game.spritesheet.getSprite(32, 80,16,16); 
	
	public static BufferedImage PAREDE_ESPECIAL_CIMA_BAIXO = Game.spritesheet.getSprite(48, 96,16,16); 
	public static BufferedImage PAREDE_ESPECIAL_ESQ_DIR = Game.spritesheet.getSprite(48, 112,16,16); 
	public static BufferedImage PAREDE_ESPECIAL_DIR_ESQ = Game.spritesheet.getSprite(64, 96,16,16); 
	public static BufferedImage PAREDE_ESPECIAL_BAIXO_CIMA = Game.spritesheet.getSprite(64, 112,16,16); 
	
	private BufferedImage sprite;
	private int x,y;
	
	public Tile(int x,int y,BufferedImage sprite){
		this.x = x;
		this.y = y;
		this.sprite = sprite;
	}
	
	public void render(Graphics g){
		g.drawImage(sprite, x - Camera.x, y - Camera.y, null);
	}

}
