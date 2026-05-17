package strategies;

import models.*;

import java.util.List;

public class EasyBotPlayingStrategy implements BotPlayingStrategy {
    @Override
    public Move makeMove(Board board, Player player) {
        for(List<Cell> row:board.getBoard()){//we are starting from the top left corner of 1st row
            for(Cell cell:row){//and we will check if the cell is empty or not
                if(cell.getCellState()== CellState.EMPTY){
                    return new Move(cell,player);//i already have the cell object here
                }
            }
        }
        return null;
    }
}
