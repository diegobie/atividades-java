package game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

public class Gota extends Movel implements java.io.Serializable {
    public Gota() {
        // 
    }
    public Gota(String imagePath, String soundPath, Rectangle rectangle) {
        super(imagePath, soundPath, rectangle);
        getRectangle().width = 64;
        getRectangle().height = 64;
    }
    public void setTexture(Texture tex) {
        this.image = tex; // Certifique-se que 'image' em Movel seja protected ou tenha esse nome
    }
    public void setRectangle(Rectangle rect) {
        this.rectangle = rect;
    }
    
        
    @Override
    public void moveX(float deltaTime) {        
        super.moveX(deltaTime);
    }

    @Override
    public void moveY(float deltaTime) {        
        super.moveY(deltaTime);
    }

    public boolean saiuDaTela() {
        return getRectangle().y + 64 < 0;
    }
    
    

}
