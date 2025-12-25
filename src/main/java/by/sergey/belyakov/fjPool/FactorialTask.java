package by.sergey.belyakov.fjPool;

import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {

	private final Integer n;

	public FactorialTask(Integer n) {
		if (n < 0) {
			throw new IllegalArgumentException("Факториал не определен для отрицательных чисел");
		}
		this.n = n;
	}

	@Override
	protected Long compute() {

		if (n == 1 || n == 0) {
			return 1L;
		}

		FactorialTask leftTask = new FactorialTask(n - 1);
		leftTask.fork();

		return n * leftTask.join();
	}
}
