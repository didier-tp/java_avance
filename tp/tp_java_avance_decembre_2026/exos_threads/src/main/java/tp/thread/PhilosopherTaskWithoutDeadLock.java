package tp.thread;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/*
NB: ce code conduit à un blocage ("deadlock") si seulement N forkSemaphore.
pour éviter l'inter-blocage , il faut un autre sémaphore "room" (salle où seulement N-1 philosophes peuvent entrer pour manger)
 */

public class PhilosopherTaskWithoutDeadLock implements Runnable {
    public static final int N = 5;  // Number of philosophers
    public static final Semaphore[] forkSemaphore = new Semaphore[N];

    public static Semaphore roomSemaphore = new Semaphore(N-1); //symbolise nombre de place libre
    // dans la salle à manger (N-1 pour assez de fourchettes sans être géné par les autres)

    public static void init(){
        // Initialize fork semaphores
        for (int i = 0; i < N; i++) {
            PhilosopherTaskWithoutDeadLock.forkSemaphore[i] = new Semaphore(1);
        }
    }

    private final int id;

    PhilosopherTaskWithoutDeadLock(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Philosopher " + id + " is thinking...");
            sleep(1);

            /************************/
            //enter dinner room (essential , without this : deadlock) , //INDISPENSABLE:
            //TO DO (TP) ..........
            /************************/
            try {
                roomSemaphore.acquire();  //on attend une place libre dans la salle à manger
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            // Pick up left fork
            try { forkSemaphore[id].acquire(); } catch (InterruptedException e) { e.printStackTrace(); }

            // Pick up right fork
            try { forkSemaphore[(id + 1) % N].acquire(); } catch (InterruptedException e) { e.printStackTrace(); }

            System.out.println("Philosopher " + id + " is eating with 2 forks ...");
            sleep(1);


            // Put down right fork
            forkSemaphore[(id + 1) % N].release();

            // Put down left fork
            forkSemaphore[id].release();
            System.out.println("Philosopher " + id + " finished eating and put down forks.");
            roomSemaphore.release();//on libére une place dans la salle à manger


        }
    }

    private void sleep(int seconds) {
        try { TimeUnit.SECONDS.sleep(seconds); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}