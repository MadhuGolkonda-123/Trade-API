package in.sb.main.ratelimit;


import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private static Map<String, Integer> map = new HashMap<>();

    public static void check(String id) {

        if (id == null) id = "guest";

        int count = map.getOrDefault(id, 0);

        if (count > 5)
            throw new RuntimeException("Rate limit exceeded");

        map.put(id, count + 1);
    }
}
