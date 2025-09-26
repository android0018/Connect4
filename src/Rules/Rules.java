package Rules;

import Entities.Board;
import Entities.Color;

import java.util.Map;

public abstract class Rules {
    public abstract boolean checkWin(int row,int col,Board board, Color color);
    public abstract boolean validMove(Map<Integer,Integer> m,int col);
    public abstract void incrementRow(Map<Integer,Integer> m,int col);
}
