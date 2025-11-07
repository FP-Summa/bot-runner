package es.fpsumma.dam1;


import es.fpsumma.dam1.bot.Bot;
import es.fpsumma.dam1.coord.Position;
import es.fpsumma.dam1.game.*;
import es.fpsumma.dam1.store.Store;


import java.nio.file.Path;
import java.util.Arrays;

public class App {

    public static void main(String[] args) {
        Game game;
        Bot bot = new Bot();
        try {
            BoardItem[][] board = Store.load(Path.of("./src/main/resources/challenges/challenge_1.json"));
            game = new Game(board, bot);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        run(game, bot);
    }

    public static void run(Game game, Bot bot) {
        Position[] positions = new Position[]{
                new Position(0, 0)
        };
        Position position = null;
        while (true) {
            if (position == null) {
                position = new Position(0, 0);
            }
            Movement movement = bot.next(game, position);
            position = game.doMovement(bot,position,movement);
            System.out.println(game);
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (position.row() == game.rows() - 1 && position.col() == game.cols() - 1) {
                break;
            }
            positions = Arrays.copyOfRange(positions, 0, positions.length + 1);
            positions[positions.length - 1] = position;
            System.out.println(positions.length);
        }
    }
}
