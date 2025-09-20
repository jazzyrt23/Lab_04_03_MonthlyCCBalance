class Main {
            public static void main(String[] args) {
                double balance = 5000.00;
                double interestRate = 0.17;

                double month1 = balance * interestRate;
                double balanceAfter1 = balance + month1;

                double month2 = balanceAfter1 * interestRate;
                double balanceAfter2 = balanceAfter1 + month2;

                System.out.println("Starting balance: $" + balance);
                System.out.println("Interest after 1 month: $" + month1 + " | New balance: $" + balanceAfter1);
                System.out.println("Interest after 2 months: $" + month2 + " | New balance: $" + balanceAfter2);
            }
        }
