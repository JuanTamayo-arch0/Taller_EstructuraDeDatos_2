//Proyecto Creado en conjunto por: Juan Jose Tamayo Ospina (000193632) y Maria lucia Cadavid Martinez (000510397)
//Archivo desarrollado por Juan Jose Tamayo Ospina (000193632)
//openjdk-22

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import javax.swing.*;
import java.awt.*;

public class Charts {

    //Metodo para crear el panel con el grafico de barras

    public static JScrollPane createChartPanel(DefaultCategoryDataset dataset, String title) {

        JFreeChart chart = createChart(dataset, title); // Crea el gráfico
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(1900, 1000));
        JScrollPane scrollPane = new JScrollPane(chartPanel);
        scrollPane.setPreferredSize(new Dimension(1900, 1000));
        return scrollPane; // Retorna el panel con el gráfico.

    }

    //Metodo para crear el grafico de barras

    private static JFreeChart createChart(DefaultCategoryDataset movies, String title) {

        return ChartFactory.createBarChart(
                "Top Movies by " + title, // Titulo
                "Movies",              // X-Axis Label
                title,               // Y-Axis Label
                movies,
                org.jfree.chart.plot.PlotOrientation.HORIZONTAL,
                true,
                true,
                false
        );

    }

    //Metodo para quitar el grafico de barras y agregar una nuevo

    public static JPanel clearaddpanel(JPanel panel, JScrollPane chartpanel) {
        panel.removeAll();
        panel.add(chartpanel, BorderLayout.CENTER);
        panel.revalidate();
        panel.repaint();
        return panel;
    }

}
