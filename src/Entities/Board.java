package Entities;

public class Board {
    Cell[][] board;
    int n;
    int m;
    public Board(int row, int col) {
        board = new Cell[row][col];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                board[i][j]=new Cell();
            }
        }
        n=row;
        m=col;
    }
    public void setCell(int row, int col, Cell cell){
        board[row][col]=cell;
        return;
    }
    public Cell getCell(int row, int col){
        return board[row][col];
    }
    public int getN() {
        return n;
    }
    public int getM() {
        return m;
    }

}
