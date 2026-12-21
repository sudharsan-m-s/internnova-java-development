package studentmanagement.threads;

public class AutoSaveThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Background Task Running: " + i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        }

        System.out.println("Background Task Completed.");
    }
}