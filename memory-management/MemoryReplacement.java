import java.io.*;
import java.util.*;

public class MemoryReplacement {
    private static Integer _cacheSize = -1;
    private static List<Integer> _access = new ArrayList<>();
    public static void start() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(new File("mem_rep.txt")));
            // Fetch first from the first line of the list
            setCacheSize(reader.readLine().trim());
            // Add all the cached hit/misses from second line
            for (String s : reader.readLine().trim().split("\\s+")) {
                _access.add(Integer.parseInt(s));
            }

            System.out.printf("\nFIFO hit-rate: %.2f%%\n", getFifoHitRate());
            System.out.printf("\nLRU  hit-rate: %.2f%%\n", getLruHitRate());

            reader.close();
        } catch (IOException e) {
            System.err.println("Error reading mem_rep.txt");
        }
    }

    private static void setCacheSize(String cache){
       _cacheSize = Integer.parseInt(cache);
    }

    private static Integer getCacheSize(){
        return _cacheSize;
    }

    private static double getFifoHitRate() {
        Set<Integer> cache = new HashSet<>();
        Queue<Integer> order = new LinkedList<>();
        Integer i = 0;

        for (Integer page : _access) {
            if (cache.contains(page)) {
                ++i;
            } else {
                if (cache.size() >= _cacheSize) {
                    Integer oldest = order.poll();
                    if (oldest != null){
                        cache.remove(oldest);
                    }
                }

                cache.add(page);
                order.add(page);
            }
        }

        //
        return (100.0 * i) / _access.size();
    }

    private static double getLruHitRate() {
        LinkedHashMap<Integer, Boolean> cache = new LinkedHashMap<>(_cacheSize, (float) 0.75, true);
        int i = 0;

        for (Integer page : _access) {
            if (cache.containsKey(page)) {
                ++i;
                cache.get(page);
            } else {
                if (cache.size() >= _cacheSize) {
                    Integer lru = cache.keySet().iterator().next();
                    cache.remove(lru);
                }
                cache.put(page, true);
            }
        }

        return (100.0 * i) / _access.size();
    }
}
