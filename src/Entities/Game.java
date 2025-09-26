package Entities;

import Rules.Rules;
import Rules.StandardRules;
import java.util.*;

public class Game {
    Deque<Player> players = new ArrayDeque<>();
    Map<Integer,Integer> track=new HashMap<>();
    private static Game instance=null;
    Board board= new Board(6,7);
    GameState gameState= GameState.RUNNING;
    int totalMoves=0;
    Rules rules= new StandardRules();
    private Game(Deque<Player> players, Map<Integer,Integer> track){
        this.players = players;
        this.track = track;
    }
    public static Game getInstance(Deque<Player> players, Map<Integer,Integer> track){
        if(instance==null){
            instance = new Game(players, track);
        }
        return instance;
    }
    public void play(){
        Scanner scanner=new Scanner(System.in);
        while(gameState==GameState.RUNNING && totalMoves<42){
            Player currentPlayer=players.peekFirst();
            Color currentColor=currentPlayer.getColor();
            System.out.println("Enter col to insert : "+ currentPlayer.playerName);
            int col=scanner.nextInt();
            if(rules.validMove(track,col)){
                Coin coin = new Coin(currentColor);
                board.getCell(track.get(col),col).setCoin(coin);
                totalMoves++;
                if(rules.checkWin(track.get(col),col,board,currentColor)){
                    if(currentPlayer.getColor()==Color.WHITE){
                        gameState=GameState.WHITEWON;
                    }
                    else{
                        gameState=GameState.BLACKWON;
                    }
                }
                rules.incrementRow(track,col);
                players.removeFirst();
                players.addLast(currentPlayer);
            }
            else{
                System.out.println("Invalid move");
                continue;
            }
        }
        if(gameState==GameState.RUNNING){
            System.out.println("Game is a draw");
        }
        else if(gameState==GameState.WHITEWON){
            System.out.println("white won the game");
        }
        else{
            System.out.println("black won the game");
        }
    }
}




