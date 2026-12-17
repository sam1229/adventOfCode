import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedSet;
import java.util.stream.Stream;

class Day3 {

  public static void main(String args[]) {
    try(Stream<String> lines = Files.lines(Path.of("day3_input.txt"))) {
      List<SequencedSet<Integer>> aList = new ArrayList<>();
      // preparing adjacency list to use later
      lines.forEach(l -> {
        var ls = new LinkedHashSet<Integer>(16);
        for(int i = 0; i < l.length(); i++) {
          if(l.charAt(i) == '#') ls.add(i);
        }
        aList.add(ls);
      });

      System.out.println(aList.size());

      int squareCount = 0, loopCount = 0;
      // iterating top to down, avoids duplicates
      // iterating over the adjacency list, there is no other way than brute force for this at least
      for(int y1 = 0; y1 < aList.size(); y1++) {

        // first row of the square
        var fy1 = aList.get(y1);
        // can't be a square with just one point
        if(fy1.size() < 2) {
          System.out.println(y1);
          continue;
        }

        // iteratin over all elements in pairs of 2
        // for(int j = 0; j < fy1.size(); j++) {
        //   for(int k = j+1; k < fy1.size(); k++) {
        //     int x1 = fy1.get(j), x2 = fy1.get(k);
        //     int height = x2 - x1;

        //     // continue if height exceeds max height
        //     if(y1 + height + 1 > aList.size()) {
        //       continue;
        //     }
        //     var ls2 = aList.get(y1 + height);
        //     if(ls2.contains(x2) && ls2.contains(x1)) squareCount++;
        //   }
        // }

        for(int x1: fy1) {
          // iterating over height
          for(int y2 = y1; y2 < aList.size(); y2++) {
            var fy2 = aList.get(y2);
            // iterating over 2nd row
            for(int x2: fy2) {
              loopCount++;
              // skipping repeat counts
              if(x2 <= x1) continue;

              int dx = x2 - x1, dy = y2 - y1;

              // 3rd and 4th point
              int x3 = x2 - dy, y3 = y2 + dx, x4 = x1 - dy, y4 = y1 + dx;
              // checking if 3rd and 4th point are valid
              if(y3 >= aList.size() || x4 < 0) continue;
              if(!aList.get(y3).contains(x3) || !aList.get(y4).contains(x4)) continue;

              squareCount++;
            }
          }
        }
      }

      System.out.println(squareCount);
      System.out.println(loopCount);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
