package es.fpsumma.dam1.game;

import es.fpsumma.dam1.bot.Bot;
import es.fpsumma.dam1.coord.Position;

import java.util.*;

public class Game {
    private BoardItem[][] board;

    private Map<Integer,Map<Integer,Map<Movement,Boolean>>> movementsDone;

    public boolean movimientoPosible(int row, int col) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        return board[row][col].isFree();
    }

    public Game(BoardItem[][] board, Bot bot) {
        this.board=board;
        this.board[0][0]=bot;
        this.movementsDone=new HashMap<>();
    }

    private void set(int row, int col, BoardItem item) {
        board[row][col] = item;
    }

    public Position doMovement(BoardItem bot, Position position, Movement movement) {
        set(position.row(), position.col(), new Free());
        putCell(position.row(),position.col(),movement);
        Position newPosition = switch (movement) {
            case RIGHT -> new Position(position.row(), position.col() + 1);
            case LEFT -> new Position(position.row(), position.col() - 1);
            case UP -> new Position(position.row() - 1, position.col());
            case DOWN -> new Position(position.row() + 1, position.col());
            default -> new Position(position.row(), position.col());
        };
        if (position.row()== newPosition.row() && position.col()==newPosition.col()){
            System.out.println("Estas bloquead@!!!");
            System.exit(1);
        }
        set(newPosition.row(), newPosition.col(), bot);

        return newPosition;
    }

    public int cols(){
        return this.board[0].length;
    }

    public int rows(){
        return this.board.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" ");
        for(int j = 0; j < cols(); j++) {
            sb.append("----");
        }
        sb.append("-");
        sb.append("\n");
        for (int i = 0; i < rows(); i++) {
            for(int j = 0; j < cols(); j++) {
                sb.append(" | "+ board[i][j].symbol());
            }
            sb.append(" | \n ");
            for(int j = 0; j < cols(); j++) {
                sb.append("----");
            }
            sb.append("-");
            sb.append("\n");
        }
        return sb.toString();
    }


    /** Marca a true el movement en (row, col). Crea mapas intermedios si no existen. */
    private void putCell(int row, int col, Movement movement) {
        movementsDone
                .computeIfAbsent(row, r -> new LinkedHashMap<>())
                .computeIfAbsent(col, c -> new EnumMap<>(Movement.class))
                .put(movement, Boolean.TRUE);
    }


    public Movement[] movimientosPendientes(int row, int col) {
        List<Movement> movements = new ArrayList<>(List.of(Movement.RIGHT, Movement.LEFT, Movement.UP, Movement.DOWN));
        List<Movement> remainingMovements = new ArrayList<>();
        for(Movement movement : movements) {
            if (!movimientoRealizado(row,col,movement)){
                remainingMovements.add(movement);
            }
        }
        return remainingMovements.stream().toArray(Movement[]::new);
    }

    public boolean movimientoRealizado(int row, int col, Movement movement) {
        if (movement == null || movementsDone == null) return false;
        return Boolean.TRUE.equals(
                Optional.ofNullable(movementsDone.get(row))
                        .map(m -> m.get(col))
                        .map(c -> c.get(movement))
                        .orElse(false)
        );
    }
}
