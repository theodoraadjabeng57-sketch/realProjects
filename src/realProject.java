import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

    public class realProject extends JFrame {
        private final JTextField txtName;
        private final JTextField txtID;
        private final JTextField txtCourse;
        private final DefaultTableModel tableModel;
        private final JTable table;

        public realProject() {
            setTitle("Student Management System");
            setSize(600, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            // Panel for input fields
            JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
            inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));

            inputPanel.add(new JLabel("Student ID:"));
            txtID = new JTextField();
            inputPanel.add(txtID);

            inputPanel.add(new JLabel("Name:"));
            txtName = new JTextField();
            inputPanel.add(txtName);

            inputPanel.add(new JLabel("Course:"));
            txtCourse = new JTextField();
            inputPanel.add(txtCourse);

            JButton btnAdd = new JButton("Add Student");
            inputPanel.add(btnAdd);

            JButton btnDelete = new JButton("Delete Student");
            inputPanel.add(btnDelete);

            // Table for displaying students
            tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Course"}, 0);
            table = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(table);

            // Add action listeners
            btnAdd.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String id = txtID.getText();
                    String name = txtName.getText();
                    String course = txtCourse.getText();

                    if (id.isEmpty() || name.isEmpty() || course.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill all fields!");
                    } else {
                        tableModel.addRow(new Object[]{id, name, course});
                        txtID.setText("");
                        txtName.setText("");
                        txtCourse.setText("");
                    }
                }
            });

            btnDelete.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int selectedRow = table.getSelectedRow();
                    if (selectedRow >= 0) {
                        tableModel.removeRow(selectedRow);
                    } else {
                        JOptionPane.showMessageDialog(null, "Please select a student to delete!");
                    }
                }
            });

            // Layout setup
            setLayout(new BorderLayout());
            add(inputPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }

        static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                new realProject().setVisible(true);
            });
        }
    }

