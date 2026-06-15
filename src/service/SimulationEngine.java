package service;

import model.animals.TickCounters;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;


public class SimulationEngine {
    private IslandWindow window;
    private final LifeCycle lifeCycle;
    private ScheduledFuture<?> handle;
    private int tactCount = 0;


    public SimulationEngine(LifeCycle lifeCycle) {
        this.lifeCycle = lifeCycle;
    }

    private final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread thread = new Thread(r, "Поток запуска симуляции");
        return thread;
    });

    public void start() {
        this.window = new IslandWindow(lifeCycle.island);
        System.out.println("Поток запущен");
        // 2. ИСПРАВЛЕНО: Передаем ссылку на метод runSimulationStep, который считает такты
        handle = scheduledExecutorService.scheduleAtFixedRate(this::runSimulationStep, 0, 500L, TimeUnit.MILLISECONDS);
    }

    private void runSimulationStep() {
        try {
            tactCount++; // Увеличиваем счетчик при каждом запуске
            System.out.println("\n ТАКТ ВРЕМЕНИ №" + tactCount + " ");

            TickCounters.reset();
            lifeCycle.runTuck();
            PrintStatistic.print();
            if (window != null) {
                window.updateMap();
            }
            // Проверяем, наступил ли 20-й такт
            // можно поставить любое кол-во тактов, чтобы увеличить или уменьшить жизнь острова
            if (tactCount >= 30) {
                System.out.println("Симуляция успешно завершена: достигнут лимит в 30 тактов.");
                handle.cancel(false); // Останавливаем бесконечные повторы задачи
                stop();               // Полностью выключаем пул потоков
            }

        } catch (Exception e) {

            System.err.println("Критическая ошибка во время симуляции на такте " + tactCount);
            e.printStackTrace();

            if (handle != null) {
                handle.cancel(false);
            }
            stop();
        }
    }

    public void stop() {
        scheduledExecutorService.shutdown();
    }
}
