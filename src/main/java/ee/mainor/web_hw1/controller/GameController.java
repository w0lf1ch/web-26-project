package ee.mainor.web_hw1.controller;

import ee.mainor.web_hw1.service.GameService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/game")
    public String createGame() {
        return gameService.createGame();
    }

    @GetMapping("/game/{game_id}/guess/{number}")
    public String guess(
            @PathVariable("game_id") String gameId,
            @PathVariable int number
    ) {
        return gameService.guess(gameId, number);
    }
}
