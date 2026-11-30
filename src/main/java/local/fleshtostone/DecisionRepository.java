package local.fleshtostone;

import local.fleshtostone.schema.*;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import tools.jackson.databind.json.JsonMapper;

public class DecisionRepository {
    private HashMap<String, DecisionNode> decisions = new HashMap<>();

    public Map<String, LocalStory> getLocalStories() {
        Map<String, LocalStory> storyMap = new HashMap<String, LocalStory>();
        try (InputStream is = DecisionRepository.class.getResourceAsStream("/stories.json")) {
            JsonMapper mapper = JsonMapper.builder().build();
            LocalStories localStories = mapper.readValue(
                    new String(is.readAllBytes(), StandardCharsets.UTF_8),
                    LocalStories.class);

            for (final LocalStory story : localStories.stories()) {
                storyMap.put(story.name(), story);
            }
        } catch (IOException e) {
        }
        return storyMap;
    }

    public boolean loadStory(final String path) {
        System.out.println("Loading " + path);
        HashMap<String, DecisionNode> newDecisions = new HashMap<>();

        // Get file paths
        LocalStoryFiles storyMetaPaths;
        try (InputStream is = DecisionRepository.class.getResourceAsStream("/" + path + "/files.json")) {
            JsonMapper mapper = JsonMapper.builder().build();
            storyMetaPaths = mapper.readValue(
                    new String(is.readAllBytes(), StandardCharsets.UTF_8),
                    LocalStoryFiles.class);
        } catch (IOException e) {
            System.out.println("Error getting story metadata");
            return false;
        }

        int decisionCount = 0;
        for (final String storyDecisionFilePath : storyMetaPaths.files()) {
            int count = loadStoryFile("/" + path + "/" + storyDecisionFilePath + ".json", newDecisions);
            decisionCount += count;

            if (count == -1) {
                System.out.println("Parsing story failed");
                return false;
            }
        }

        System.out.println("Loaded " + decisionCount + " decision(s)");

        decisions.putAll(newDecisions);
        return true;
    }

    private int loadStoryFile(final String storyMetaPath, HashMap<String, DecisionNode> map) {

        try (InputStream is = DecisionRepository.class
                .getResourceAsStream(storyMetaPath)) {

            JsonMapper mapper = JsonMapper.builder().build();
            DecisionFile decisionFile = mapper.readValue(
                    new String(is.readAllBytes(), StandardCharsets.UTF_8),
                    DecisionFile.class);

            for (final DecisionNode decision : decisionFile.decisions()) {
                map.put(decision.id(), decision);
            }

            return decisionFile.decisions().size();
        } catch (IOException e) {
            return -1;
        }

    }

    public DecisionNode resolveDecisionNode(String nodeId) {
        return decisions.get(nodeId);
    }

    public List<String> findBrokenLinks() {
        List<String> broken = new ArrayList<>();

        for (DecisionNode node : decisions.values()) {
            for (DecisionChoice choice : node.choices()) {
                String next = choice.next();

                if (next != null && !decisions.containsKey(next)) {
                    broken.add(node.id() + " -> " + next);
                }
            }
        }

        return broken;
    }
}
