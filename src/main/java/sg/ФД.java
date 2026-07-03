package sg;

import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class ФД implements цЭ {
   public static SecretKey decryptSharedKey(PrivateKey var0, byte[] var1) {
      byte[] var2 = decryptData(var0, var1);
      return new SecretKeySpec(var2, "AES");
   }

   public static byte[] encryptData(Key var0, byte[] var1) {
      return cipherOperation(1, var0, var1);
   }

   private static byte[] cipherOperation(int var0, Key var1, byte[] var2) {
      return createTheCipherInstance(var0, var1.getAlgorithm(), var1).doFinal(var2);
   }

   public static byte[] getServerIdHash(String var0, PublicKey var1, SecretKey var2) {
      return func_244731_a(var0.getBytes("ISO_8859_1"), var2.getEncoded(), var1.getEncoded());
   }

   public static KeyPair generateKeyPair() {
      KeyPairGenerator var0 = KeyPairGenerator.getInstance("RSA");
      var0.initialize(1024);
      return var0.generateKeyPair();
   }

   public static Cipher createNetCipherInstance(int var0, Key var1) {
      Cipher var2 = Cipher.getInstance("AES/CFB8/NoPadding");
      var2.init(var0, var1, new IvParameterSpec(var1.getEncoded()));
      return var2;
   }

   public static SecretKey createNewSharedKey() {
      KeyGenerator var0 = KeyGenerator.getInstance("AES");
      var0.init(128);
      return var0.generateKey();
   }

   private static Cipher createTheCipherInstance(int var0, String var1, Key var2) {
      Cipher var3 = Cipher.getInstance(var1);
      var3.init(var0, var2);
      return var3;
   }

   public static PublicKey decodePublicKey(byte[] var0) {
      X509EncodedKeySpec var1 = new X509EncodedKeySpec(var0);
      KeyFactory var2 = KeyFactory.getInstance("RSA");
      return var2.generatePublic(var1);
   }

   public static byte[] decryptData(Key var0, byte[] var1) {
      return cipherOperation(2, var0, var1);
   }

   private static byte[] func_244731_a(byte[]... var0) {
      MessageDigest var1 = MessageDigest.getInstance("SHA-1");

      for (byte[] var5 : var0) {
         var1.update(var5);
      }

      return var1.digest();
   }
}
