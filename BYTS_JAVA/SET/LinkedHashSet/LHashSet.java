package SET.LinkedHashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LHashSet {
    public static void main(String[] args) {
        Set<String> relationship = new LinkedHashSet<String>();

        relationship.add("Meet");
        relationship.add("Chatting");
        relationship.add("Feelings");
        relationship.add("Acceptance");
        relationship.add("Job");
        relationship.add("Parents Acceptance");
        relationship.add("Marriage");

        System.out.println(relationship);
        System.out.println("\n");

    }
}
