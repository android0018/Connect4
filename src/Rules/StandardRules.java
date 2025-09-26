package Rules;

import Entities.Board;
import Entities.Color;

import java.util.Map;

public class StandardRules extends Rules {

    public boolean isvalid(int r,int c,int n,int m){
        if(r<0||c<0||r>=n||c>=m){
            return false;
        }
        return true;
    }
    @Override
    public boolean checkWin(int row,int col,Board board, Color color){
        Color currentColor = board.getCell(row,col).getCoin().getColor();
        int n=board.getN();
        int m=board.getM();
        if(isvalid(row,col,n,m) && isvalid(row-1,col,n,m) && isvalid(row-2,col,n,m) && isvalid(row-3,col,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row-i,col).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row-i,col).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row,col-1,n,m) && isvalid(row,col-2,n,m) && isvalid(row,col-3,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row,col-i).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row,col-i).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row+1,col,n,m) && isvalid(row+2,col,n,m) && isvalid(row+3,col,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row+i,col).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row+i,col).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row,col+1,n,m) && isvalid(row,col+2,n,m) && isvalid(row,col+3,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row,col+i).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row,col+i).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row-1,col-1,n,m) && isvalid(row-2,col-2,n,m) && isvalid(row-3,col-3,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row-i,col-i).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row-i,col-i).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row+1,col+1,n,m) && isvalid(row+2,col+2,n,m) && isvalid(row+3,col+3,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row+i,col+i).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row+i,col+i).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row+1,col-1,n,m) && isvalid(row+2,col-2,n,m) && isvalid(row+3,col-3,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row+i,col-i).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row+i,col-i).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        if(isvalid(row,col,n,m) && isvalid(row-1,col+1,n,m) && isvalid(row-2,col+2,n,m) && isvalid(row-3,col+3,n,m)){
            boolean check=true;
            for(int i=0;i<4;i++){
                if(board.getCell(row-i,col+i).getCoin()==null){
                    check=false;
                    break;
                }
                if(!board.getCell(row-i,col+i).getCoin().getColor().equals(currentColor)){
                    check=false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean validMove(Map<Integer,Integer> m,int col){
        if(m.get(col)<6){
            return true;
        }
        return false;
    }
    @Override
    public void incrementRow(Map<Integer,Integer> m, int col){
        m.put(col,m.get(col)+1);
        return;
    }
}
