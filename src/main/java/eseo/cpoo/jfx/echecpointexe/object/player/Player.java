package eseo.cpoo.jfx.echecpointexe.object.player;

public class Player {

    private String nickname;

    private int elo;

    private League league;

    private int coins;

    public Player(String nickname) {
        this.nickname = nickname;
        this.elo = 0;
        this.league = League.BRONZE;
        this.coins = 0;
    }

    public Player(String nickname, int elo, League league, int coins) {
        this.nickname = nickname;
        this.elo = elo;
        this.league = league;
        this.coins = coins;

    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public int getElo() {
        return elo;
    }

    public void setElo(int elo) {
        this.elo = elo;
    }

    public League getLeague() {
        return league;
    }

    public void setLeague(League league) {
        this.league = league;
    }

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }
}
