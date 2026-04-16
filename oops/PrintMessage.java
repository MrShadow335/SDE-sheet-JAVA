// Multithreading using Runnable Interface
class PrintMessage implements Runnable {
    public void run() {
        // This method defines the task for the thread
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello from thread");
        }
    }

    public static void main(String[] args) {
        // Create a thread with the Runnable task
        Thread thread = new Thread(new PrintMessage());
        // Start the thread to execute the run method
        thread.start();
    }
}