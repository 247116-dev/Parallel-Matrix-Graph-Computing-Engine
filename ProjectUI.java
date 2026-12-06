import javax.swing.*;
import java.awt.*;

public class ProjectUI extends JFrame {
    private long seqTime = 0;
    private long parTime = 0;
    private String chartTitle = "Run a benchmark to see comparison";

    public ProjectUI() {
        setTitle("Parallel Matrix & Graph Computing Engine");
        setSize(800, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 1. Top Controls
        JPanel topPanel = new JPanel();
        Integer[] sizes = {200, 400, 600, 800};
        JComboBox<Integer> sizeBox = new JComboBox<>(sizes);
        sizeBox.setSelectedItem(400);

        JSlider threadSlider = new JSlider(1, 8, 4);
        threadSlider.setMajorTickSpacing(1);
        threadSlider.setPaintTicks(true);
        threadSlider.setPaintLabels(true);

        JButton matrixBtn = new JButton("Run Matrix Benchmark");
        JButton graphBtn = new JButton("Run Graph BFS Benchmark");

        topPanel.add(new JLabel("Size:"));
        topPanel.add(sizeBox);
        topPanel.add(new JLabel("Threads:"));
        topPanel.add(threadSlider);
        topPanel.add(matrixBtn);
        topPanel.add(graphBtn);

        // 2. Visual Bar Chart Panel
        JPanel chartPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setFont(new Font("SansSerif", Font.BOLD, 14));
                g2.drawString(chartTitle, 260, 25);

                long max = Math.max(seqTime, Math.max(parTime, 1));
                int maxHeight = 160;
                int baseY = 210;

                int seqH = (int) ((seqTime * maxHeight) / max);
                int parH = (int) ((parTime * maxHeight) / max);

                g2.setColor(new Color(231, 76, 60));
                g2.fillRect(220, baseY - seqH, 100, seqH);
                g2.setColor(Color.BLACK);
                g2.drawString("Sequential: " + seqTime + " ms", 210, baseY + 20);

                g2.setColor(new Color(46, 204, 113));
                g2.fillRect(420, baseY - parH, 100, parH);
                g2.setColor(Color.BLACK);
                g2.drawString("Parallel: " + parTime + " ms", 415, baseY + 20);
            }
        };
        chartPanel.setPreferredSize(new Dimension(800, 250));
        chartPanel.setBackground(Color.WHITE);

        // 3. Output Logs
        JTextArea outputBox = new JTextArea(6, 60);
        outputBox.setEditable(false);
        outputBox.setFont(new Font("Monospaced", Font.PLAIN, 13));

        // Matrix Action
        matrixBtn.addActionListener(e -> {
            try {
                int size = (Integer) sizeBox.getSelectedItem();
                int threads = threadSlider.getValue();
                Matrix A = new Matrix(size, size);
                Matrix B = new Matrix(size, size);
                A.fillRandom();
                B.fillRandom();

                long t1 = System.currentTimeMillis();
                MatrixOperations.multiplySequential(A, B);
                seqTime = System.currentTimeMillis() - t1;

                long t2 = System.currentTimeMillis();
                MatrixOperations.multiplyParallel(A, B, threads);
                parTime = System.currentTimeMillis() - t2;

                double speedup = PerformanceMetrics.calculateSpeedup(seqTime, parTime);
                double eff = PerformanceMetrics.calculateEfficiency(speedup, threads);

                chartTitle = "Matrix " + size + "x" + size + " (" + threads + " Threads)";
                chartPanel.repaint();

                outputBox.append(String.format(
                    "Matrix %dx%d | Seq: %dms | Parallel: %dms | Speedup: %.2fx | Efficiency: %.1f%%\n",
                    size, size, seqTime, parTime, speedup, eff
                ));
            } catch (Exception ex) {
                outputBox.append("Error: " + ex.getMessage() + "\n");
            }
        });

        // Graph Action
        graphBtn.addActionListener(e -> {
            try {
                int nodes = (Integer) sizeBox.getSelectedItem() * 50;
                int threads = threadSlider.getValue();
                Graph g = new Graph(nodes);
                g.generateRandomEdges();

                long t1 = System.currentTimeMillis();
                GraphOperations.bfsSequential(g, 0);
                seqTime = System.currentTimeMillis() - t1;

                long t2 = System.currentTimeMillis();
                GraphOperations.bfsParallel(g, 0, threads);
                parTime = System.currentTimeMillis() - t2;

                chartTitle = "Graph BFS (" + nodes + " nodes, " + threads + " Threads)";
                chartPanel.repaint();

                outputBox.append(String.format(
                    "Graph (%d nodes) | Seq BFS: %dms | Parallel BFS: %dms\n",
                    nodes, seqTime, parTime
                ));
            } catch (Exception ex) {
                outputBox.append("Error: " + ex.getMessage() + "\n");
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(chartPanel, BorderLayout.CENTER);
        add(new JScrollPane(outputBox), BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProjectUI().setVisible(true));
    }
}