import controllers.GameController;
import exceptions.BotCountMoreThanOneException;
import exceptions.DuplicateSymbolException;
import exceptions.PlayerCountMismatchException;
import models.*;
import strategies.ColWinningStrategy;
import strategies.DiagWinningStrategy;
import strategies.RowWinningStrategy;
import strategies.WinningStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class
Main {
    public static void main(String[] args) throws BotCountMoreThanOneException, DuplicateSymbolException, PlayerCountMismatchException {
        GameController gameController = new GameController();
        Scanner scn=new Scanner(System.in);
        //below everything is coming from the input by the user
        int dimension=3;

        List<Player> players=new ArrayList<>();
        players.add(new Player(new Symbol('X'),"Surya",1L, PlayerType.HUMAN));
        players.add(new Bot(new Symbol('O'),"Sharath",2L,BotDifficultyLevel.EASY));

        List<WinningStrategy> winningStrategies=new ArrayList<>();
        winningStrategies.add(new ColWinningStrategy());
        winningStrategies.add(new DiagWinningStrategy());
        winningStrategies.add(new RowWinningStrategy());

        //now my client needs to actually start the game as the 1st step
        Game game=gameController.startGame(players,dimension,winningStrategies);
        //once the game has started now im in some kind of a game loop that i have to start
        while(gameController.checkState(game)==GameState.IN_PROGRESS){
             gameController.printBoard(game);
             //as i dont have the undo button so thats why am doing below thing
            System.out.println("Does Anyone wants to undo? (y/n)");
            String undoAnswer=scn.next();
            if(undoAnswer.equals("y")){
                gameController.undo(game);
                continue;//i dont want the control to move forward below now because and it will again start from the 1st line printBoard line
            }
            gameController.makeMove(game);
        }
        System.out.println("Game is finished");
        GameState gameState=gameController.checkState(game);
        if(gameState==GameState.WIN){
            Player player=gameController.getWinner(game);
            System.out.println(player.getName()+" has won the game");
        }
        if(gameState==GameState.DRAW){
            System.out.println("Game has drawn");
        }
    }
}
