package mean;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.*;
import java.util.function.Supplier;

public class AsyncMean {
    static double[] array;

    static void initArray(int size) {
        array = new double[size];
        for (int i = 0; i < size; i++) {
            array[i] = Math.random() * size / (i + 1);
        }
    }

    public static void asyncMean1(int cnt) {
        ExecutorService executor = Executors.newFixedThreadPool(16);
        int n = cnt;
        // Utwórz listę future
        List<CompletableFuture<Double>> partialResults = new ArrayList<>();
        int len = array.length / n;
        double t1 = System.nanoTime() / 1e6;

        for (int i = 0; i < n; i++) {
            CompletableFuture<Double> partialMean = CompletableFuture.supplyAsync(
                    new MeanCalcSupplier(i * len, (i + 1) * len), executor);
            partialResults.add(partialMean);
        }
        double t2 = System.nanoTime() / 1e6;

        // zagreguj wyniki
        double mean = 0;
        for (var pr : partialResults) {
            // wywołaj pr.join() aby odczytać wartość future;
            // join() zawiesza wątek wołający
            mean += pr.join();
        }
        mean /= n;
        double t3 = System.nanoTime() / 1e6;
        System.out.printf(Locale.US, "AsyncV1 time: size = %d  >  t2-t1=%f t3-t1=%f mean=%f\n",
                array.length,
                t2 - t1,
                t3 - t1,
                mean);

        executor.shutdown();
    }

    static void asyncMean2() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(16);
        int n = 10;

        BlockingQueue<Double> queue = new ArrayBlockingQueue<>(n);
        int len = array.length / n;
        double t1 = System.nanoTime() / 1e6;

        for (int i = 0; i < n; i++) {
            CompletableFuture.supplyAsync(
                            new MeanCalcSupplier(i * len, (i + 1) * len), executor)
                    .thenApply(d -> queue.offer(d));
        }
        double t2 = System.nanoTime() / 1e6;

        double mean = 0;
        for (int i = 0; i < n; i++) {
            mean += queue.take();
        }
        mean /= 10.0;
        double t3 = System.nanoTime() / 1e6;
        System.out.printf(Locale.US, "AsyncV2 time: size = %d  >  t2-t1=%f t3-t1=%f mean=%f\n",
                array.length,
                t2 - t1,
                t3 - t1,
                mean);

        executor.shutdown();
    }

    static void main() throws InterruptedException {
        int size = 128_000_000;

        initArray(size);
        asyncMean1(10);
        asyncMean2();
    }

    static class MeanCalcSupplier implements Supplier<Double> {
        int start, end;

        MeanCalcSupplier(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public Double get() {
            double mean = 0;
            for (int i = start; i < end; i++) {
                mean += array[i];
            }
            mean /= end - start;
            return mean;
        }
    }
}
