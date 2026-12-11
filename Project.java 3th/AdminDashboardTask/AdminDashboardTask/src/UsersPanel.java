import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class UsersPanel extends JPanel {
    private JTextField nameField;
    private JTextField usernameField;
    private JComboBox<String> roleBox;
    private JTable usersTable;
    private DefaultTableModel tableModel;
    private ArrayList<User> users;

    public UsersPanel() {
        users = new ArrayList<>();
        setLayout(new BorderLayout(0, 18));
        setOpaque(false);

        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);

        // A sample account makes the table easier to understand when it opens.
        addUserToTable(new User("System Admin", "admin", "Administrator"));
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(18, 20, 18, 20));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        nameField = new JTextField();
        usernameField = new JTextField();
        roleBox = new JComboBox<>(new String[]{"Admin", "Employee"});

        addField(form, c, "Full name", nameField, 0);
        addField(form, c, "Username", usernameField, 1);
        addField(form, c, "Role", roleBox, 2);

        JButton addButton = new JButton("Add User");
        addButton.setBackground(new Color(49, 105, 180));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> addUser());

        c.gridx = 3;
        c.gridy = 1;
        c.weightx = 0;
        form.add(addButton, c);

        return form;
    }

    private void addField(JPanel panel, GridBagConstraints c,
                          String label, JComponent field, int column) {
        JPanel item = new JPanel(new BorderLayout(0, 6));
        item.setOpaque(false);

        JLabel title = new JLabel(label);
        title.setFont(new Font("Arial", Font.BOLD, 12));
        title.setForeground(new Color(75, 85, 100));
        field.setPreferredSize(new Dimension(145, 34));

        item.add(title, BorderLayout.NORTH);
        item.add(field, BorderLayout.CENTER);

        c.gridx = column;
        c.gridy = 0;
        c.weightx = 1;
        panel.add(item, c);
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);

        JLabel heading = new JLabel("Users List");
        heading.setFont(new Font("Arial", Font.BOLD, 17));
        heading.setForeground(new Color(40, 50, 65));

        String[] columns = {"Full Name", "Username", "Role"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        usersTable = new JTable(tableModel);
        usersTable.setRowHeight(32);
        usersTable.setFont(new Font("Arial", Font.PLAIN, 13));
        usersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        usersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(usersTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 236)));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);

        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");

        editButton.addActionListener(e -> editSelectedUser());
        deleteButton.addActionListener(e -> deleteSelectedUser());

        buttons.add(editButton);
        buttons.add(deleteButton);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private void addUser() {
        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String role = (String) roleBox.getSelectedItem();

        if (name.isEmpty() || username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter the name and username.");
            return;
        }

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                JOptionPane.showMessageDialog(this,
                        "This username already exists.");
                return;
            }
        }

        addUserToTable(new User(name, username, role));
        nameField.setText("");
        usernameField.setText("");
        roleBox.setSelectedIndex(0);
    }

    private void addUserToTable(User user) {
        users.add(user);
        tableModel.addRow(new Object[]{
                user.getName(), user.getUsername(), user.getRole()
        });
    }

    private void editSelectedUser() {
        int row = usersTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user first.");
            return;
        }

        User user = users.get(row);
        JTextField name = new JTextField(user.getName());
        JTextField username = new JTextField(user.getUsername());
        JComboBox<String> role = new JComboBox<>(new String[]{"Admin", "Employee"});
        role.setSelectedItem(user.getRole());

        JPanel fields = new JPanel(new GridLayout(0, 1, 5, 5));
        fields.add(new JLabel("Full name"));
        fields.add(name);
        fields.add(new JLabel("Username"));
        fields.add(username);
        fields.add(new JLabel("Role"));
        fields.add(role);

        int result = JOptionPane.showConfirmDialog(this, fields,
                "Edit User", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String newName = name.getText().trim();
            String newUsername = username.getText().trim();

            if (newName.isEmpty() || newUsername.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fields cannot be empty.");
                return;
            }

            for (int i = 0; i < users.size(); i++) {
                if (i != row && users.get(i).getUsername()
                        .equalsIgnoreCase(newUsername)) {
                    JOptionPane.showMessageDialog(this,
                            "This username already exists.");
                    return;
                }
            }

            user.setName(newName);
            user.setUsername(newUsername);
            user.setRole((String) role.getSelectedItem());

            tableModel.setValueAt(user.getName(), row, 0);
            tableModel.setValueAt(user.getUsername(), row, 1);
            tableModel.setValueAt(user.getRole(), row, 2);
        }
    }

    private void deleteSelectedUser() {
        int row = usersTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this user?",
                "Confirm delete", JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            users.remove(row);
            tableModel.removeRow(row);
        }
    }
}
