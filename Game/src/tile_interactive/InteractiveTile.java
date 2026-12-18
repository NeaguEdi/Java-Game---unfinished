package tile_interactive;

import entity.Entity;
import main.GamePanel;

public class InteractiveTile extends Entity {

    public boolean destructible = false;
    public int tileLife = 1;

    public InteractiveTile(GamePanel gp, int col, int row) {
        super(gp);

        worldX = gp.tileSize * col;
        worldY = gp.tileSize * row;

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = gp.tileSize;
        solidArea.height = gp.tileSize;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }

    @Override
    public void update() {

        if (invincible) {

            invincibleCounter++;

            if (invincibleCounter > 40) {

                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    public boolean isCorrectItem(Entity entity) {
        return false;
    }

    public InteractiveTile getDestroyForm() {
        return null;
    }
}