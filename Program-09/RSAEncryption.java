import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;

public class RSAEncryption
{
    // Method to generate RSA key pair
    public static KeyPair generateKeyPair() throws Exception
    {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048); // Key size
        return keyGen.generateKeyPair();
    }

    // Method to encrypt data using the public key
    public static byte[] encrypt(String message, PublicKey publicKey) throws Exception
    {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        return cipher.doFinal(message.getBytes());
    }

    // Method to decrypt data using the private key
    public static String decrypt(byte[] encryptedMessage, PrivateKey privateKey) throws Exception
    {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedBytes = cipher.doFinal(encryptedMessage);
        return new String(decryptedBytes);
    }

    public static void main(String[] args)
    {
        try
        {
            // Generate RSA Key Pair
            KeyPair keyPair = generateKeyPair();
            PublicKey publicKey = keyPair.getPublic();
            PrivateKey privateKey = keyPair.getPrivate();
            // Message to encrypt
            String message = "Hello, this is a test message for RSA encryption!";
            System.out.println("Original Message: " + message);
            // Encrypt the message
            byte[] encryptedMessage = encrypt(message, publicKey);
            System.out.println("Encrypted Message: " + new BigInteger(1, encryptedMessage).toString(16));
            // Decrypt the message
            String decryptedMessage = decrypt(encryptedMessage, privateKey);
            System.out.println("Decrypted Message: " + decryptedMessage);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}