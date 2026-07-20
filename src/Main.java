import java.util.Arrays;

public class Main {

    public static int sumOfPower(int[] nums) {

        final int MOD = 1000000007;

        Arrays.sort(nums);

        long ans = 0;
        long sum = 0;

        for (int num : nums) {
            ans = (ans + (num + sum) * num % MOD * num % MOD) % MOD;
            sum = (sum * 2 + num) % MOD;
        }

        return (int) ans;
    }

    public static void main(String[] args) {

        int[] nums = {2, 1, 4};

        System.out.println(sumOfPower(nums));
    }
}