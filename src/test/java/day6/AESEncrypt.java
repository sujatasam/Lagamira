package day6;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESEncrypt {
    public static void main(String[] args) throws Exception {
        String original = "Shrikanth";

        // 1. Generate AES key (16-byte key for AES-128)
        String key = "1234567890123456"; // Must be 16 characters for AES-128
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");

        // 2. Create Cipher instance
        Cipher cipher = Cipher.getInstance("AES");

        // 3. Encrypt
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(original.getBytes());
        String encryptedBase64 = Base64.getEncoder().encodeToString(encryptedBytes);
        System.out.println("Encrypted (Base64): " + encryptedBase64);

        // 4. Decrypt
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedBase64));
        String decrypted = new String(decryptedBytes);
        System.out.println("Decrypted: " + decrypted);
    }
}
