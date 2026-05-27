package thread;

import java.util.ArrayList;
import java.util.List;

public class RaceCondition {
	static void main() {
		System.out.println("race condition caused by threads");
		Counter counter = new Counter();

		List<Thread> threads = new ArrayList<>();
		for (int i = 0; i < 4; i++) {
			Thread t = new Thread(() -> {
				for (int j = 0; j < 100_000; j++) {
					counter.increment();
				}
			});
			t.start();
			threads.add(t);
		}
		for (Thread t : threads) {
			try {
				t.join();
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		}

		System.out.println(counter.getCount());
// EXPECTED: 400,000
// ACTUAL: some number LESS than 400,000, different each run
	}
}

class Counter {
	private int count = 0;

	public void increment() {
		count++;   // looks atomic. It is NOT.
	}

	public int getCount() {
		return count;
	}
}
