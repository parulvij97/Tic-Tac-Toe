package strategies;

import models.Board;
import models.Move;
import models.Symbol;

import java.util.HashMap;

public class DiagWinningStrategy implements WinningStrategy {// we can have sub package or create another package winning strategy and then can have all these 3 types of winning strategies under that for now its fine
    private HashMap<Symbol,Integer> leftDiag=new HashMap<>();
    private HashMap<Symbol,Integer> rightDiag=new HashMap<>();

    @Override
    public boolean checkWinner(Move move, Board board) {
        Symbol symbol=move.getPlayer().getSymbol();
        int row=move.getCell().getRow();
        int col=move.getCell().getCol();
        if(row==col)
            leftDiag.put(symbol,leftDiag.getOrDefault(symbol,0)+1);
        if(row+col==board.getSize()-1)
            rightDiag.put(symbol,rightDiag.getOrDefault(symbol,0)+1);
        if(leftDiag.getOrDefault(symbol,0)== board.getSize() || rightDiag.getOrDefault(symbol,0)== board.getSize())
            return true;
        return false;
    }

    @Override
    public void handleUndo(Move move, Board board) {
        int row=move.getCell().getRow();
        int col=move.getCell().getCol();
        Symbol symbol=move.getPlayer().getSymbol();
        if(row==col)
            leftDiag.put(symbol,leftDiag.get(symbol)-1);
        if(row+col==board.getSize()-1)
            rightDiag.put(symbol,leftDiag.get(symbol)-1);
    }
}
