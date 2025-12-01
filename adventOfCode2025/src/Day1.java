package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Day1 {

    public static void main(String[] args) {
//        var ls = List.of("L68","L30","R48","L5","R60","L55","L1","L99","R14","L82");
//        System.out.println(getPasswordPart2(ls));

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("C:\\Users\\xyz\\projects\\Java\\adventOfCode2025\\resources\\day1_input.txt"))) {
            System.out.println(getPasswordPart2(reader));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int getPassword(List<String> ls) {
        int pass = 0, init = 50;
        for(String a: ls) {
            init = getOpPart1(init, a);
            if(init == 0) pass++;
        }
        return pass;
    }

    public static int getPassword(BufferedReader reader) throws IOException {
        int pass = 0, init = 50;
        String line;
        while ((line = reader.readLine()) != null) {
            init = getOpPart1(init, line);
            if(init == 0) pass++;
        }
        return pass;
    }

    public static int getPasswordPart2(BufferedReader reader) throws IOException {
        int pass = 0, init = 50, rotations = 0;
        String line;
        while ((line = reader.readLine()) != null) {
            var ans = part2(init, line);
            init = ans[0];
            if(init == 0) pass++;
            rotations += ans[1];
        }
        pass = pass + rotations;
        return pass;
    }

    public static int getPasswordPart2(List<String> reader) {
        int pass = 0, init = 50, rotations = 0;
        for(String line: reader) {
            var ans = part2(init, line);
            init = ans[0];
            if(init == 0) pass++;
            rotations += ans[1];
        }
        pass = pass + rotations;
        return pass;
    }

    // output for 1 line in part 1
    public static int getOpPart1(int start, String str) {
        char c = str.charAt(0);
        int i = Integer.parseInt(str.substring(1));

        if(i > 100) {
            i = i % 100;
        }

        if(c == 'L') {
            int ans = start - i;
            if (ans < 0) return (100 + ans);
            return ans;
        }

        if(c == 'R') {
            int ans = start + i;
            if(ans > 99) return (ans - 100);
            return ans;
        }

        throw new RuntimeException("Invalid Input " + str + " " + start);
    }

    // output for 1 line in part 2
    public static int[] part2(int start, String str) {
        char c = str.charAt(0);
        int i = Integer.parseInt(str.substring(1));
        int rotations = 0;
        if(i > 100) {
            rotations = i / 100;
            i = i % 100;
        }

        if(c == 'L') {
            int ans = start - i;
            if(start == 0) {
                return new int[]{(100 + ans), rotations};
            }
            if (ans < 0) return new int[]{(100 + ans), rotations + 1};
            return new int[]{ans, rotations};
        }

        if(c == 'R') {
            int ans = start + i;
            if(ans > 100) return new int[]{(ans - 100), rotations + 1};
            if(ans == 100) return new int[]{0, rotations};
            return new int[]{ans, rotations};
        }

        throw new RuntimeException("Invalid Input " + str + " " + start);
    }
}
