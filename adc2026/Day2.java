import java.nio.channels.Pipe;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

class Day2 {

  public static void main(String args[]){
    String input = "ryvgrvvyoovvoyygyrvogorovroogoyoryyyrgvovrvoyovgovovorygvggooogrryvygrvggrgroyvvgvoyororooyroorroygvvrrryyyvgvvooyvvyvgrgogoorrvvgvyvooyvgrvovoygrryroovoogvrgyyogrryyyoovvoyyyyyvyovvooyvvoyggyoooryyryoyoyryygrovoovrooyrgogorovvrovgrvyoorvoyyovyoyroorrrvgvogyyoovoovgryrgoogovrgvoyvvoorvoovvrgyroogrovoyooyvrvgryorgyoogyvgrryggrggrvovovvroygovgyvororvgrgyroorvgvyrgvoorryroyoygovovygoorryyoooggoooyoygvgvrgooovoyovoryvrorrorgygyrgogyrgggyyooovvygoyogvvoogrgoorrovvovovggvroyrvgvvvooyvovrooyroorvyyyyoygoyooogyogvvoygyrvrrroyrvoooooryovvyryovoyvgvrroooyvvvgyrgoooyooogrrorvroyyvroyvogvyvyorovooyroyrogoooryryyrrogogrgorrgrovyoyovvvvygovovovvrogggvvovrogoyvvorooyyryvoyvvrgooyvvvygrvrggvrorogvvovoorvyyvoogrgoroorvoorgvyryorvgggvyyogogyooovgrvvoovyyrrryryyroovyryvryovrgrorvrvvogoovoryoyoyrvvoorgyogvvvgogyrrvgrrvoogyrgggorvoorovrvyovyroroyoygyoyroyovyyvogoyygryvorgroyyygryvryrgrygvggvggryyyoovvyovyyygyorvvyyyorvgrrvrvyrvooooryooooogogvyrgvvggyrogovorryvvoyoorrvryyyrooroooogrogryvvvgggr";

// "roygbv" - pattern

    rearrange(input);
  }

  private static void rearrange(String input){
    Map<Character, Integer> freq = new HashMap<>();
    for(int i = 0; i < input.length(); i++){
      freq.merge(input.charAt(i), 1, Integer::sum);
    }
    int steps = 0;
    // for(Entry<Character, Integer> e: freq.entrySet()) {
    //   System.out.println(e);
    //   steps += e.getValue() * 6;
    // }
    // steps += 19;
    String pattern = "roygbv", maxDistancePattern = "rvbgyo";
    char prevChar = 'r'; // initial character
    for(int i = 0; i < maxDistancePattern.length(); i++) {
      if(freq.containsKey(maxDistancePattern.charAt(i))) {
        if(prevChar == maxDistancePattern.charAt(i)) {
          steps += freq.get(maxDistancePattern.charAt(i)) * 6;
        } else {
          steps += 6 - (i - maxDistancePattern.indexOf(prevChar));
          steps += (freq.get(maxDistancePattern.charAt(i)) - 1) * 6;
        }
        prevChar = maxDistancePattern.charAt(i);
      }
    }
    System.out.println(steps);
  }


  private static long numberOfSteps(String input) {
    long steps = 0;
    String pattern = "roygbv";
    int pointer = 0;
    System.out.println(input.length());
    for(int i = 0; i < input.length(); i++) {
      if(pattern.charAt(pointer) == input.charAt(i)) {
        pointer = pointer == 5 ? 0 : pointer+1 ;
        steps++;
      }
      while(pattern.charAt(pointer) != input.charAt(i)) {
        pointer = pointer == 5 ? 0 : pointer+1 ;
        steps++;
      }
      // System.out.println(i);
    }
    System.out.println(steps);
    return steps;
  }
}
