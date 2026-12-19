package com.gcstudios.world;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.gcstudios.entities.Enemy;
import com.gcstudios.entities.Entity;
import com.gcstudios.entities.Fruta;
import com.gcstudios.entities.Frutão;
import com.gcstudios.main.Game;

public class World {

	public static Tile[] tiles;
	public static int WIDTH,HEIGHT;
	public static final int TILE_SIZE = 16;
	
	
	public World(String path){
		try {
			BufferedImage map = ImageIO.read(getClass().getResource(path));
			int[] pixels = new int[map.getWidth() * map.getHeight()];
			WIDTH = map.getWidth();
			HEIGHT = map.getHeight();
			tiles = new Tile[map.getWidth() * map.getHeight()];
			map.getRGB(0, 0, map.getWidth(), map.getHeight(),pixels, 0, map.getWidth());
			for(int xx = 0; xx < map.getWidth(); xx++){
				for(int yy = 0; yy < map.getHeight(); yy++){
					int pixelAtual = pixels[xx + (yy * map.getWidth())];
					tiles[xx + (yy * WIDTH)] = new FloorTile(xx*16,yy*16,Tile.TILE_FLOOR);
					if(pixelAtual == 0xFF000000){
						//Floor
						tiles[xx + (yy * WIDTH)] = new FloorTile(xx*16,yy*16,Tile.TILE_FLOOR);
						
					}
					/* --- Paredes  --- */
					//parede lado de fora
					else if(pixelAtual == 0xFF00a5ae) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_DUPLA_RETA);
					}else if(pixelAtual == 0xFF006e74){
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_DUPLA_DEITADA);
					}
					//cantos lado de fora
					else if(pixelAtual == 0xFF00f2ff) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_DUPLO_ESQ_BAIXO);
					}else if(pixelAtual == 0xFF00f2f1) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_DUPLO_DIR_BAIXO);
					}else if(pixelAtual == 0xFF00f2f2) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_DUPLO_DIR_CIMA);
					}else if(pixelAtual == 0xFF00f2f3) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_DUPLO_ESQ_CIMA);
					}
					//quinas
					else if(pixelAtual == 0xFF00c0cb) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_QUINA_CIMA);
					}else if(pixelAtual == 0xFF00c0cc) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_QUINA_BAIXO);
					}else if(pixelAtual == 0xFF00c0cd) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_QUINA_DIREITA);
					}else if(pixelAtual == 0xFF00c0ce) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_QUINA_ESQUERDA);
					}
					//bolinhha
					else if(pixelAtual == 0xFF00c6d1) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_4_CANTOS);
					}
					//parede especiais 
					else if(pixelAtual == 0xFF006e73) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_ESPECIAL_CIMA_BAIXO);
					}else if(pixelAtual == 0xFF006e72) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_ESPECIAL_BAIXO_CIMA);
					}else if(pixelAtual == 0xFF006e71) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_ESPECIAL_ESQ_DIR);
					}else if(pixelAtual == 0xFF006e70) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_ESPECIAL_DIR_ESQ);
					}
					//parede internas
					else if(pixelAtual == 0xFF1bf3ff) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_BAIXO);
					}else if(pixelAtual == 0xFF1ff4ff) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CIMA);
					}else if(pixelAtual == 0xFF21f4ff) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_DIREITA);
					}else if(pixelAtual == 0xFF21f3ff) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_ESQUERDA);
					}
					//cantos internos
					else if(pixelAtual == 0xFF007a7a) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_DIR_CIMA);
					}else if(pixelAtual == 0xFF007a7b) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_DIR_BAIXO);
					}else if(pixelAtual == 0xFF007a7c) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_ESQ_CIMA);
					}else if(pixelAtual == 0xFF007a7d) {
						tiles[xx + (yy * WIDTH)] = new WallTile(xx*16,yy*16,Tile.PAREDE_CANTO_ESQ_BAIXO);
					}
					
					else if(pixelAtual == 0xFFffbd4c) {
						Fruta fruta = new Fruta(xx*16,yy*16, 16,16,1,Entity.FRUTA);
						Game.entities.add(fruta);
						Game.frutasContagem++;
					}else if(pixelAtual == 0xFFffad1f) {
						Frutão frutão = new Frutão(xx*16,yy*16, 16,16,1,Entity.FRUTÃO);
						Game.entities.add(frutão);
						Game.frutãoContagem++;
					}
					
					else if(pixelAtual == 0xFF0026FF) {
						//Player
						Game.player.setX(xx*16);
						Game.player.setY(yy*16);
					}else if(pixelAtual == 0xFF00bf14) {
						Enemy enemy = new Enemy(xx*16,yy*16, 16,16,1,Entity.ENEMY01);
						Game.entities.add(enemy);
					}
					else if(pixelAtual == 0xFFd14200) {
						Enemy enemy = new Enemy(xx*16,yy*16, 16,16,1,Entity.ENEMY02);
						Game.entities.add(enemy);
					}
					else if(pixelAtual == 0xFFbf0079) {
						Enemy enemy = new Enemy(xx*16,yy*16, 16,16,1,Entity.ENEMY03);
						Game.entities.add(enemy);
					}
					
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static boolean isFree(int xnext,int ynext){
		
		int x1 = Math.floorDiv(xnext, TILE_SIZE);
		int y1 = Math.floorDiv(ynext, TILE_SIZE);
		int x2 = Math.floorDiv(xnext+TILE_SIZE-1, TILE_SIZE);
		int y2 = Math.floorDiv(ynext+TILE_SIZE-1, TILE_SIZE);
		
		return !(isWall(x1,y1) || isWall(x2,y1) || isWall(x1,y2) || isWall(x2,y2));
	}
	
	//Fora do mapa na horizontal vale o lado oposto (túnel); na vertical é parede.
	private static boolean isWall(int tx,int ty){
		if(ty < 0 || ty >= HEIGHT)
			return true;
		return tiles[Math.floorMod(tx, WIDTH) + (ty*WIDTH)] instanceof WallTile;
	}
	
	public void render(Graphics g){
		int xstart = Camera.x >> 4;
		int ystart = Camera.y >> 4;
		
		int xfinal = xstart + (Game.WIDTH >> 4);
		int yfinal = ystart + (Game.HEIGHT >> 4);
		
		for(int xx = xstart; xx <= xfinal; xx++) {
			for(int yy = ystart; yy <= yfinal; yy++) {
				if(xx < 0 || yy < 0 || xx >= WIDTH || yy >= HEIGHT)
					continue;
				Tile tile = tiles[xx + (yy*WIDTH)];
				tile.render(g);
			}
		}
	}
	
}
