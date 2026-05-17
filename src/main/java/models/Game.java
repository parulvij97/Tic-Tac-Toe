package models;

import exceptions.BotCountMoreThanOneException;
import exceptions.DuplicateSymbolException;
import exceptions.PlayerCountMismatchException;
import lombok.Getter;
import lombok.Setter;
import strategies.WinningStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@Getter
@Setter

public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> moves;
    private Player winner;
    private GameState gameState;
    private int nextMovePlayerIndex;
    private List<WinningStrategy> winningStrategies;

    private Game(List<Player> players, int dimensions, List<WinningStrategy> winningStrategies) {
        this.players = players;
        this.winningStrategies = winningStrategies;
        this.board=new Board(dimensions);
        this.moves=new ArrayList<>();
        this.gameState=GameState.IN_PROGRESS;
        this.nextMovePlayerIndex=0;//this is already the default value so u write it or not still this is 0 as its 0 based index
    }
    public static Builder builder(){
        return new Builder();

    }

    public void makeMove(){
       Player currentMovePlayer=players.get(nextMovePlayerIndex);

       System.out.println("It is "+ currentMovePlayer.getName()+ " turn. Please make your move");

       Move move=currentMovePlayer.makeMove(board);

       if(validateMove(move)==false){
           System.out.println("Invalid move");
           return;
       }
       int row= move.getCell().getRow();
       int col=move.getCell().getCol();
       Cell cellToUpdate=board.getBoard().get(row).get(col);
       cellToUpdate.setCellState(CellState.FILLED);
       cellToUpdate.setPlayer(currentMovePlayer);
       Move finalMove=new Move(cellToUpdate,currentMovePlayer);
       moves.add(finalMove);
       nextMovePlayerIndex=(nextMovePlayerIndex+1)%players.size();
       if(checkWinner(finalMove)){
           winner=currentMovePlayer;
           gameState=GameState.WIN;
       }
       else if(moves.size()==board.getSize()*board.getSize()){
           gameState=GameState.DRAW;
       }

    }

    private boolean checkWinner(Move move){
        for(WinningStrategy winningStrategy:winningStrategies){
            if(winningStrategy.checkWinner(move,board)){
                return true;
            }}
            return false;
    }

    public void undo(){//this is a global undo button anyone can do undo
        if(moves.size()==0){
            System.out.println("There is no move to undo");
            return;
        }
        Move move=moves.get(moves.size()-1);//take/pick the latest move first from the moves list
        moves.remove(move);
        Cell cell=move.getCell();//by adding the finalMove to the moves list gives us the advantage that we dont have to do board.get(row).get(col) as we already have the cell now on which we made the move
        cell.setCellState(CellState.EMPTY);
        cell.setPlayer(null);
        nextMovePlayerIndex=nextMovePlayerIndex-1;
        nextMovePlayerIndex=(nextMovePlayerIndex+players.size())%players.size();
        for(WinningStrategy winningStrategy:winningStrategies){
            winningStrategy.handleUndo(move,board);
        }
    }

    public void printBoard(){
        board.printBoard();// if time is less then you can also write the logic here itself rather than in the board class
    }

    private boolean validateMove(Move move){
        int row=move.getCell().getRow();
        int col=move.getCell().getCol();

        if(row >=board.getSize()){
            return false;
        }
        if(col >=board.getSize()){
            return false;
        }

        if(board.getBoard().get(row).get(col).getCellState()==CellState.EMPTY){
            return true;
        }
        return false;
    }

    public static class Builder{
        private List<Player> players;
        private List<WinningStrategy> winningStrategies;
        private int size;
        private Builder(){
            this.players=new ArrayList<>();
            this.winningStrategies=new ArrayList<>();
        }
        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }
        public Builder setWinningStrategies(List<WinningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        public Builder addWinningStrategy(WinningStrategy winningStrategy){
            this.winningStrategies.add(winningStrategy);
            return this;
        }

        public void validatePlayersCount() throws PlayerCountMismatchException {
            if(players.size()!=size-1)
                throw new PlayerCountMismatchException();

        }

        public void validateUniqueSymbolForPlayer() throws DuplicateSymbolException {
            HashMap<Character,Integer> hm=new HashMap<>();
            for(Player p:players){
                char symbol=p.getSymbol().getAchar();
                hm.put(symbol,hm.getOrDefault(symbol,0)+1);
                if(hm.get(symbol)>1){
                    throw new DuplicateSymbolException();
                }
            }

        }

        public void validateBotCount() throws BotCountMoreThanOneException{
            int botCount=0;
            for(Player p:players){
                if(p.getPlayerType()==PlayerType.BOT){
                    botCount++;
                }
            }
            if(botCount>1){
                throw new BotCountMoreThanOneException();
            }

        }
        public void validation() throws DuplicateSymbolException, PlayerCountMismatchException, BotCountMoreThanOneException{
            validateBotCount();
            validateUniqueSymbolForPlayer();
            validatePlayersCount();

        }


        //can do this instead of setPlayers(passing whole list at once)
        public Builder addPlayer(Player player){
            this.players.add(player);
            return this;
        }
        public Builder setSize(int size) {
            this.size = size;
            return this;
        }

        public Game build() throws DuplicateSymbolException, PlayerCountMismatchException, BotCountMoreThanOneException{
            validation();
            return new Game(players,size,winningStrategies);

        }

    }
}
