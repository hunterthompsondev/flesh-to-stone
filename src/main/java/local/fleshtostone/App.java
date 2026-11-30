package local.fleshtostone;

import local.fleshtostone.OutputManager.ClearMode;
import local.fleshtostone.schema.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class App {
    public static final String DEFAULT_STORY_NAME = "Flesh to Stone";

    public static void main(String[] args) {
        DecisionRepository repo = new DecisionRepository();
        OutputManager output;
        GameState state = new GameState();

        String clearConfig = args.length >= 1 ? args[0] : "clear";
        String storyConfig = args.length >= 2 ? args[1] : "default";

        // Output config
        if (clearConfig.equals("divider")) {
            output = new OutputManager(ClearMode.DIVIDER);
        } else {
            output = new OutputManager(ClearMode.CLEAR);
        }

        // Story config
        Map<String, LocalStory> stories = repo.getLocalStories();
        LocalStory story;
        if (storyConfig.equals("pick")) {
            List<LocalStory> values = new ArrayList<>(stories.values());
            List<String> choices = values.stream().map(s -> s.name() + "\n\t" + s.desc()).toList();

            int choice = output.getDecision("Pick a story", choices);

            story = values.get(choice);
        } else {
            story = stories.get(DEFAULT_STORY_NAME);
        }

        repo.loadStory(story.path());
        DecisionRunner runner = new DecisionRunner(repo, output, state);

        output.clear();
        runner.setCurrent(story.start());
        runner.traverseDecesisions();

        if (state.hasFlag("win")) {
            System.out.println("""
                     __   __  _______  __   __    _     _  ___   __    _
                    |  | |  ||       ||  | |  |  | | _ | ||   | |  |  | |
                    |  |_|  ||   _   ||  | |  |  | || || ||   | |   |_| |
                    |       ||  | |  ||  |_|  |  |       ||   | |       |
                    |_     _||  |_|  ||       |  |       ||   | |  _    |
                      |   |  |       ||       |  |   _   ||   | | | |   |
                      |___|  |_______||_______|  |__| |__||___| |_|  |__|
                    """);
        } else {
            System.out.println("""
                     __   __  _______  __   __    ___      _______  _______  _______
                    |  | |  ||       ||  | |  |  |   |    |       ||       ||       |
                    |  |_|  ||   _   ||  | |  |  |   |    |   _   ||  _____||    ___|
                    |       ||  | |  ||  |_|  |  |   |    |  | |  || |_____ |   |___
                    |_     _||  |_|  ||       |  |   |___ |  |_|  ||_____  ||    ___|
                      |   |  |       ||       |  |       ||       | _____| ||   |___
                      |___|  |_______||_______|  |_______||_______||_______||_______|
                    """);
        }
    }

}
