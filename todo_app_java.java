import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TodoListApp extends JFrame {
    private DefaultListModel<TaskItem> taskListModel;
    private JList<TaskItem> taskList;
    private JTextField taskInputField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton clearCompletedButton;
    private JLabel taskCountLabel;

    public TodoListApp() {
        setTitle("To-Do List Application");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        updateTaskCount();
    }

    private void initComponents() {
        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 240, 245));

        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Input panel
        JPanel inputPanel = createInputPanel();
        
        // Task list panel
        JPanel listPanel = createListPanel();
        
        // Button panel
        JPanel buttonPanel = createButtonPanel();

        // Add all panels to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(listPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 245));
        
        JLabel titleLabel = new JLabel("My To-Do List");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(50, 50, 150));
        
        taskCountLabel = new JLabel("0 tasks");
        taskCountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        taskCountLabel.setForeground(Color.GRAY);
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(taskCountLabel, BorderLayout.EAST);
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        return panel;
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(240, 240, 245));
        
        taskInputField = new JTextField();
        taskInputField.setFont(new Font("Arial", Font.PLAIN, 14));
        taskInputField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        
        addButton = new JButton("Add Task");
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.setBackground(new Color(70, 130, 180));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(new EmptyBorder(10, 20, 10, 20));
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Action listeners
        addButton.addActionListener(e -> addTask());
        taskInputField.addActionListener(e -> addTask());
        
        panel.add(taskInputField, BorderLayout.CENTER);
        panel.add(addButton, BorderLayout.EAST);
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        return panel;
    }

    private JPanel createListPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(240, 240, 245));
        
        // Initialize task list model and list
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 14));
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setCellRenderer(new TaskCellRenderer());
        taskList.setFixedCellHeight(45);
        
        // Mouse listener for checkbox clicks
        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int index = taskList.locationToIndex(e.getPoint());
                if (index >= 0) {
                    Rectangle rect = taskList.getCellBounds(index, index);
                    if (e.getX() < 30 && rect.contains(e.getPoint())) {
                        TaskItem item = taskListModel.getElementAt(index);
                        item.setCompleted(!item.isCompleted());
                        taskList.repaint();
                        updateTaskCount();
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        scrollPane.setPreferredSize(new Dimension(450, 300));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setBackground(new Color(240, 240, 245));
        
        deleteButton = new JButton("Delete Selected");
        deleteButton.setFont(new Font("Arial", Font.PLAIN, 13));
        deleteButton.setBackground(new Color(220, 80, 80));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorder(new EmptyBorder(8, 15, 8, 15));
        deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteButton.addActionListener(e -> deleteTask());
        
        clearCompletedButton = new JButton("Clear Completed");
        clearCompletedButton.setFont(new Font("Arial", Font.PLAIN, 13));
        clearCompletedButton.setBackground(new Color(150, 150, 150));
        clearCompletedButton.setForeground(Color.WHITE);
        clearCompletedButton.setFocusPainted(false);
        clearCompletedButton.setBorder(new EmptyBorder(8, 15, 8, 15));
        clearCompletedButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearCompletedButton.addActionListener(e -> clearCompleted());
        
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearCompletedButton);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panel.setBackground(new Color(240, 240, 245));
        return panel;
    }

    private void addTask() {
        String taskText = taskInputField.getText().trim();
        if (!taskText.isEmpty()) {
            taskListModel.addElement(new TaskItem(taskText));
            taskInputField.setText("");
            updateTaskCount();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please enter a task!", 
                "Empty Task", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex >= 0) {
            taskListModel.remove(selectedIndex);
            updateTaskCount();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please select a task to delete!", 
                "No Selection", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void clearCompleted() {
        ArrayList<TaskItem> toRemove = new ArrayList<>();
        for (int i = 0; i < taskListModel.getSize(); i++) {
            TaskItem item = taskListModel.getElementAt(i);
            if (item.isCompleted()) {
                toRemove.add(item);
            }
        }
        for (TaskItem item : toRemove) {
            taskListModel.removeElement(item);
        }
        updateTaskCount();
    }

    private void updateTaskCount() {
        int total = taskListModel.getSize();
        int completed = 0;
        for (int i = 0; i < total; i++) {
            if (taskListModel.getElementAt(i).isCompleted()) {
                completed++;
            }
        }
        taskCountLabel.setText(total + " tasks (" + completed + " completed)");
    }

    // TaskItem class to hold task data
    static class TaskItem {
        private String text;
        private boolean completed;

        public TaskItem(String text) {
            this.text = text;
            this.completed = false;
        }

        public String getText() {
            return text;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        @Override
        public String toString() {
            return text;
        }
    }

    // Custom cell renderer for tasks
    static class TaskCellRenderer extends JPanel implements ListCellRenderer<TaskItem> {
        private JCheckBox checkbox;
        private JLabel label;

        public TaskCellRenderer() {
            setLayout(new BorderLayout(10, 0));
            setBorder(new EmptyBorder(5, 10, 5, 10));
            
            checkbox = new JCheckBox();
            label = new JLabel();
            label.setFont(new Font("Arial", Font.PLAIN, 14));
            
            add(checkbox, BorderLayout.WEST);
            add(label, BorderLayout.CENTER);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends TaskItem> list, 
                TaskItem item, int index, boolean isSelected, boolean cellHasFocus) {
            
            checkbox.setSelected(item.isCompleted());
            label.setText(item.getText());
            
            if (item.isCompleted()) {
                label.setForeground(Color.GRAY);
                label.setFont(new Font("Arial", Font.ITALIC, 14));
            } else {
                label.setForeground(Color.BLACK);
                label.setFont(new Font("Arial", Font.PLAIN, 14));
            }
            
            if (isSelected) {
                setBackground(new Color(200, 220, 240));
            } else {
                setBackground(Color.WHITE);
            }
            
            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            TodoListApp app = new TodoListApp();
            app.setVisible(true);
        });
    }
}