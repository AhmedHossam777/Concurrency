package thread;

import java.util.ArrayList;

public class Main {
	static void main() {
		//? Creating Thread

		//* Way 1: Using Runnable
		Runnable task1 = () -> System.out.println("Running from: " + Thread
						.currentThread()
						.getName());

		Runnable task2 = () -> System.out.println("Running from: " + Thread
						.currentThread()
						.getName());

		Thread thread1 = new Thread(task1);
		Thread thread2 = new Thread(task2);
		thread1.start(); // Running from: Thread-0
		thread2.start(); // Running from: Thread-1

		//* Way 2: Extend Thread
		MyThread myThread = new MyThread();
		myThread.start(); // Running from: Thread-2

		//* Way 3: Lambda directly
		Thread thread = new Thread(() -> {
			System.out.println("Running from: " + Thread.currentThread().getName());
		});
		thread.start(); // Running from: Thread-3

		//? Join: wait for a thread to finish
		ArrayList<Thread> workers = new ArrayList<>();
		for (int i = 0; i < 4; i++) {
			Thread t = new Thread(() -> {
				System.out.println("Doing Work");
			});
			t.start();
			workers.add(t);
		}

		for (Thread t : workers) {
			try {
				t.join();
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		}

		System.out.println(workers);
		System.out.println("All workers complete");

		//! this will be the output if we didn't add `join`
		/// Doing Work
		/// Doing Work
		/// Doing Work
		/// [Thread[#31,Thread-4,5,], Thread[#32,Thread-5,5,], Thread[#33,Thread-6,5,], Thread[#34,Thread-7,5,main]]
		/// All workers complete
		/// Doing Work

		//! After we added join
		/// Doing Work
		/// Doing Work
		/// Doing Work
		/// Doing Work
		/// [Thread[#31,Thread-4,5,], Thread[#32,Thread-5,5,], Thread[#33,Thread-6,5,], Thread[#34,Thread-7,5,]]
		/// All workers complete

		//? Interrupt: request a thread to stop
		Thread worker = new Thread(() -> {
			while (!Thread.currentThread().isInterrupted()) {
				// doing work
			}
			System.out.println("Worker noticed interrupt, stopping gracefully");
		});

		worker.start();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
		worker.interrupt();
	}
}

class MyThread extends Thread {
	@Override
	public void run() {
		System.out.println("Running from: " + Thread
						.currentThread()
						.getName());
	}
}
