package src;

import java.util.ArrayList;
import java.util.List;

public class Day2 {

    public static void main(String[] args) {
        Day2 day2 = new Day2();
        // List<String> input = List.of("11-22","95-115","998-1012","1188511880-1188511890","222220-222224","1698522-1698528","446443-446449","38593856-38593862","565653-565659","824824821-824824827","2121212118-2121212124");
        List<String> input = List.of("2558912-2663749","1-19","72-85","82984-100358","86-113","193276-237687","51-69","779543-880789","13004-15184","2768-3285","4002-4783","7702278-7841488","7025-8936","5858546565-5858614010","5117615-5149981","4919-5802","411-466","126397-148071","726807-764287","7454079517-7454227234","48548-61680","67606500-67729214","9096-10574","9999972289-10000034826","431250-455032","907442-983179","528410-680303","99990245-100008960","266408-302255","146086945-146212652","9231222-9271517","32295166-32343823","32138-36484","4747426142-4747537765","525-652","333117-414840","13413537-13521859","1626-1972","49829276-50002273","69302-80371","8764571787-8764598967","5552410836-5552545325","660-782","859-1056");
        System.out.println("Q1: " + day2.q1(input));
    }

    private long q1(List<String> input) {
        List<Long> invalid = new ArrayList<>();
        for(String range: input) {
            String[] s = range.split("-");
            long start = Long.parseLong(s[0]), end = Long.parseLong(s[1]);
            for(long i = start; i <= end; i++) {
                if(checkInvalid2(i)) {
                    invalid.add(i);
                }
            }
        }

        return invalid.stream().reduce(Long::sum).orElseThrow();
    }

    private boolean checkInvalid(long num) {
        String n = Long.toString(num);

        if(n.length() % 2 != 0) return false;

        String str1 = n.substring(0, n.length()/2);
        return n.substring(n.length()/2).equals(str1);
    }

    private boolean checkInvalid2(long num) {
        String str = Long.toString(num);
        int len = str.length();
        for(int size = 1; size <= len / 2; size++) {
            if(len % size != 0) continue;
            String pattern = str.substring(0, size);
            boolean allMatch = true;
            for(int i = size; i < len; i += size) {
                if(!str.substring(i, i + size).equals(pattern)) {
                    allMatch = false;
                    break;
                }
            }
            if(allMatch) return true;
        }
        return false;
    }

}
