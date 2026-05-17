package models;

import lombok.Getter;
import lombok.Setter;
import strategies.BotPlayingStrategy;
import strategies.BotPlayingStrategyFactory;

@Getter
@Setter

public class Bot extends Player {
    private BotDifficultyLevel botDifficultyLevel;
    private BotPlayingStrategy botPlayingStrategy;

    public Bot(Symbol symbol, String name, Long id, BotDifficultyLevel botDifficultyLevel) {
        super(symbol,name,id,PlayerType.BOT);
        this.botDifficultyLevel=botDifficultyLevel;
        this.botPlayingStrategy= BotPlayingStrategyFactory.getBotPlayingStrategy(botDifficultyLevel);

    }

    public Move makeMove(Board board) {
        Move move=botPlayingStrategy.makeMove(board,this);
        return move;

    }
}
