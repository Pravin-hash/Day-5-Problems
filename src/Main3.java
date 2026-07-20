import java.util.Arrays;

public class Main3 {

    public static int[] distributeCandies(int candies, int numPeople) {

        int[] result = new int[numPeople];
        int give = 1;
        int index = 0;

        while (candies > 0) {
            result[index] += Math.min(give, candies);
            candies -= Math.min(give, candies);
            give++;
            index = (index + 1) % numPeople;
        }

        return result;
    }

    public static void main(String[] args) {

        int candies = 7;
        int numPeople = 4;

        System.out.println(Arrays.toString(distributeCandies(candies, numPeople)));
    }
}