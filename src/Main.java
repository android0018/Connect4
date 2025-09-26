import Entities.Color;
import Entities.Game;
import Entities.Player;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Map<Integer,Integer> track = new HashMap<Integer,Integer>();
        Deque<Player> players = new ArrayDeque<>();
        Player player1= new Player(1,"Akshat", Color.WHITE);
        Player player2= new Player(2,"Kritin", Color.BLACK);
        players.add(player1);
        players.add(player2);
        for(int i=0;i<7;i++){
            track.put(i,0);
        }
        Game game= Game.getInstance(players,track);
        game.play();
    }
}