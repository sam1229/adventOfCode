import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Map.Entry;

class Day1 {

  public static void main(String args[]) {
    Path path = Path.of("day1_input.txt");

    try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
      Map<Integer, Integer> freq = new HashMap<>(64);
      String line;
      while((line = reader.readLine()) != null) {
        freq.merge(Integer.parseInt(line), 1, Integer::sum);
      }
      PriorityQueue<Entry<Integer, Integer>> pq = new PriorityQueue<Entry<Integer, Integer>>((a, b) -> a.getValue() - b.getValue());
      freq.entrySet().forEach(e -> pq.offer(e));
      int a = pq.poll().getKey(), b = pq.poll().getKey(), c = pq.poll().getKey();
      System.out.println(a + " " + freq.get(a));
      System.out.println(b + " " + freq.get(b));
      System.out.println(c + " " + freq.get(c));
      int ans = a * b * c;
      System.out.println(ans);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

}
