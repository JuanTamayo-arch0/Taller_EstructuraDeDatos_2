//Proyecto Creado en conjunto por: Juan Jose Tamayo Ospina (000193632) y Maria lucia Cadavid Martinez (000510397)
//Archivo desarrollado por Maria lucia Cadavid Martinez (000510397) y Juan Jose Tamayo Ospina (000193632)
//openjdk-22

import org.jfree.data.category.DefaultCategoryDataset;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MovieAppMain extends JFrame {

    //Desarrollado por Maria lucia Cadavid Martinez (000510397)

    public MovieAppMain() {

        //Crear la gui de la aplicacion

        ArrayList<ADTMovie> movie = new ArrayList<>();
        ReadDataLineByLine r = new ReadDataLineByLine();
        movie = r.ReadDataLineByLine("src/final_dataset.csv");

        setTitle("Programa TopM de películas");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(1, 3));
        topPanel.setBackground(new Color(255, 255, 255));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton animationButton = new JButton("Animación");
        JButton calcular = new JButton("Calcular");

        topPanel.add(animationButton);
        topPanel.add(calcular);

        // Panel izquierdo
        final JPanel[] leftPanel = {new JPanel()};
        leftPanel[0].setBorder(BorderFactory.createTitledBorder("Panel para gráficas"));

        // Panel derecho
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());

        JPanel topRightPanel = new JPanel();
        topRightPanel.setLayout(new GridLayout(1, 2));

        JTextField inputM = new JTextField("m");

        JComboBox<String> criteriaSelection = new JComboBox<>(new String[]{
                "Domestic Gross", "Foreign gross", "Worlwide gross", "Profit", "Profit margin",
                "Roi", "Pct foreign", "Pupularity", "Vote count", "Vote Average"
        });

        JComboBox<String> way = new JComboBox<>(new String[]{
                "Ascendente", "Descendente"
        });


        topRightPanel.add(inputM);
        topRightPanel.add(criteriaSelection);
        topRightPanel.add(way);

        JTextArea topMList = new JTextArea("Listas de los top M");
        JScrollPane scrollPane = new JScrollPane(topMList);
        topMList.setEditable(false);

        rightPanel.add(topRightPanel, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);


        // Agregar los paneles
        add(topPanel, BorderLayout.NORTH);
        add(leftPanel[0], BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        String message = "<html><body>" +
                "No es recomendable usar valores de 'm' mayores a 700 de forma ascendente, " +
                "ya que puede ocasionar problemas.<br>" +
                "Tampoco es recomendable usar valores de 'm' muy grandes, " +
                "ya que los títulos de las películas no se ven bien." +
                "Mil gracias por su comprension" +
                "</body></html>";
        JOptionPane.showMessageDialog(new JFrame(), message, "Error",
                JOptionPane.ERROR_MESSAGE);

        // Visibilidad
        setVisible(true);

        //Definiciones de las acciones al presionar algun bonton

        //Funcion a ejecutar luego de presionar el boton calcular

        ArrayList<ADTMovie> finalMovie = movie;
        calcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //Inicializar datos importantes

                boolean wayin = false;

                if (way.getSelectedItem() == "Ascendente") {
                    wayin = false;
                } else if (way.getSelectedItem() == "Descendente") {
                    wayin = true;
                }

                int m = 0;

                try {
                    m = Integer.parseInt(inputM.getText());
                } catch (Exception e1) {
                    String message = "\"Verifique los datos ingresados\"\n";
                    JOptionPane.showMessageDialog(new JFrame(), message, "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                //Todas las posibles opciones

                if (criteriaSelection.getSelectedItem() == "Domestic Gross") {

                    ArrayList<ADTMovie> topByDomesticGross = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.domesticgrosscomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByDomesticGross.size(); i++) {
                        ADTMovie movies = topByDomesticGross.get(i);
                        topMList.append((i + 1) + ". " + "Domestic Gross" + " of " + movies.match_key + ": " + movies.domestic_gross + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByDomesticGross) {
                        dataset.addValue(mo.domestic_gross, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Domestic Gross");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Foreign gross") {

                    ArrayList<ADTMovie> topByForeigngross = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.foreigngrosscomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByForeigngross.size(); i++) {
                        ADTMovie movies = topByForeigngross.get(i);
                        topMList.append((i + 1) + ". " + "Foreign gross" + " of " + movies.match_key + ": " + movies.foreign_gross + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByForeigngross) {
                        dataset.addValue(mo.foreign_gross, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Foreign gross");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Worlwide gross") {

                    ArrayList<ADTMovie> topByWorlwidegross = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.worldwidegrosscomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByWorlwidegross.size(); i++) {
                        ADTMovie movies = topByWorlwidegross.get(i);
                        topMList.append((i + 1) + ". " + "Worlwide gross" + " of " + movies.match_key + ": " + movies.worldwide_gross + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByWorlwidegross) {
                        dataset.addValue(mo.worldwide_gross, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Worlwide gross");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Profit") {

                    ArrayList<ADTMovie> topByProfit = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.profitcomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByProfit.size(); i++) {
                        ADTMovie movies = topByProfit.get(i);
                        topMList.append((i + 1) + ". " + "Profit" + " of " + movies.match_key + ": " + movies.profit + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByProfit) {
                        dataset.addValue(mo.profit, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Profit");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Profit margin") {

                    ArrayList<ADTMovie> topByProfitmargin = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.profitmargincomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByProfitmargin.size(); i++) {
                        ADTMovie movies = topByProfitmargin.get(i);
                        topMList.append((i + 1) + ". " + "Profit margin" + " of " + movies.match_key + ": " + movies.profit_margin + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByProfitmargin) {
                        dataset.addValue(mo.profit_margin, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Profit margin");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Roi") {

                    ArrayList<ADTMovie> topByRoi = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.roicomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByRoi.size(); i++) {
                        ADTMovie movies = topByRoi.get(i);
                        topMList.append((i + 1) + ". " + "Roi" + " of " + movies.match_key + ": " + movies.roi + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByRoi) {
                        dataset.addValue(mo.roi, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Roi");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Pct foreign") {

                    ArrayList<ADTMovie> topByPctforeign = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.pctforeigncomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByPctforeign.size(); i++) {
                        ADTMovie movies = topByPctforeign.get(i);
                        topMList.append((i + 1) + ". " + "Pct foreign" + " of " + movies.match_key + ": " + movies.pct_foreign + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByPctforeign) {
                        dataset.addValue(mo.pct_foreign, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Pct foreign");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Pupularity") {

                    ArrayList<ADTMovie> topByPupularity = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.popularitycomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByPupularity.size(); i++) {
                        ADTMovie movies = topByPupularity.get(i);
                        topMList.append((i + 1) + ". " + "Pupularity" + " of " + movies.match_key + ": " + movies.popularity + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByPupularity) {
                        dataset.addValue(mo.popularity, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Pupularity");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Vote count") {

                    ArrayList<ADTMovie> topVotecount = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.votecountcomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topVotecount.size(); i++) {
                        ADTMovie movies = topVotecount.get(i);
                        topMList.append((i + 1) + ". " + "Vote count" + " of " + movies.match_key + ": " + movies.vote_count + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topVotecount) {
                        dataset.addValue(mo.vote_count, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Vote count");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                } else if (criteriaSelection.getSelectedItem() == "Vote Average") {

                    ArrayList<ADTMovie> topByVoteAverage = ADTMovie.SortByDesAscWay(finalMovie, m, new Comparators.voteaverangecomparator(), wayin);

                    topMList.setText("");
                    topMList.append("Listas de los top M en orden descendente \n");

                    for (int i = 0; i < topByVoteAverage.size(); i++) {
                        ADTMovie movies = topByVoteAverage.get(i);
                        topMList.append((i + 1) + ". " + "Vote Average" + " of " + movies.match_key + ": " + movies.vote_averange + "\n");
                    }

                    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                    for (ADTMovie mo : topByVoteAverage) {
                        dataset.addValue(mo.vote_averange, "Movies", mo.title);
                    }
                    JScrollPane chartPanel = Charts.createChartPanel(dataset, "Vote Average");
                    leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                }
            }
        });

        //Desarrollado por Juan Jose Tamayo Ospina (000193632)

        //Funcion a ejecutar luego de presionar el boton calcular

        ArrayList<ADTMovie> finalMovie1 = movie;
        animationButton.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {

                //Inicializar variables de importancia

                int m = 0;
                int anoI = 0, mesI = 0, anoF = 0, mesF = 0;

                try {
                    anoI = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ano de inicio de la animacion"));
                    mesI = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de inicio de la animacion"));
                    anoF = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ano de final de la animacion"));
                    mesF = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de final de la animacion"));
                } catch (Exception e1) {
                    String message = "\"Verifique los datos ingresados\"\n";
                    JOptionPane.showMessageDialog(new JFrame(), message, "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean wayin;

                if (way.getSelectedItem() == "Descendente") {
                    wayin = true;
                } else if (way.getSelectedItem() == "Ascendente") {
                    wayin = false;
                } else {
                    wayin = false;
                }

                try {
                    m = Integer.parseInt(inputM.getText());
                } catch (Exception e1) {
                    String message = "\"Verifique los datos ingresados\"\n";
                    JOptionPane.showMessageDialog(new JFrame(), message, "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                animationButton.setEnabled(false);

                //Desarrollo de todas las posibilidades

                if (criteriaSelection.getSelectedItem() == "Domestic Gross") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};


                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.domesticgrosscomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");



                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Domestic Gross" + " of " + movies.match_key + ": " + movies.domestic_gross + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.domestic_gross, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by domestic gross: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Foreign gross") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.foreigngrosscomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Foreign gross" + " of " + movies.match_key + ": " + movies.foreign_gross + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.foreign_gross, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by foreign gross: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Worlwide gross") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.worldwidegrosscomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Worlwide gross" + " of " + movies.match_key + ": " + movies.worldwide_gross + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.worldwide_gross, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by worlwide gross: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Profit") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.profitcomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Profit" + " of " + movies.match_key + ": " + movies.profit + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.profit, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by Profit: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Profit margin") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};



                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.profitmargincomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Profit margin" + " of " + movies.match_key + ": " + movies.profit_margin + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.profit_margin, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by profit margin: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Roi") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.roicomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Roi" + " of " + movies.match_key + ": " + movies.roi + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.roi, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by Roi: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Pct foreign") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.pctforeigncomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Pct foreign" + " of " + movies.match_key + ": " + movies.pct_foreign + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.pct_foreign, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by Pct foreign: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Pupularity") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.popularitycomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Pupularity" + " of " + movies.match_key + ": " + movies.popularity + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.popularity, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by Pupularity: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Vote count") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.votecountcomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Vote count" + " of " + movies.match_key + ": " + movies.vote_count + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.vote_count, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by Vote count: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                } else if (criteriaSelection.getSelectedItem() == "Vote Average") {

                    final ArrayList<ADTMovie>[] sortedList = new ArrayList[]{new ArrayList<>()};

                    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

                    final int[] yearI = {anoI};
                    final int[] monthI = {mesI};
                    final int[] yearf = {anoF};
                    final int[] monthf = {mesF};

                    scheduler.scheduleAtFixedRate(() -> {
                        if (yearI[0] >= yearf[0] && monthI[0] >= monthf[0]) {
                            scheduler.shutdown();
                            animationButton.setEnabled(true);
                            return;
                        }

                        ArrayList<ADTMovie> temp;
                        temp = ADTMovie.getMovieByMonthYear(finalMovie1, yearI[0], monthI[0]);
                        sortedList[0].addAll(temp);
                        sortedList[0] = ADTMovie.SortByDesAscWay(sortedList[0], 10, new Comparators.voteaverangecomparator(), wayin);

                        topMList.setText("");
                        topMList.append("Listas de los top M en orden descendente \n");

                        for (int i = 0; i < sortedList[0].size(); i++) {
                            ADTMovie movies = sortedList[0].get(i);
                            topMList.append((i + 1) + ". " + "Vote Average" + " of " + movies.match_key + ": " + movies.vote_averange + "\n");
                        }

                        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                        for (ADTMovie mo : sortedList[0]) {
                            dataset.addValue(mo.vote_averange, "Movies", mo.title);
                        }

                        JScrollPane chartPanel = Charts.createChartPanel(dataset, "Top by Vote Average: " + yearI[0] + "-" + monthI[0]);
                        leftPanel[0] = Charts.clearaddpanel(leftPanel[0], chartPanel);

                        // Actualizar el mes y el año
                        monthI[0]++;
                        if (monthI[0] > 12) {
                            monthI[0] = 1;
                            yearI[0]++;
                        }
                    }, 0, 2, TimeUnit.SECONDS);  // Inicialmente se ejecuta inmediatamente y luego cada 5 segundos

                }

            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MovieAppMain::new);
    }


}
