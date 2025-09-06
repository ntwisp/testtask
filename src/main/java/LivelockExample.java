public class LivelockExample {

    static class Spoon {
        volatile boolean isLeftTurn = true;
    }

    public static void main(String[] args) {
        Spoon spoon = new Spoon();

        Runnable person1 = () -> {
            while (true) {
                if (spoon.isLeftTurn) {
                    System.out.println("Person1: уступаю!");
                    spoon.isLeftTurn = false;
                } else {
                    System.out.println("Person1: ем");
                    break;
                }
            }
        };

        Runnable person2 = () -> {
            while (true) {
                if (!spoon.isLeftTurn) {
                    System.out.println("Person2: уступаю!");
                    spoon.isLeftTurn = true;
                } else {
                    System.out.println("Person2: ем");
                    break;
                }
            }
        };

        new Thread(person1).start();
        new Thread(person2).start();
    }
}