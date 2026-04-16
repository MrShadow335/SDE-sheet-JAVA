// Multithreading by Extending Thread Class
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(500); // Adding a delay of 500ms
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        // Creating and starting the thread
        MyThread thread = new MyThread();
        thread.start();
    }
}
