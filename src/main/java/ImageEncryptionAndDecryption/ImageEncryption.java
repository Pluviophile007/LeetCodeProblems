package ImageEncryptionAndDecryption;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;

public class ImageEncryption {

    // Generate AES-256 key
    static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        return keyGen.generateKey();
    }

    // Encrypt image
    static void encryptImage(
            String inputImage,
            String encryptedFile,
            SecretKey key
    ) throws Exception {

        byte[] imageData = Files.readAllBytes(Path.of(inputImage));

        // Generate random IV
        byte[] iv = new byte[12];
        SecureRandom random = new SecureRandom();
        random.nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        GCMParameterSpec spec = new GCMParameterSpec(128, iv);

        cipher.init(Cipher.ENCRYPT_MODE, key, spec);

        byte[] encryptedData = cipher.doFinal(imageData);

        // Store IV + encrypted data
        byte[] output = new byte[iv.length + encryptedData.length];

        System.arraycopy(iv, 0, output, 0, iv.length);
        System.arraycopy(encryptedData, 0, output, iv.length,
                encryptedData.length);

        Files.write(Path.of(encryptedFile), output);

        System.out.println("Image encrypted successfully!");
    }

    // Decrypt image
    static void decryptImage(
            String encryptedFile,
            String outputImage,
            SecretKey key
    ) throws Exception {

        byte[] encryptedData = Files.readAllBytes(Path.of(encryptedFile));

        // Extract IV
        byte[] iv = new byte[12];

        System.arraycopy(encryptedData, 0, iv, 0, 12);

        // Extract encrypted content
        byte[] cipherText = new byte[encryptedData.length - 12];

        System.arraycopy(encryptedData, 12, cipherText, 0,
                cipherText.length);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        GCMParameterSpec spec = new GCMParameterSpec(128, iv);

        cipher.init(Cipher.DECRYPT_MODE, key, spec);

        byte[] decryptedData = cipher.doFinal(cipherText);

        Files.write(Path.of(outputImage), decryptedData);

        System.out.println("Image decrypted successfully!");
    }

    public static void main(String[] args) {

        try {
            SecretKey key = generateKey();

            // Encrypt image
            encryptImage(
                    args[0],
                    "encrypted.dat",
                    key
            );

            // Decrypt image
            decryptImage(
                    "encrypted.dat",
                    args[1],
                    key
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
