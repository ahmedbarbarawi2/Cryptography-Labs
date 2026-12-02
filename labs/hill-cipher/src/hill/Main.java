package hill;
public class Main {
    public static void main(String[] args) {
        String key = args.length > 0 ? args[0] : "ddcf";
        String text = args.length > 1 ? args[1] : "help";
        String mode = args.length > 2 ? args[2] : "enc";
        Hillcipher c = new Hillcipher();
        int[][] matrix = c.keymanage(key,Hillcipher.substuiotion);
        int det = matrix[0][0]*matrix[1][1]-matrix[0][1]*matrix[1][0];
        if (Hillcipher.gcd(Math.floorMod(det,26),26)!=1) throw new IllegalArgumentException("Key matrix is not invertible");
        if (!mode.equals("enc") && !mode.equals("dec")) throw new IllegalArgumentException("Use enc or dec");
        if (mode.equals("dec") && text.length()%2!=0) throw new IllegalArgumentException("Ciphertext must have even length");
        int[] data = c.dataproceessing(text,Hillcipher.substuiotion);
        System.out.println(mode.equals("dec") ? c.hilldecrypt(matrix,data) : c.hillEncrypt(matrix,data));
    }
}
