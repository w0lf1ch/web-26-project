package ee.mainor.web_hw1.service;

import ee.mainor.web_hw1.model.Game;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    private final Map<String, Game> games = new ConcurrentHashMap<>();
    private final Random random = new Random();

    public String createGame() {
        String gameId = UUID.randomUUID().toString();
        int number = random.nextInt(100) + 1;

        Game game = new Game(gameId, number);
        games.put(gameId, game);

        return gameId;
    }

    public String guess(String gameId, int number) {
        Game game = games.get(gameId);

        if (game == null) {
            return "Game not found";
        }

        int attempts = game.increaseAttempts();

        if (game.getNumber() < number) {
            return "Nr is smaller";
        }

        if (game.getNumber() > number) {
            return "Nr is bigger";
        }

        return "Correct, it took you " + attempts + " times";
    }
}
