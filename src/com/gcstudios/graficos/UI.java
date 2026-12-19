package com.gcstudios.graficos;


import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import com.gcstudios.main.Game;

public class UI {

	public void render(Graphics g) {
		g.setColor(Color.white);
		g.setFont(new Font("Arial",Font.BOLD,25*Game.SCALE/2));
		g.drawString(""+(Game.frutasPonto+Game.frutãoPonto)*10, 35*Game.SCALE/2, 913*Game.SCALE/2);
		
		if(Game.estado == Game.Estado.DERROTA) {
			renderFimDeJogo(g, "GAME OVER", Color.red);
		}else if(Game.estado == Game.Estado.VITORIA) {
			renderFimDeJogo(g, "VOCÊ VENCEU!", Color.yellow);
		}
	}
	
	private void renderFimDeJogo(Graphics g, String titulo, Color cor) {
		g.setColor(new Color(0,0,0,180));
		g.fillRect(0, 0, Game.WIDTH*Game.SCALE, Game.HEIGHT*Game.SCALE);
		
		int meio = Game.HEIGHT*Game.SCALE/2;
		int pontos = (Game.frutasPonto+Game.frutãoPonto)*10;
		desenhaCentralizado(g, titulo, 35*Game.SCALE, cor, meio - 20*Game.SCALE);
		desenhaCentralizado(g, "Pontuação: "+pontos, 15*Game.SCALE, Color.white, meio + 10*Game.SCALE);
		desenhaCentralizado(g, "Pressione Enter para jogar de novo", 12*Game.SCALE, Color.white, meio + 35*Game.SCALE);
	}
	
	private void desenhaCentralizado(Graphics g, String texto, int tamanho, Color cor, int y) {
		g.setFont(new Font("Arial",Font.BOLD,tamanho));
		g.setColor(cor);
		int largura = g.getFontMetrics().stringWidth(texto);
		g.drawString(texto, (Game.WIDTH*Game.SCALE - largura)/2, y);
	}
	
}
