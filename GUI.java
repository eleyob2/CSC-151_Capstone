import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

/**
 * Swing interface for managing a user profile and logging strength and cardio workouts.
 * Workout data is saved through the project's {@link Saveable} and {@link SaveDataManager} APIs.
 *
 * <p>Made by AI.</p>
 * @author Elnatan Teaghes, AI - Created with the help of ChatGPT
 */
public class GUI implements ActionListener {
    private static final Color BACKGROUND = new Color(248, 247, 250);
    private static final Color SURFACE = Color.WHITE;
    private static final Color INK = new Color(0x2D, 0x2A, 0x32);
    private static final Color MUTED = new Color(0x76, 0x72, 0x7D);
    private static final Color PURPLE = new Color(0x6C, 0x4C, 0xD8);
    private static final Color PURPLE_LIGHT = new Color(0xF0, 0xEC, 0xFC);

    private final JLabel countLabel;
    private final JLabel greetingLabel;
    private final DefaultListModel<String> workoutListModel;
    private final JButton logButton;
    private User user;

    /** Creates and displays the workout tracker window. */
    public GUI() {
        JFrame frame = new JFrame("Workout Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(700, 560));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);
        root.setBorder(new EmptyBorder(28, 42, 28, 42));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel brand = new JLabel("WRKT Routine");
        brand.setFont(new Font("SansSerif", Font.BOLD, 13));
        brand.setForeground(PURPLE);
        JButton profileButton = new JButton("Edit profile");
        styleSecondaryButton(profileButton);
        profileButton.addActionListener(event -> editProfile());
        header.add(brand, BorderLayout.WEST);
        header.add(profileButton, BorderLayout.EAST);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(34, 0, 0, 0));

        JLabel eyebrow = new JLabel("A LITTLE PROGRESS ADDS UP");
        eyebrow.setFont(new Font("SansSerif", Font.BOLD, 11));
        eyebrow.setForeground(PURPLE);
        greetingLabel = new JLabel("Make today count.");
        greetingLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        greetingLabel.setForeground(INK);
        JLabel subtitle = new JLabel("Log strength and cardio sessions, then review your saved activity.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);

        content.add(eyebrow);
        content.add(Box.createVerticalStrut(9));
        content.add(greetingLabel);
        content.add(Box.createVerticalStrut(7));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(24));

        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xE9, 0xE6, 0xED)),
                new EmptyBorder(20, 22, 20, 22)));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel activityTitle = new JLabel("Your activity");
        activityTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        activityTitle.setForeground(INK);
        countLabel = new JLabel("0 workouts logged");
        countLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        countLabel.setForeground(PURPLE);
        JPanel activityHeader = new JPanel(new BorderLayout());
        activityHeader.setOpaque(false);
        activityHeader.add(activityTitle, BorderLayout.WEST);
        activityHeader.add(countLabel, BorderLayout.EAST);

        workoutListModel = new DefaultListModel<>();
        JList<String> workoutList = new JList<>(workoutListModel);
        workoutList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        workoutList.setForeground(INK);
        workoutList.setBackground(SURFACE);
        workoutList.setSelectionBackground(PURPLE_LIGHT);
        workoutList.setVisibleRowCount(6);
        JScrollPane scrollPane = new JScrollPane(workoutList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0xEE, 0xEC, 0xF0)));
        scrollPane.getViewport().setBackground(SURFACE);

        logButton = new JButton("Log a workout");
        logButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        logButton.setForeground(Color.WHITE);
        logButton.setBackground(PURPLE);
        logButton.setFocusPainted(false);
        logButton.setBorderPainted(false);
        logButton.setOpaque(true);
        logButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logButton.setBorder(new EmptyBorder(11, 18, 11, 18));
        logButton.addActionListener(this);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        JLabel aiCredit = new JLabel("GUI made by AI");
        aiCredit.setFont(new Font("SansSerif", Font.PLAIN, 11));
        aiCredit.setForeground(MUTED);
        footer.add(aiCredit, BorderLayout.WEST);
        footer.add(logButton, BorderLayout.EAST);

        card.add(activityHeader, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        content.add(card);
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        frame.setContentPane(root);

        refreshWorkoutList();
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        loadOrCreateProfile();
    }

    /** Starts the GUI on Swing's event dispatch thread. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GUI::new);
    }

    /** Prompts for workout type and opens its matching entry form. */
    @Override
    public void actionPerformed(ActionEvent event) {
        Object[] choices = {"Strength", "Cardio", "Cancel"};
        int choice = JOptionPane.showOptionDialog(null, "What kind of workout did you do?",
                "Log a workout", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, choices, choices[0]);
        if (choice == 0) {
            logStrengthWorkout();
        } else if (choice == 1) {
            logCardioWorkout();
        }
    }

    /** Shows and validates the strength workout form before saving the workout. */
    private void logStrengthWorkout() {
        JTextField exercise = new JTextField(16);
        JTextField reps = new JTextField("10", 6);
        JTextField sets = new JTextField("3", 6);
        JTextField weight = new JTextField("0", 6);
        JComboBox<Integer> difficulty = new JComboBox<>(new Integer[] {1, 2, 3, 4, 5});
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        addFormRow(form, "Exercise", exercise);
        addFormRow(form, "Difficulty (1-5)", difficulty);
        addFormRow(form, "Repetitions", reps);
        addFormRow(form, "Sets", sets);
        addFormRow(form, "Weight", weight);

        if (JOptionPane.showConfirmDialog(null, form, "Log strength workout",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            String name = exercise.getText().trim();
            int repCount = parseInteger(reps, "Repetitions", 1);
            int setCount = parseInteger(sets, "Sets", 1);
            int weightValue = parseInteger(weight, "Weight", 0);
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Enter an exercise name.");
            }
            StrengthWorkout workout = new StrengthWorkout(name, (Integer) difficulty.getSelectedItem(),
                    new GregorianCalendar(), repCount, setCount, weightValue);
            saveWorkout(workout);
        } catch (IllegalArgumentException exception) {
            showInputError(exception.getMessage());
        }
    }

    /** Shows and validates the cardio workout form before saving the workout. */
    private void logCardioWorkout() {
        JTextField exercise = new JTextField(16);
        JTextField speed = new JTextField("0", 6);
        JTextField incline = new JTextField("0", 6);
        JComboBox<Integer> difficulty = new JComboBox<>(new Integer[] {1, 2, 3, 4, 5});
        JComboBox<Integer> intensity = new JComboBox<>(new Integer[] {1, 2, 3, 4, 5});
        JComboBox<Integer> effort = new JComboBox<>(new Integer[] {1, 2, 3, 4, 5});
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        addFormRow(form, "Exercise", exercise);
        addFormRow(form, "Difficulty (1-5)", difficulty);
        addFormRow(form, "Speed", speed);
        addFormRow(form, "Incline", incline);
        addFormRow(form, "Intensity (1-5)", intensity);
        addFormRow(form, "Effort (1-5)", effort);

        if (JOptionPane.showConfirmDialog(null, form, "Log cardio workout",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            String name = exercise.getText().trim();
            int speedValue = parseInteger(speed, "Speed", 0);
            int inclineValue = parseInteger(incline, "Incline", 0);
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Enter an exercise name.");
            }
            CardioWorkout workout = new CardioWorkout(name, (Integer) difficulty.getSelectedItem(),
                    new GregorianCalendar(), speedValue, inclineValue,
                    (Integer) intensity.getSelectedItem(), (Integer) effort.getSelectedItem());
            saveWorkout(workout);
        } catch (IllegalArgumentException exception) {
            showInputError(exception.getMessage());
        }
    }

    /** Saves a workout and refreshes the history list. */
    private void saveWorkout(Workout workout) {
        try {
            workout.save();
            refreshWorkoutList();
            JOptionPane.showMessageDialog(null, "Workout saved.", "Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException exception) {
            JOptionPane.showMessageDialog(null, exception.getMessage(), "Save failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Loads a saved user profile or collects a profile on the first launch. */
    private void loadOrCreateProfile() {
        File userFile = new File("userData.wrkt");
        if (userFile.isFile()) {
            Object[] data = SaveDataManager.readSaveData(userFile.getName());
            if (data.length >= 3) {
                try {
                    user = new User(data[0].toString(), Double.parseDouble(data[1].toString()),
                            Double.parseDouble(data[2].toString()));
                    updateGreeting();
                    return;
                } catch (NumberFormatException exception) {
                    JOptionPane.showMessageDialog(null, "The saved profile could not be read. Please enter it again.",
                            "Profile", JOptionPane.WARNING_MESSAGE);
                }
            }
        }
        editProfile();
    }

    /** Opens a profile form and saves the entered name, weight, and height. */
    private void editProfile() {
        JTextField name = new JTextField(user == null ? "" : user.getName(), 16);
        JTextField weight = new JTextField(user == null ? "" : String.valueOf(user.getWeight()), 8);
        JTextField height = new JTextField(user == null ? "" : String.valueOf(user.getHeight()), 8);
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        addFormRow(form, "Name", name);
        addFormRow(form, "Weight (kg)", weight);
        addFormRow(form, "Height (cm)", height);
        if (JOptionPane.showConfirmDialog(null, form, "Your profile",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            String profileName = name.getText().trim();
            double profileWeight = Double.parseDouble(weight.getText().trim());
            double profileHeight = Double.parseDouble(height.getText().trim());
            if (profileName.isEmpty() || profileWeight <= 0 || profileHeight <= 0) {
                throw new IllegalArgumentException("Enter a name and positive weight and height values.");
            }
            user = new User(profileName, profileWeight, profileHeight);
            user.save();
            updateGreeting();
        } catch (NumberFormatException exception) {
            showInputError("Weight and height must be numbers.");
        } catch (IllegalArgumentException exception) {
            showInputError(exception.getMessage());
        } catch (IllegalStateException exception) {
            JOptionPane.showMessageDialog(null, exception.getMessage(), "Save failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Updates the greeting to use the active profile name. */
    private void updateGreeting() {
        greetingLabel.setText("Welcome back, " + user.getName() + ".");
    }

    /** Reads existing workout save files and refreshes the visible workout history. */
    private void refreshWorkoutList() {
        workoutListModel.clear();
        List<String> entries = new ArrayList<>();
        File[] saveFiles = new File(".").listFiles((directory, name) ->
                name.startsWith("workoutSession") && name.endsWith(".wrkt")
                        && !name.equals("workoutSession.wrkt"));
        if (saveFiles != null) {
            for (File saveFile : saveFiles) {
                Object[] data = SaveDataManager.readSaveData(saveFile.getName());
                if (data.length >= 4 && data[1] != null && data[2] != null) {
                    entries.add(formatWorkoutEntry(data));
                }
            }
        }
        entries.sort(String.CASE_INSENSITIVE_ORDER);
        if (entries.isEmpty()) {
            workoutListModel.addElement("No workouts logged yet. Use the button to add one.");
        } else {
            for (String entry : entries) {
                workoutListModel.addElement(entry);
            }
        }
        int count = entries.size();
        countLabel.setText(count + (count == 1 ? " workout logged" : " workouts logged"));
    }

    /** Builds a readable activity row, including details when present in a save file. */
    private String formatWorkoutEntry(Object[] data) {
        String type = data.length > 4 ? data[4].toString() : "Workout";
        StringBuilder entry = new StringBuilder(type).append(": ").append(data[1])
                .append("  |  Difficulty ").append(data[2]);
        if ("Strength".equals(type) && data.length >= 8) {
            entry.append("  |  ").append(data[5]).append(" reps x ").append(data[6])
                    .append(" sets  |  Weight ").append(data[7]);
        } else if ("Cardio".equals(type) && data.length >= 9) {
            entry.append("  |  Speed ").append(data[5]).append("  |  Incline ").append(data[6])
                    .append("  |  Intensity ").append(data[7]).append("  |  Effort ").append(data[8]);
        }
        return entry.toString();
    }

    /** Adds a labeled input component to a form. */
    private void addFormRow(JPanel form, String label, Component component) {
        form.add(new JLabel(label));
        form.add(component);
    }

    /** Parses an integer and checks its minimum allowed value. */
    private int parseInteger(JTextField field, String label, int minimum) {
        int value;
        try {
            value = Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
        if (value < minimum) {
            throw new IllegalArgumentException(label + " must be at least " + minimum + ".");
        }
        return value;
    }

    /** Displays a validation message in a consistent dialog. */
    private void showInputError(String message) {
        JOptionPane.showMessageDialog(null, message, "Check your entries", JOptionPane.WARNING_MESSAGE);
    }

    /** Applies the quiet secondary-button appearance used for profile actions. */
    private void styleSecondaryButton(JButton button) {
        button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        button.setForeground(PURPLE);
        button.setBackground(PURPLE_LIGHT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
    }
}
