package eseo.cpoo.jfx.echecpointexe.model.player;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import eseo.cpoo.jfx.echecpointexe.model.pieces.King;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private String nickname;

    private int elo;

    private League league;

    private int coins;

    private List<Article> articles;

    private List<APiece> pieces;

    private boolean isInCheck;

    public Player(String nickname) {
        this.nickname = nickname;
        this.elo = 0;
        this.league = League.BRONZE;
        this.coins = 0;
        this.articles = new ArrayList<Article>();
        this.pieces = new ArrayList<APiece>();
    }

    public Player(String nickname, int elo, League league, int coins, List<Article> articles) {
        this.nickname = nickname;
        this.elo = elo;
        this.league = league;
        this.coins = coins;
        this.articles = articles;
        this.pieces = new ArrayList<APiece>();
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

    public List<Article> getArticles() {
        return articles;
    }

    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }

    public List<APiece> getPieces() {
        return pieces;
    }

    public void setPieces(List<APiece> pieces) {
        this.pieces = pieces;
    }

    public void addArticle(Article article) {
        this.articles.add(article);
    }

    public void addPieces(APiece piece) {
        this.pieces.add(piece);
    }

    public boolean isInCheck() {
        return isInCheck;
    }

    public void setInCheck(boolean inCheck) {
        isInCheck = inCheck;
    }

    public King findKing() {
        for (APiece piece : pieces) {
            if (piece instanceof King) {
                return (King) piece;
            }
        }
        return null;
    }

}
