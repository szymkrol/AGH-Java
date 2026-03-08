package mean;

import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Mean {
    static double[] array;
    static BlockingQueue<Double> results = new ArrayBlockingQueue<Double>(150);

    static void initArray(int size) {
        array = new double[size];
        for (int i = 0; i < size; i++) {
            array[i] = Math.random() * size / (i + 1);
        }
    }

    static void parallelMean1(int cnt) throws InterruptedException {
        // utwórz tablicę wątków
        MeanCalcOld[] threads = new MeanCalcOld[cnt];
        // utwórz wątki, podziel tablice na równe bloki i przekaż indeksy do wątków
        int len = array.length / cnt;
        for (int i = 0; i < cnt; i++) {
            threads[i] = new MeanCalcOld(i * len, (i + 1) * len);
        }
        // załóż, że array.length dzieli się przez cnt)
        double t1 = System.nanoTime() / 1e6;
        //uruchom wątki
        for (MeanCalcOld t : threads) {
            t.start();
        }
        double t2 = System.nanoTime() / 1e6;
        // czekaj na ich zakończenie używając metody ''join''
        for (MeanCalcOld mc : threads) {
            mc.join();
        }
        // oblicz średnią ze średnich
        double mean = 0.0;
        for (MeanCalcOld t : threads) {
            mean += t.mean;
        }
        mean /= cnt;
        double t3 = System.nanoTime() / 1e6;
        System.out.printf(Locale.US, "ParallelMean1 time: size = %d cnt=%d >  t2-t1=%f t3-t1=%f mean=%f\n",
                array.length,
                cnt,
                t2 - t1,
                t3 - t1,
                mean);
    }

    static void parallelMean2(int cnt) throws InterruptedException {
        // utwórz tablicę wątków
        MeanCalc[] threads = new MeanCalc[cnt];
        int len = array.length / cnt;
        for (int i = 0; i < cnt; i++) {
            threads[i] = new MeanCalc(i * len, (i + 1) * len);
        }
        // utwórz wątki, podziel tablice na równe bloki i przekaż indeksy do wątków
        // załóż, że array.length dzieli się przez cnt)
        double t1 = System.nanoTime() / 1e6;
        for (MeanCalc t : threads) {
            t.start();
        }
        double t2 = System.nanoTime() / 1e6;
        double mean = 0.0;
        for (int i = 0; i < cnt; i++) {
            mean += results.take();
        }
        mean /= cnt;
        double t3 = System.nanoTime() / 1e6;
        System.out.printf(Locale.US, "ParallelMean2 time: size = %d cnt=%d >  t2-t1=%f t3-t1=%f mean=%f\n",
                array.length,
                cnt,
                t2 - t1,
                t3 - t1,
                mean);
    }

    static void parallelMean3(int cnt) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(16);
        int len = array.length / cnt;
        double t1 = System.nanoTime() / 1e6;
        for (int i = 0; i < cnt; i++) {
            executor.execute(new MeanCalc(i * len, (i + 1) * len));
        }
        double t2 = System.nanoTime() / 1e6;
        double mean = 0.0;
        for (int i = 0; i < cnt; i++) {
            mean += results.take();
        }
        mean /= cnt;
        double t3 = System.nanoTime() / 1e6;
        System.out.printf(Locale.US, "ParallelMean3 time: size = %d cnt=%d >  t2-t1=%f t3-t1=%f mean=%f\n",
                array.length,
                cnt,
                t2 - t1,
                t3 - t1,
                mean);
        executor.shutdown();
    }

    static void main(String[] args) throws InterruptedException {
        initArray(128_000_000);
        System.out.print("\nTest1: \n");
        for (int cnt : new int[]{1, 2, 4, 8, 16, 32, 64, 128}) {
            results.clear();
            parallelMean1(cnt);
        }
        System.out.print("\nTest2: \n");
        for (int cnt : new int[]{1, 2, 4, 8, 16, 32, 64, 128}) {
            results.clear();
            parallelMean2(cnt);
        }
        System.out.print("\nTest3: \n");
        for (int cnt : new int[]{1, 2, 4, 8, 16, 32, 64, 128}) {
            results.clear();
            parallelMean3(cnt);
        }

    }

    static class MeanCalc extends Thread {
        private final int start;
        private final int end;
        double mean = 0;

        MeanCalc(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public void run() {
            for (int i = start; i < end; i++) {
                mean += array[i];
            }
            mean /= end - start;
            try {
                results.put(mean);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
//            System.out.printf(Locale.US,"%d-%d mean=%f\n",start,end,mean);
        }
    }

    static class MeanCalcOld extends Thread {
        private final int start;
        private final int end;
        double mean = 0;

        MeanCalcOld(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public void run() {
            for (int i = start; i < end; i++) {
                mean += array[i];
            }
            mean /= end - start;
        }
    }

}
