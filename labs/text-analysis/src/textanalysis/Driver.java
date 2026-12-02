package textanalysis;
import java.nio.file.Path;
public class Driver {
    public static void main(String[] args) throws Exception {
        if(args.length!=1){System.out.println("Usage: textanalysis.Driver <text file>");return;}
        Count.analyze(Path.of(args[0]));
    }
}
