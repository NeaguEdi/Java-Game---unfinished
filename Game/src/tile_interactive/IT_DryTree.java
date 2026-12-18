package tile_interactive;

import entity.Entity;
import main.GamePanel;

public class IT_DryTree extends InteractiveTile {

    public IT_DryTree(GamePanel gp, int col, int row) {
        super(gp, col, row);

        down1 = setup(
                "/tiles_interactive/drytree",
                gp.tileSize,
                gp.tileSize
        );

        destructible = true;
        tileLife = 3;
    }

    @Override
    public boolean isCorrectItem(Entity entity) {

        if (entity.currentWeapon == null) {
            return false;
        }

        return entity.currentWeapon.type == type_axe;
    }
}