package game;

import java.util.Iterator;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
//import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
//import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class SimpleGame extends ApplicationAdapter {
	// private Texture dropImage;
	// private Texture bucketImage;
	static Texture image;
	Balde balde;
	Gota gota;
	// private Sound dropSound;
	static Sound sound;
	private Music rainMusic;
	private SpriteBatch batch;
	private OrthographicCamera camera;
	// private Rectangle bucket;
	private Array<Gota> gotas;
	private long lastDropTime;

	private BitmapFont font;
	int pontuacao = 0;

	@Override
	public void create() {

		font = new BitmapFont(); // usar a fonte Arial padrão do libGDX

		image = new Texture("assets/bucket.png");
		Rectangle rectangle = new Rectangle();
		rectangle.x = 800 / 2 - 64 / 2; // centralizar o balde horizontalmente
		rectangle.y = 20; // canto inferior esquerdo do balde a 20 pixels acima da borda inferior da tela
		rectangle.width = 64;
		rectangle.height = 64;
		balde = new Balde(image, null, rectangle);
		
		sound =  Gdx.audio.newSound(Gdx.files.internal("assets/drop.wav"));

		// bucketImage = new Texture(Gdx.files.internal("assets/bucket.png"));

		// carregar as imagens da gota e do balde, cada uma com 64x64 pixels
		// dropImage = new Texture((Gdx.files.internal("assets/droplet.png")));
		// carregar o efeito sonoro da gota e a música de fundo da "chuva"
		// dropSound = Gdx.audio.newSound(Gdx.files.internal("assets/drop.wav"));
		// Gota gota = new Gota("assets/droplet.png", "assets/drop.wav", new
		// Rectangle(0,0,64,64));

		rainMusic = Gdx.audio.newMusic(Gdx.files.internal("assets/rain.mp3"));

		// iniciar a reprodução da música de fundo imediatamente
		rainMusic.setLooping(true);
		rainMusic.play();

		// criar a câmera e o SpriteBatch
		camera = new OrthographicCamera();
		camera.setToOrtho(false, 800, 480);
		batch = new SpriteBatch();

		// criar um retângulo para representar logicamente o balde

		// criar o array de gotas de chuva e gerar a primeira gota
		gotas = new Array<Gota>();
		spawnRaindrop();
	}

	@Override
	public void render() {
		// limpar a tela com uma cor azul escura. Os
		// argumentos para limpar são os componentes vermelho, verde,
		// azul e alfa na faixa [0,1] da cor que será usada para limpar a tela.
		// ScreenUtils.clear(0, 0, 0.2f, 1);
		Gdx.gl.glClearColor(0, 0.3f, 0.2f, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		// dizer à câmera para atualizar suas matrizes.
		camera.update();

		// dizer ao SpriteBatch para renderizar no
		// sistema de coordenadas especificado pela câmera.
		batch.setProjectionMatrix(camera.combined);

		// iniciar um novo lote e desenhar o balde e
		// todas as gotas
		//salvando com f5
        if (Gdx.input.isKeyPressed(Input.Keys.F5)) {
            try {
                java.io.FileOutputStream fileOut = new java.io.FileOutputStream("save.bin");
                java.io.ObjectOutputStream out = new java.io.ObjectOutputStream(fileOut);
            
                out.writeObject(balde);
                
                out.writeInt(gotas.size);
                for(Gota g : gotas) {
                    out.writeObject(g);
                }
                out.writeInt(pontuacao);
                
                out.close();
                fileOut.close();
                System.out.println("Jogo salvo em save.bin");
            } catch (java.io.IOException i) {
                i.printStackTrace();
            }
        }

        //carregando com f9
        if (Gdx.input.isKeyPressed(Input.Keys.F9)) {
			try (java.io.ObjectInputStream in = new java.io.ObjectInputStream(new java.io.FileInputStream("save.bin"))) {
				
				balde = (Balde) in.readObject();
				balde.setTexture(image); 
				balde.setSound(sound); 

				int qtd = in.readInt();
				gotas.clear();
				for (int i = 0; i < qtd; i++) {
					Gota g = (Gota) in.readObject();
					
					// Aqui está o segredo: Reatribuir os recursos estáticos
					// Use as mesmas variáveis que você usou no spawnRaindrop() original
					g.setTexture(new Texture("assets/droplet.png")); 
					g.setSound(sound); // 'sound' é o seu static Sound
					
					gotas.add(g);
				}

				// 3. Restaurar Pontuação
				pontuacao = in.readInt();
				
				System.out.println("Jogo carregado com sucesso!");
			} catch (Exception e) {
				System.err.println("ERRO CRÍTICO: Delete o arquivo save.bin e tente salvar (F5) novamente.");
				e.printStackTrace();
			}
		}


		batch.begin();
		// batch.draw(bucketImage, bucket.x, bucket.y);
		balde.draw(batch);
		for (Gota gota : gotas) {
			gota.draw(batch);
		}
		font.draw(batch, "Pontuacao: " + pontuacao, 700, 460);
		batch.end();

		// processar a entrada do usuário
		if (Gdx.input.isTouched()) {
			Vector3 touchPos = new Vector3();
			touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
			camera.unproject(touchPos);
			balde.getRectangle().x = touchPos.x - 64 / 2;
		}
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			balde.moveX(-1 * Gdx.graphics.getDeltaTime());
			// bucket.x -= 200 * Gdx.graphics.getDeltaTime();
		}
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			// bucket.x += 200 * Gdx.graphics.getDeltaTime();
			balde.moveX(1 * Gdx.graphics.getDeltaTime());
		}

		// garantir que o balde permaneça dentro dos limites da tela
		// { o balde faz isso }
		/*
		 * if (bucket.x < 0)
		 * bucket.x = 0;
		 * if (bucket.x > 800 - 64)
		 * bucket.x = 800 - 64;
		 */
		// verificar se precisamos criar uma nova gota de chuva
		if (TimeUtils.nanoTime() - lastDropTime > 1000000000)
			spawnRaindrop();

		// mover as gotas de chuva, remover qualquer uma que esteja abaixo da borda
		// inferior
		// da tela ou que atinja o balde. No último caso, também reproduzimos
		// um efeito sonoro.
		for (Iterator<Gota> iter = gotas.iterator(); iter.hasNext();) {
			Gota gota = iter.next();

			gota.moveY(-1 * Gdx.graphics.getDeltaTime());

			// O teste para retirar a gota vai para a gota.
			if (gota.saiuDaTela() == true) {
				iter.remove();
				pontuacao--;
			}
			if (gota.colidiuCom(balde)) {
				gota.playSound();
				iter.remove();
				pontuacao++;
			}
		}
	}
	

	@Override
	public void dispose() {
		// liberar todos os recursos nativos
		balde.dispose();
		for (Gota gota : gotas) {
			gota.dispose();
		}
		// dropImage.dispose();
		// bucketImage.dispose();
		// dropSound.dispose();
		rainMusic.dispose();
		batch.dispose();
	}

	private void spawnRaindrop() {
		Rectangle raindrop = new Rectangle();
		raindrop.x = MathUtils.random(0, 800 - 64);
		raindrop.y = 480;
		raindrop.width = 64;
		raindrop.height = 64;
		gotas.add(new Gota("assets/droplet.png", "assets/drop.wav", raindrop));
		lastDropTime = TimeUtils.nanoTime();
	}

}