package classical;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: <additive|mono|vigenere|rail|brute|frequency|kasiski> <text> [key] [enc|dec]");
            return;
        }
        String algo = args[0].toLowerCase(Locale.ROOT);
        String text = args[1];
        String key = args.length > 2 ? args[2] : "";
        String mode = args.length > 3 ? args[3] : "enc";
        if (!mode.equals("enc") && !mode.equals("dec")) throw new IllegalArgumentException("Use enc or dec");
        boolean dec = mode.equals("dec");
        switch (algo) {
            case "additive":
                int shift = Math.floorMod(Integer.parseInt(key),26);
                Additve_cipher a = new Additve_cipher();
                if (dec) {
                    Additve_cipher.readciphertextfromconsole(text);
                    Additve_cipher.decryptiontoconsole(shift,Additve_cipher.ciphertext);
                } else {
                    Additve_cipher.readplaintextfromconsole(text);
                    a.encryptiontoConsole(shift,Additve_cipher.plaintext);
                }
                break;
            case "mono":
                if (key.isEmpty()) throw new IllegalArgumentException("Provide a demo seed");
                Monoalphabetic_Substitution_Cipher.maping(key,Monoalphabetic_Substitution_Cipher.mapingtext);
                if (dec) {
                    Monoalphabetic_Substitution_Cipher.readciphertextfromconsole(text);
                    System.out.print(Monoalphabetic_Substitution_Cipher.dectyptiontoconsole(Monoalphabetic_Substitution_Cipher.mapingtext,Monoalphabetic_Substitution_Cipher.ciphertext));
                } else {
                    Monoalphabetic_Substitution_Cipher.readplaintextfromconsole(text);
                    Monoalphabetic_Substitution_Cipher.enctyptiontoconsole(Monoalphabetic_Substitution_Cipher.mapingtext,Monoalphabetic_Substitution_Cipher.plaintext);
                }
                break;
            case "vigenere":
                if (!key.matches("[a-zA-Z]+")) throw new IllegalArgumentException("Use ASCII letters for key");
                Vigenere v = new Vigenere();
                if (dec) {
                    Vigenere.readciphertextfromconsole(text);
                    Vigenere.key_manage(key); v.decryptiontoconsol();
                } else {
                    Vigenere.readplaintextfromconsole(text);
                    Vigenere.key_manage(key); v.encryptiontoconsol();
                }
                break;
            case "rail":
                RailFence.depth = Integer.parseInt(key);
                if (RailFence.depth < 2 || RailFence.depth > 100) throw new IllegalArgumentException("Use depth 2-100");
                RailFence r = new RailFence();
                if (dec) { RailFence.readciphertextfromconsole(text); r.decryptiontoconsol(); }
                else { RailFence.readplaintextfromconsole(text); r.encryptiontoconsol(); }
                break;
            case "brute":
                BruteForce.readciphertextfromconsole(text); BruteForce.Attack_Console(); break;
            case "frequency":
                Statical_Analyisis.Attack_ToConsole(text); break;
            case "kasiski":
                Kasiski k = new Kasiski();
                k.DataProcessing(text.toLowerCase(Locale.ROOT).replaceAll("[^a-z]",""));
                k.Strings_freq_add(Kasiski.ciphertext); k.find_key_gcd(); break;
            default: throw new IllegalArgumentException("Unknown algorithm");
        }
        System.out.println();
    }
}
