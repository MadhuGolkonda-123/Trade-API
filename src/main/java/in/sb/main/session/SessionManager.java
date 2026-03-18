package in.sb.main.session;


import java.util.HashMap;
import java.util.Map;

public class SessionManager {

    private static Map<String, Integer> sessions = new HashMap<>();

    public static void track(String id) {

        if (id == null) id = "guest";

        sessions.put(id, sessions.getOrDefault(id, 0) + 1);

    }
}
