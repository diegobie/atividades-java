package com.gpjecc.blogspot.chuvagame;

import java.util.Iterator;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class SimpleGame extends ApplicationAdapter {
	private Ship ship;
	private Bubble bubble;
	private Array<idraw> desenhaveis;
	private Array<Enemy> enemyRectangles;


	// Construção da cena
	private Texture fundo;
	private Music spaceMusic;
	private SpriteBatch batch;
	private OrthographicCamera camera;

	private long lastDropTime;

	private int vidas = 3;
	private int pontos = 0;

	private BitmapFont font;

	@Override
	public void create() {

		// Texture.setEnforcePotImages(false);

		/** Configura Tela */		
		desenhaveis = new Array<idraw>();
		font = new BitmapFont();
		font.setColor(Color.LIGHT_GRAY);

		fundo = new Texture(Gdx.files.internal("assets/space.png"));

		// carrega "música" de fundo

		spaceMusic = Gdx.audio.newMusic(Gdx.files.internal("assets/space.mp3"));

		// inicia a reprodução da música de fundo imediatamente
		spaceMusic.setLooping(true);
		spaceMusic.play();

		// cria a câmera e o SpriteBatch
		camera = new OrthographicCamera();
		camera.setToOrtho(false, 800, 480);
		batch = new SpriteBatch();



		/** Configura ship -> player */
		ship = new Ship();
		bubble = new Bubble();
		desenhaveis.add(ship);
		desenhaveis.add(bubble);
		
		// cria um Rectangle para representar logicamente o player



		
		/** Configura inimigos */
		// enemyImage = new Texture(Gdx.files.internal("assets/enemy.png"));
		// cria o array de inimigos e gera o primeiro inimigo
		enemyRectangles = new Array<Enemy>();
		lastDropTime = TimeUtils.nanoTime();
		Enemy.spawnShip(enemyRectangles);

	}


	@Override
	public void render() {
		if (vidas > 0) {
			// chama o método que renderiza a tela do jogo

			/*
			 * limpa a tela com uma cor azul escura. Os argumentos de glClearColor são os
			 * componentes vermelho, verde, azul e alfa no intervalo [0,1] da cor que será
			 * usada para limpar a tela.
			 */
			Gdx.gl.glClearColor(0, 0, 0, 1);
			Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

			// pede para a câmera atualizar suas matrizes.
			camera.update();

			// pede para o SpriteBatch renderizar no
			// sistema de coordenadas especificado pela câmera.
			batch.setProjectionMatrix(camera.combined);

			// começa um novo batch e desenha o player e todos os inimigos			
			
			batch.begin();
			// desenha ocupando toda a tela
			batch.draw(fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

			// ship.draw(batch);
			// bubble.draw(batch);


			for (Enemy rectInimigo : enemyRectangles) {
				rectInimigo.draw(batch);
				//batch.draw(enemyImage, rectInimigo.x, rectInimigo.y, rectInimigo.width, rectInimigo.height);
			}
			for (idraw idraw : desenhaveis) {
				idraw.draw(batch);
			}

		

			font.draw(batch, "Vidas = " + vidas, 680, 470);
			font.draw(batch, "Pontos = " + pontos, 680, 450);

			batch.end();

			// processa a entrada do usuário e atualiza a posição do ship ( player )
			ship.atualizaShip(camera);
			//pegaEntradaShip();

			// verifica se precisamos criar um novo inimigo e
			// define uma nova velocidade aleatória para a bolha
			if (TimeUtils.nanoTime() - lastDropTime > 1000000000) {
				Enemy.spawnShip(enemyRectangles);
				bubble.setBVx(MathUtils.random(-200, 200));
				bubble.setBVy(MathUtils.random(-200, 200));
				//bubbleVelocity.y = MathUtils.random(-200, 200);
			}

			// move os inimigos, remove os que estão abaixo da borda inferior
			// da tela ou que atingem o player. No último caso tocamos
			// um efeito sonoro também.
			Iterator<Enemy> iter = enemyRectangles.iterator();
			while (iter.hasNext()) {
				Enemy rectInimigo = iter.next();
				rectInimigo.setRectY((200 * Gdx.graphics.getDeltaTime()) - rectInimigo.getRectY());
				if (rectInimigo.getRectY() + 64 < 0) {
					iter.remove();
				}
				if (rectInimigo.getRectangle().overlaps(ship.getRectangle())) {
					//explosionSound.play();
					ship.playSound();
					vidas--;
					iter.remove();
				}

			}


			//Move e atualiza a bolha.
			bubble.atualiza(ship, pontos, vidas);

		} // fim do if (vidas > 0)
		else {
			fimDoJogo();
		}

	}

	private void fimDoJogo() {
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		GlyphLayout layout = new GlyphLayout(font, "Fim do Jogo!");

		float x = (Gdx.graphics.getWidth() - layout.width) / 2;
		float y = (Gdx.graphics.getHeight() + layout.height) / 2;

		batch.begin();
		// desenha ocupando toda a tela
		batch.draw(fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

		font.draw(batch, layout, x, y);

		batch.end();

	}

	
	public void remover(GameObject objeto){
		// if(objeto instanceof Ship){
		// 	Ship ship = (Ship) objeto;
		// 	ship.dispose();
		// }
		// if(objeto instanceof Enemy){
		// 	Enemy enemy = (Enemy) objeto;
		// 	enemy.dispose();
		// }
		// if(objeto instanceof Bubble){
		// 	Bubble bubble = (Bubble) objeto;
		// 	bubble.dispose();
		// }
		objeto.dispose();
	}

	@Override
	public void dispose() {
		// libera todos os recursos nativos
		for (idraw idraw : desenhaveis) {
			if (idraw instanceof Ship) {
				Ship ship = (Ship) idraw;
				remover(ship);
			}
			if(idraw instanceof Enemy){
				Enemy enemy = (Enemy) idraw;
				remover(enemy);
			}
			if(idraw instanceof Bubble){
				Bubble bubble = (Bubble) idraw;
				remover(bubble);
			}
			//remover(idraw);
		}
		font.dispose();
		spaceMusic.dispose();
		fundo.dispose();
		batch.dispose();

		System.out.println("Fim do Jogo!");
	}
}