package Entities;

public class Player {
    int playerId;
    String playerName;
    Color color;

    public Player(int playerId, String playerName, Color color) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.color = color;
    }
    public int getPlayerId() {
        return playerId;
    }
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public Color getColor() {
        return color;
    }
    public void setColor(Color color) {
        this.color = color;
    }
}
