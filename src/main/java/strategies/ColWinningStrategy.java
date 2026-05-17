package strategies;

import models.Board;
import models.Cell;
import models.Move;
import models.Symbol;

import java.util.HashMap;
import java.util.Map;

public class ColWinningStrategy implements WinningStrategy {

    private Map<Integer, Map<Symbol,Integer>> hm=new HashMap<>();

    @Override
    public boolean checkWinner(Move move, Board board) {
        Cell cell=move.getCell();
        int col=cell.getCol();
        Symbol symbol=move.getPlayer().getSymbol();
        if(!hm.containsKey(col)) {
            hm.put(col, new HashMap<>());
        }
        Map<Symbol,Integer> count=hm.get(col);
        count.put(symbol,count.getOrDefault(symbol,0)+1);
        if(count.get(symbol)==board.getSize()) {
            return true;
        }
        return false;
    }

    @Override
    public void handleUndo(Move move, Board board) {
        int col=move.getCell().getCol();
        Symbol symbol=move.getPlayer().getSymbol();
        Map<Symbol,Integer> count=hm.get(col);
        count.put(symbol,count.get(symbol)-1);
    }
}
