package service;

import javax.swing.*;
import java.awt.*;
import model.Cell;
import model.Island;

public class IslandWindow extends JFrame {
    private final Island island;
    private final JPanel gridPanel;

    public IslandWindow(Island island) {
        this.island = island;

        // Настройки окна
        setTitle("Симуляция Острова");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Создаем сетку под размеры  острова
        gridPanel = new JPanel(new GridLayout(island.getHeight(), island.getWidth()));

        add(gridPanel);
        updateMap(); // Первая отрисовка

        // Авторазмер окна и вывод на экран
        setSize(1280, 800);
        setLocationRelativeTo(null); // По центру экрана
        setVisible(true);
    }

    // Метод, который полностью перерисовывает карту
    public void updateMap() {
        SwingUtilities.invokeLater(() -> {
            gridPanel.removeAll(); // Очищаем старые данные

            long totalPredators = 0;
            long totalHerbivores = 0;

            for (int y = 0; y < island.getHeight(); y++) {
                for (int x = 0; x < island.getWidth(); x++) {
                    Cell cell = island.getCell(x, y);

                    long predatorsCount = cell.getAnimals().stream().filter(a -> a instanceof model.Predator).count();
                    long herbivoresCount = cell.getAnimals().stream().filter(a -> a instanceof model.Herbivore).count();

                    totalPredators += predatorsCount;
                    totalHerbivores += herbivoresCount;

                    // Основная панель клетки (Строгая сетка: 2 строки, 1 колонка)
                    JPanel cellView = new JPanel(new GridLayout(2, 1, 0, 0));
                    cellView.setBorder(BorderFactory.createLineBorder(new Color(225, 225, 230), 1));

                    // Строгий плоский дизайн фонов
                    if (predatorsCount > 0 && herbivoresCount > 0) {
                        cellView.setBackground(new Color(255, 240, 240)); // Мягкий красный (Битва)
                    } else if (cell.getGrass() > 0) {
                        cellView.setBackground(new Color(245, 252, 245)); // Мягкий зеленый (Еда)
                    } else {
                        cellView.setBackground(new Color(250, 250, 252)); // Нейтральный серый (Пусто)
                    }

                    // Современный строгий шрифт
                    Font mainFont = new Font("Segoe UI", Font.BOLD, 11);
                    Font grassFont = new Font("Segoe UI", Font.PLAIN, 10);

                    // --- ПЕРВАЯ СТРОКА: Животные бок о бок ---
                    JPanel animalsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 3, 1));
                    animalsPanel.setOpaque(false); // Чтобы просвечивал фон клетки

                    JLabel pLabel = new JLabel("P:" + predatorsCount);
                    pLabel.setFont(mainFont);
                    pLabel.setForeground(predatorsCount > 0 ? new Color(180, 40, 40) : new Color(170, 170, 175));

                    JLabel hLabel = new JLabel("H:" + herbivoresCount);
                    hLabel.setFont(mainFont);
                    hLabel.setForeground(herbivoresCount > 0 ? new Color(30, 120, 40) : new Color(170, 170, 175));

                    animalsPanel.add(pLabel);
                    animalsPanel.add(hLabel);

                    // --- ВТОРАЯ СТРОКА: Трава по центру ---
                    JLabel gLabel = new JLabel("Grass: " + String.format("%.0f", cell.getGrass()), SwingConstants.CENTER);
                    gLabel.setFont(grassFont);
                    gLabel.setForeground(new Color(110, 120, 110));

                    // Собираем клетку
                    cellView.add(animalsPanel);
                    cellView.add(gLabel);

                    gridPanel.add(cellView);
                }
            }

            // Общая информация в шапке
            setTitle(" 🐺 Хищники: " + totalPredators + "   |   🦌 Травоядные: " + totalHerbivores + "   |   Остров");

            gridPanel.revalidate();
            gridPanel.repaint();
        });
    }
}
