package com.gcstudios.entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Random;

import com.gcstudios.main.Game;
import com.gcstudios.world.AStar;
import com.gcstudios.world.Vector2i;



public class Enemy extends Entity{
	
	private static final int DISTANCIA_CONTATO = 12;
	
	public boolean ghostmode = false; 
	public int ghostframes = 0;
	

	public Enemy(int x, int y, int width, int height,int speed, BufferedImage sprite) {
		super(x, y, width, height,speed,sprite);
	}

	public void tick(){
		depth = 1;
		if(path == null || path.size() == 0) {
				Vector2i start = new Vector2i(((int)(x/16)),((int)(y/16)));
				Vector2i end = new Vector2i(((int)(Game.player.x/16)),((int)(Game.player.y/16)));
				path = AStar.findPath(Game.world, start, end);
			}
		
			if(new Random().nextInt(100) < 50)
				followPath(path);
			
			if(x % 16 == 0 && y % 16 == 0) {
				if(new Random().nextInt(100) < 10) {
					Vector2i start = new Vector2i(((int)(x/16)),((int)(y/16)));
					Vector2i end = new Vector2i(((int)(Game.player.x/16)),((int)(Game.player.y/16)));
					path = AStar.findPath(Game.world, start, end);
				}
			}
	}
	

	
	//Exige uma sobreposição visível dos sprites, e não só 1 pixel de borda.
	public boolean encostouNoJogador() {
		return calculateDistance(getX(), getY(), Game.player.getX(), Game.player.getY()) < DISTANCIA_CONTATO;
	}
	
	public void render(Graphics g) {
		super.render(g);
	}
	
	
}
