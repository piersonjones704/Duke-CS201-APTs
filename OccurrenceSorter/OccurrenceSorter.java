import java.util.*;

public class OccurrenceSorter {
    public String[] sorter(String[] words, String[] collection){
        ArrayList<String> splitcollection = new ArrayList<>();
        for (String s : collection) {
            String[] parts = s.split("\\s+");
            for (String p : parts) {
                splitcollection.add(p);
            }
        }
        Map<String, Integer> matches = new TreeMap<>();
        for (String k : words) {
            for (int i = 0; i < splitcollection.size(); i++) {
                if (k.equals(splitcollection.get(i))) {
                    if (matches.get(k) != null) {
                        matches.put(k, matches.get(k) + 1);
                    }
                    else {matches.put(k, 1);}
                }
            }
            if (matches.get(k) == null) matches.put(k, 0);
        }
        String[] sortedmatches = matches.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toArray(String[]::new);
        return sortedmatches;
    }
}