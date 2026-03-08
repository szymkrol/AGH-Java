import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.HashMap;
import java.util.Map;

public class LSystem {
    String name = "unknown";
    String axiom = "";
    Map<Character, String> rules = new HashMap<>();
    Map<Character, String> colors = new HashMap<>();
    double stepLength = 1.0;
    double angleIncrement = 90;
    int iterations = 1;
    boolean allLetterForward = true;

    static LSystem fromJson(String jsonString) {
        Gson gson = new GsonBuilder().create();
        return gson.fromJson(jsonString, LSystem.class);
    }

    public Map<Character, String> getColors() {
        return colors;
    }

    public void addRule(char lhs, String rhs) {
        rules.put(lhs, rhs);
    }

    public void addRule(String lhs, String rhs) {
        rules.put(lhs.charAt(0), rhs);
    }

    public void addColorForLetter(char letter, Colors color) {
        colors.put(letter, color.toString());
    }

    /**
     * Rozwija (przepisuje) słowo current w kolejnych iteracjach zaczynając od axiom
     *
     * @param iterations
     * @return przepisane słowo
     */
    public String rewrite(int iterations) {
        String current = getAxiom();
        for (int i = 0; i < iterations; i++) {
            StringBuilder next = new StringBuilder();
            for (char c : current.toCharArray()) {
                next.append(rules.getOrDefault(c, String.valueOf(c)));
            }
            current = next.toString();
        }
        return current;
    }

    public String rewrite() {
        return rewrite(iterations);
    }

    String toJson() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(this);
    }

    public double getStepLength() {
        return stepLength;
    }

    public void setStepLength(double stepLength) {
        this.stepLength = stepLength;
    }

    public double getAngleIncrement() {
        return angleIncrement;
    }

    public void setAngleIncrement(double angleIncrement) {
        this.angleIncrement = angleIncrement;
    }

    public int getIterations() {
        return iterations;
    }

    public void setIterations(int iterations) {
        this.iterations = iterations;
    }

    public boolean isAllLetterForward() {
        return allLetterForward;
    }

    public void setAllLetterForward(boolean allLetterForward) {
        this.allLetterForward = allLetterForward;
    }

    public String getAxiom() {
        return axiom;
    }

    public void setAxiom(String axiom) {
        this.axiom = axiom;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}