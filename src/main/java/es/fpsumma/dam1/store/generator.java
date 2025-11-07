package es.fpsumma.dam1.store;

import es.fpsumma.dam1.coord.Position;
import es.fpsumma.dam1.coord.PositionGenerator;
import es.fpsumma.dam1.game.BoardItem;
import es.fpsumma.dam1.game.Free;
import es.fpsumma.dam1.game.Wall;

import java.nio.file.Path;
import java.util.Arrays;

public class generator {
    static final int ROWS = 8;
    static final int COLS = 20;

    static String BASE_DIR ="./src/main/resources/challenges";

    public static void main(String[] args) throws Exception {

        BoardItem[][] items = new BoardItem[ROWS][COLS];
        for(int i = 0; i < ROWS; i++) {
            for(int j = 0; j < COLS; j++) {
                items[i][j]=new Free();
            }
        }
        int counter=1;
        for (int i = 0; i < 40; i++) {
            for (int j = 0; j < 2; j++) {
                Position[] walls = PositionGenerator.randomKPositions(ROWS, COLS, i);
                Arrays.stream(walls).forEach(position -> {
                    items[position.row()][position.col()] = new Wall();
                });
                ;
                Store.saveList(Path.of(BASE_DIR +"/challenge_"+counter+".json"),items);
                counter++;
            }
        }

    }
}
