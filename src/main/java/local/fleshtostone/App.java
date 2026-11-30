package local.fleshtostone;

import local.fleshtostone.schema.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class App {
    public static final String DEFAULT_STORY_NAME = "Flesh to Stone";

    public static void main(String[] args) {
        DecisionRepository repo = new DecisionRepository();
        OutputManager output = new OutputManager();
        GameState state = new GameState();

        Map<String, LocalStory> stories = repo.getLocalStories();
        LocalStory story = stories.get(DEFAULT_STORY_NAME);

        if (args.length > 0 && args[0].equals("override")) {
            List<LocalStory> values = new ArrayList<>(stories.values());
            List<String> choices = values.stream().map(s -> s.name() + "\n\t" + s.desc()).toList();

            int choice = output.getDecision("Pick a story", choices);

            story = values.get(choice);
        }

        repo.loadStory(story.path());
        DecisionRunner runner = new DecisionRunner(repo, output, state);

        output.divider();
        runner.setCurrent(story.start());
        runner.traverseDecesisions();

        if (state.hasFlag("win")) {
            System.out.println("You win");
        } else {
            System.out.println("You lost");
        }
    }

}
