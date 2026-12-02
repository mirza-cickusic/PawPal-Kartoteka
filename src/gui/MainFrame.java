package gui;

import model.Dog;
import service.DogService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MainFrame extends JFrame {

    private static final Color DARK_GREEN = new Color(31, 78, 65);
    private static final Color GREEN = new Color(54, 125, 98);
    private static final Color LIGHT_GREEN = new Color(230, 242, 235);
    private static final Color BACKGROUND = new Color(246, 248, 247);
    private static final Color TEXT_COLOR = new Color(45, 55, 50);
    private static final Color BORDER_COLOR = new Color(220, 228, 223);

    private JTable dogTable;
    private DefaultTableModel tableModel;

    private JTextField nameField;
    private JTextField ageField;
    private JTextField breedField;

    private JComboBox<String> statusBox;
    private JComboBox<String> sizeBox;

    private JLabel totalLabel;
    private JLabel adoptedLabel;
    private JLabel treatmentLabel;

    private DogService dogService;

    public MainFrame() {

        dogService = new DogService();

        setTitle("PawPal - Kartoteka pasa");
        setSize(1250, 780);
        setMinimumSize(new Dimension(1050, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(22, 25, 22, 25));

        // ZAGLAVLJE

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(DARK_GREEN);
        headerPanel.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel titleLabel = new JLabel("PawPal");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Kartoteka i evidencija pasa");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(220, 235, 226));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        // STATISTIČKE KARTICE

        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        statsPanel.setOpaque(false);

        totalLabel = new JLabel("0");
        adoptedLabel = new JLabel("0");
        treatmentLabel = new JLabel("0");

        statsPanel.add(createStatCard("Ukupno pasa", totalLabel));
        statsPanel.add(createStatCard("Udomljeni", adoptedLabel));
        statsPanel.add(createStatCard("Na liječenju", treatmentLabel));

        JPanel topPanel = new JPanel(new BorderLayout(0, 15));
        topPanel.setOpaque(false);
        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(statsPanel, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // TABELA PASA

        String[] columns = {
                "ID", "Ime psa", "Dob", "Pasmina", "Status", "Veličina"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        dogTable = new JTable(tableModel);
        dogTable.setRowHeight(38);
        dogTable.setFont(new Font("Arial", Font.PLAIN, 14));
        dogTable.setForeground(TEXT_COLOR);
        dogTable.setBackground(Color.WHITE);
        dogTable.setSelectionBackground(LIGHT_GREEN);
        dogTable.setSelectionForeground(DARK_GREEN);
        dogTable.setGridColor(BORDER_COLOR);
        dogTable.setShowVerticalLines(false);
        dogTable.setShowHorizontalLines(true);
        dogTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dogTable.setFillsViewportHeight(true);

        dogTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );
        dogTable.getTableHeader().setBackground(LIGHT_GREEN);
        dogTable.getTableHeader().setForeground(DARK_GREEN);
        dogTable.getTableHeader().setPreferredSize(
                new Dimension(0, 42)
        );

        // ID ostaje u modelu, ali se uklanja iz vidljive tabele.

        dogTable.removeColumn(
                dogTable.getColumnModel().getColumn(0)
        );

        // BOJENJE STATUSA

        styleStatusColumn();

        JScrollPane scrollPane = new JScrollPane(dogTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER_COLOR)
        );
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel tableTitle = new JLabel("Evidencija pasa");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 19));
        tableTitle.setForeground(DARK_GREEN);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // FORMA ZA UNOS

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(20, 18, 20, 18));
        formPanel.setPreferredSize(new Dimension(270, 0));

        JLabel formTitle = new JLabel("Podaci o psu");
        formTitle.setFont(new Font("Arial", Font.BOLD, 19));
        formTitle.setForeground(DARK_GREEN);
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = new JTextField();
        ageField = new JTextField();
        breedField = new JTextField();

        statusBox = new JComboBox<>(new String[]{
                "U skloništu",
                "Udomljen",
                "Na liječenju"
        });

        sizeBox = new JComboBox<>(new String[]{
                "Mali",
                "Srednji",
                "Veliki"
        });

        styleTextField(nameField);
        styleTextField(ageField);
        styleTextField(breedField);

        styleComboBox(statusBox);
        styleComboBox(sizeBox);

        formPanel.add(formTitle);
        formPanel.add(Box.createVerticalStrut(22));

        addFormField(formPanel, "Ime psa", nameField);
        addFormField(formPanel, "Dob", ageField);
        addFormField(formPanel, "Pasmina", breedField);
        addFormField(formPanel, "Status", statusBox);
        addFormField(formPanel, "Veličina", sizeBox);

        JPanel centerPanel = new JPanel(new BorderLayout(18, 0));
        centerPanel.setOpaque(false);
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        centerPanel.add(formPanel, BorderLayout.EAST);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // DUGMAD

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 5)
        );
        buttonPanel.setOpaque(false);

        JButton addButton = createButton("Upiši psa", GREEN);
        JButton updateButton = createButton("Ažuriraj", DARK_GREEN);
        JButton deleteButton = createButton(
                "Briši", new Color(190, 75, 70)
        );
        JButton adoptButton = createButton("Udomi psa", GREEN);
        JButton refreshButton = createButton(
                "Osvježi", new Color(90, 105, 100)
        );
        JButton exportButton = createButton(
                "Export", new Color(65, 105, 145)
        );

        addButton.addActionListener(e -> addDog());
        updateButton.addActionListener(e -> updateDog());
        deleteButton.addActionListener(e -> deleteDog());
        adoptButton.addActionListener(e -> adoptDog());
        refreshButton.addActionListener(e -> loadDogs());
        exportButton.addActionListener(e -> exportDogs());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(adoptButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(exportButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // ODABIR PSA U TABELI

        dogTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = dogTable.getSelectedRow();

                if (selectedRow != -1) {

                    int modelRow =
                            dogTable.convertRowIndexToModel(selectedRow);

                    nameField.setText(
                            tableModel.getValueAt(modelRow, 1).toString()
                    );

                    ageField.setText(
                            tableModel.getValueAt(modelRow, 2).toString()
                    );

                    breedField.setText(
                            tableModel.getValueAt(modelRow, 3).toString()
                    );

                    statusBox.setSelectedItem(
                            tableModel.getValueAt(modelRow, 4).toString()
                    );

                    sizeBox.setSelectedItem(
                            tableModel.getValueAt(modelRow, 5).toString()
                    );
                }
            }
        });

        loadDogs();

        setVisible(true);
    }

    // BOJENJE STATUSA U TABELI

    private void styleStatusColumn() {

        dogTable.getColumnModel().getColumn(3)
                .setCellRenderer(new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table,
                            Object value,
                            boolean isSelected,
                            boolean hasFocus,
                            int row,
                            int column) {

                        JLabel label = (JLabel)
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        label.setHorizontalAlignment(SwingConstants.CENTER);
                        label.setOpaque(true);

                        if (isSelected) {
                            label.setBackground(LIGHT_GREEN);
                            label.setForeground(DARK_GREEN);

                        } else if ("U skloništu".equals(value)) {
                            label.setBackground(new Color(255, 239, 213));
                            label.setForeground(new Color(160, 95, 20));

                        } else if ("Udomljen".equals(value)) {
                            label.setBackground(new Color(220, 242, 226));
                            label.setForeground(new Color(35, 115, 65));

                        } else if ("Na liječenju".equals(value)) {
                            label.setBackground(new Color(250, 225, 225));
                            label.setForeground(new Color(170, 55, 55));

                        } else {
                            label.setBackground(Color.WHITE);
                            label.setForeground(TEXT_COLOR);
                        }

                        return label;
                    }
                });
    }

    // STATISTIČKA KARTICA

    private JPanel createStatCard(String title, JLabel valueLabel) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(12, 18, 12, 18)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        titleLabel.setForeground(Color.GRAY);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 25));
        valueLabel.setForeground(DARK_GREEN);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(valueLabel);

        return card;
    }

    // IZGLED POLJA

    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(220, 38));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(5, 10, 5, 10)
        ));
    }

    private void styleComboBox(JComboBox<String> comboBox) {

        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        comboBox.setBackground(Color.WHITE);
        comboBox.setPreferredSize(new Dimension(220, 38));
        comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
    }

    private void addFormField(
            JPanel panel,
            String labelText,
            JComponent component
    ) {

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(TEXT_COLOR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        component.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(6));
        panel.add(component);
        panel.add(Box.createVerticalStrut(16));
    }

    // IZGLED DUGMADI

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                Color buttonColor = getModel().isRollover()
                        ? color.brighter()
                        : color;

                g2.setColor(buttonColor);
                g2.fillRoundRect(
                        0, 0,
                        getWidth(), getHeight(),
                        16, 16
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(125, 42));
        button.setBorder(new EmptyBorder(5, 12, 5, 12));

        return button;
    }

    // PRIKAZ PASA

    private void loadDogs() {

        tableModel.setRowCount(0);

        List<Dog> dogs = dogService.getAllDogs();

        for (Dog dog : dogs) {

            tableModel.addRow(new Object[]{
                    dog.getId(),
                    dog.getName(),
                    dog.getAge(),
                    dog.getBreed(),
                    dog.getStatus(),
                    dog.getSize()
            });
        }

        updateStatistics(dogs);
    }

    // AŽURIRANJE STATISTIKE

    private void updateStatistics(List<Dog> dogs) {

        int adopted = 0;
        int treatment = 0;

        for (Dog dog : dogs) {

            if (dog.getStatus().equals("Udomljen")) {
                adopted++;
            }

            if (dog.getStatus().equals("Na liječenju")) {
                treatment++;
            }
        }

        totalLabel.setText(String.valueOf(dogs.size()));
        adoptedLabel.setText(String.valueOf(adopted));
        treatmentLabel.setText(String.valueOf(treatment));
    }

    // DODAVANJE PSA

    private void addDog() {

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String breed = breedField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty() || breed.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Popunite sva obavezna polja!"
            );
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageText);

            if (age < 0) {
                JOptionPane.showMessageDialog(
                        this, "Dob ne može biti negativan broj!"
                );
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Dob mora biti broj!"
            );
            return;
        }

        Dog dog = new Dog(
                null,
                name,
                age,
                breed,
                statusBox.getSelectedItem().toString(),
                sizeBox.getSelectedItem().toString()
        );

        dogService.addDog(dog);

        loadDogs();
        clearFields();

        JOptionPane.showMessageDialog(
                this, "Pas je uspješno upisan!"
        );
    }

    // AŽURIRANJE PSA

    private void updateDog() {

        int selectedRow = dogTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Prvo odaberite psa iz tabele!"
            );
            return;
        }

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String breed = breedField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty() || breed.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Popunite sva obavezna polja!"
            );
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageText);

            if (age < 0) {
                JOptionPane.showMessageDialog(
                        this, "Dob ne može biti negativan broj!"
                );
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Dob mora biti broj!"
            );
            return;
        }

        int modelRow = dogTable.convertRowIndexToModel(selectedRow);

        String id = tableModel.getValueAt(modelRow, 0).toString();

        Dog dog = new Dog(
                id,
                name,
                age,
                breed,
                statusBox.getSelectedItem().toString(),
                sizeBox.getSelectedItem().toString()
        );

        dogService.updateDog(dog);

        loadDogs();
        clearFields();

        JOptionPane.showMessageDialog(
                this, "Podaci o psu su uspješno ažurirani!"
        );
    }

    // BRISANJE PSA

    private void deleteDog() {

        int selectedRow = dogTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Prvo odaberite psa kojeg želite izbrisati!"
            );
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Jeste li sigurni da želite izbrisati ovaj karton?",
                "Potvrda brisanja",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            int modelRow = dogTable.convertRowIndexToModel(selectedRow);

            String id = tableModel.getValueAt(modelRow, 0).toString();

            dogService.deleteDog(id);

            loadDogs();
            clearFields();

            JOptionPane.showMessageDialog(
                    this, "Karton psa je uspješno izbrisan!"
            );
        }
    }

    // UDOMLJAVANJE PSA

    private void adoptDog() {

        int selectedRow = dogTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Prvo odaberite psa kojeg želite udomiti!"
            );
            return;
        }

        int modelRow = dogTable.convertRowIndexToModel(selectedRow);

        String id = tableModel.getValueAt(modelRow, 0).toString();
        String name = tableModel.getValueAt(modelRow, 1).toString();
        String status = tableModel.getValueAt(modelRow, 4).toString();

        if (status.equals("Udomljen")) {
            JOptionPane.showMessageDialog(
                    this, "Ovaj pas je već udomljen!"
            );
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Da li ste sigurni da želite udomiti psa " + name + "?",
                "Potvrda udomljavanja",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            dogService.adoptDog(id);

            loadDogs();
            clearFields();

            JOptionPane.showMessageDialog(
                    this,
                    "Pas " + name + " je uspješno udomljen!"
            );
        }
    }

    // EXPORT PODATAKA

    private void exportDogs() {

        List<Dog> dogs = dogService.getAllDogs();

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Sačuvaj podatke o psima");
        fileChooser.setSelectedFile(
                new java.io.File("PawPal_izvjestaj.txt")
        );

        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            Path filePath = fileChooser.getSelectedFile().toPath();

            if (!filePath.toString().toLowerCase().endsWith(".txt")) {
                filePath = filePath.resolveSibling(
                        filePath.getFileName().toString() + ".txt"
                );
            }

            Map<String, Integer> statusCounts = new LinkedHashMap<>();
            Map<String, Integer> sizeCounts = new LinkedHashMap<>();

            statusCounts.put("U skloništu", 0);
            statusCounts.put("Udomljen", 0);
            statusCounts.put("Na liječenju", 0);

            sizeCounts.put("Mali", 0);
            sizeCounts.put("Srednji", 0);
            sizeCounts.put("Veliki", 0);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    filePath,
                    StandardCharsets.UTF_8
            )) {

                writer.write("PAWPAL KARTOTEKA - IZVJESTAJ");
                writer.newLine();
                writer.write("========================================");
                writer.newLine();
                writer.newLine();

                writer.write("PODACI O PSIMA");
                writer.newLine();
                writer.write("----------------------------------------");
                writer.newLine();

                for (Dog dog : dogs) {

                    // ID se ne prikazuje u izvještaju.

                    writer.write("Ime: " + dog.getName());
                    writer.newLine();
                    writer.write("Dob: " + dog.getAge());
                    writer.newLine();
                    writer.write("Pasmina: " + dog.getBreed());
                    writer.newLine();
                    writer.write("Status: " + dog.getStatus());
                    writer.newLine();
                    writer.write("Veličina: " + dog.getSize());
                    writer.newLine();
                    writer.write("----------------------------------------");
                    writer.newLine();

                    statusCounts.put(
                            dog.getStatus(),
                            statusCounts.getOrDefault(dog.getStatus(), 0) + 1
                    );

                    sizeCounts.put(
                            dog.getSize(),
                            sizeCounts.getOrDefault(dog.getSize(), 0) + 1
                    );
                }

                writer.newLine();
                writer.write("STATISTICKI PREGLED");
                writer.newLine();
                writer.write("========================================");
                writer.newLine();

                writer.write("Ukupan broj pasa: " + dogs.size());
                writer.newLine();
                writer.newLine();

                writer.write("BROJ PASA PREMA STATUSU:");
                writer.newLine();

                for (Map.Entry<String, Integer> entry : statusCounts.entrySet()) {
                    writer.write(entry.getKey() + ": " + entry.getValue());
                    writer.newLine();
                }

                writer.newLine();
                writer.write("BROJ PASA PREMA VELICINI:");
                writer.newLine();

                for (Map.Entry<String, Integer> entry : sizeCounts.entrySet()) {
                    writer.write(entry.getKey() + ": " + entry.getValue());
                    writer.newLine();
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Podaci su uspješno izvezeni u TXT datoteku!"
                );

            } catch (IOException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Greška prilikom izvoza: " + e.getMessage()
                );
            }
        }
    }

    // ČIŠĆENJE POLJA

    private void clearFields() {

        nameField.setText("");
        ageField.setText("");
        breedField.setText("");

        statusBox.setSelectedIndex(0);
        sizeBox.setSelectedIndex(0);

        dogTable.clearSelection();
    }
}