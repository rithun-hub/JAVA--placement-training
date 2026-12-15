import java.util.Arrays;

public class PacketDifference {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};

        byte[] replica = {10, 20, 50, 40};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First difference index: " + result);
    }
}