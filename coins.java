import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class LR2_1 {

    public static void main(String[] args) {

        List<Integer> coins = Arrays.asList(1, 2, 5 ,6);
        dispenseMachine Coins = new dispenseMachine(coins);

        Scanner in = new Scanner(System.in);

        System.out.print("Введите сумму, которую хотите разменять: ");
        int amount = in.nextInt();
        try
        {
            List<Integer> combination = Coins.dispenseCoins(amount);
            System.out.println(amount + " рублей можно разменять на следующие монеты: " + combination);
        }
        catch (dispenseMachine.currentException e)
        {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    public static class dispenseMachine {

        private final List<Integer> coins;

        public dispenseMachine(List<Integer> Coins) {
            this.coins = Coins;
        }

        public List<Integer> dispenseCoins(int amount) throws currentException {
            if (amount == 0) {
                throw new currentException("Введенное число должно быть больше нуля");
            }

            List<List<Integer>> combinations = new ArrayList<>();
            combine(amount, new ArrayList<>(), combinations);

            if (combinations.isEmpty()) {
                throw new currentException("Невозмонжо разменять введенную сумму с текущим набором монет");
            }

            int minSize = Integer.MAX_VALUE;
            List<Integer> minCombination = null;
            for (List<Integer> combination : combinations) {
                if (combination.size() < minSize) {
                    minSize = combination.size();
                    minCombination = combination;
                }
            }
            return minCombination;
        }

        private void combine(int amount, List<Integer> currentCombination, List<List<Integer>> combinations) {
            if (amount == 0) {
                combinations.add(new ArrayList<>(currentCombination));
                System.out.println(currentCombination);
                return;
            }
            for (int coin : coins) {
                if (amount >= coin) {
                   currentCombination.add(coin);
                    combine(amount - coin, currentCombination, combinations);
                    currentCombination.remove(currentCombination.size() - 1);
                }
            }
        }
        public static class currentException extends Exception {
            public currentException(String message) {
                super(message);
            }
        }
    }
}