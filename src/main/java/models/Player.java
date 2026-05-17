package models;

import lombok.Getter;
import lombok.Setter;

import java.util.Scanner;

@Getter
@Setter
public class Player {
    private Symbol symbol;
    private String name;
    private Long id;
    private PlayerType playerType;
    private Scanner scanner;

    public Player(Symbol symbol, String name,Long id, PlayerType playerType) {
        this.symbol=symbol;
        this.name=name;
        this.id = id;
        this.playerType=playerType;
        this.scanner=new Scanner(System.in);

    }

    public Move makeMove(Board board) {
        System.out.println("Please give the row where you want to make a move (0 based index)");
        int row =scanner.nextInt();

        System.out.println("Please give the column where you want to make a move (0 based index)");
        int col=scanner.nextInt();

        return new Move(new Cell(row,col),this);

    }
}
