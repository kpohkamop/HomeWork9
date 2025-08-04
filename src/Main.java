//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//task 1
        System.out.println("task 1");
                int[] weeklyExpenses = {15000, 20000, 18000, 22000, 19000};
                int totalExpenses = 0;

                for (int expense : weeklyExpenses) {
                    totalExpenses += expense;
                }
                System.out.println("Сумма трат за месяц составила " + totalExpenses + " рублей");

                //task 2
        System.out.println("task 2");
        int minExpense = weeklyExpenses[0];
        int maxExpense = weeklyExpenses[0];

        for (int i = 1; i < weeklyExpenses.length; i++) {
            if (weeklyExpenses[i] < minExpense) {
                minExpense = weeklyExpenses[i];
            }
            if (weeklyExpenses[i] > maxExpense) {
                maxExpense = weeklyExpenses[i];
            }
        }

        System.out.println("Минимальная сумма трат за неделю составила " + minExpense + " рублей. " +
                "Максимальная сумма трат за неделю составила " + maxExpense + " рублей");

        //task 3
        System.out.println("task 3");
        double averageExpense = (double) totalExpenses / weeklyExpenses.length;
        System.out.println("Средняя сумма трат за месяц составила " + averageExpense + " рублей");

        //task 4
        System.out.println("task 4");
        char[] reverseFullName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};

        for (int i = 0; i < reverseFullName.length / 2; i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[reverseFullName.length - 1 - i];
            reverseFullName[reverseFullName.length - 1 - i] = temp;
        }
        System.out.print("Исправленное имя: ");
        for (char c : reverseFullName) {
            System.out.print(c);
        }
        System.out.println();
    }
}





