package textanalysis;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;
import java.io.IOException;
public class Count {
    public static void analyze(Path path) throws IOException {
        String text=Files.readString(path,StandardCharsets.UTF_8);
        int words=0;
        try(Scanner s=new Scanner(text)){while(s.hasNext()){s.next();words++;}}
        int[] freq=new int[26]; int letters=0;
        for(char c:text.toLowerCase(Locale.ROOT).toCharArray()){
            if(c>='a'&&c<='z'){freq[c-'a']++;letters++;}
        }
        System.out.println("Lines: "+text.lines().count());
        System.out.println("Words: "+words);
        System.out.println("ASCII letters: "+letters);
        for(int i=0;i<26;i++)System.out.printf(Locale.ROOT,"%c: %d (%.2f%%)%n",'a'+i,freq[i],letters==0?0:100.0*freq[i]/letters);
    }
}
