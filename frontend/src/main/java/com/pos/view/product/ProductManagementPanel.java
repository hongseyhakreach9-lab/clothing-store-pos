
package com.pos.view.product;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.net.URL;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.pos.dao.CategoryDAO;
import com.pos.dao.ProductDAO;
import com.pos.model.Category;
import com.pos.model.Product;

public class ProductManagementPanel extends JPanel {

    private final ProductDAO productDAO = new ProductDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    private final JTextField nameField = new JTextField();
    private final JTextField descriptionField = new JTextField();
    private final JTextField imageField = new JTextField();
    private final JTextField searchField = new JTextField(15);

    private final JComboBox<Category> categoryBox = new JComboBox<>();

    private final JLabel imagePreview =
            new JLabel("No Image Selected", JLabel.CENTER);

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"ID", "Product", "Category ID",
                    "Description", "Image Path"}, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable productTable = new JTable(tableModel);

    private int selectedProductId = -1;

    public ProductManagementPanel() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Product form
        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));

        form.add(new JLabel("Product Name:"));
        form.add(nameField);

        form.add(new JLabel("Category:"));
        form.add(categoryBox);

        form.add(new JLabel("Description:"));
        form.add(descriptionField);

        form.add(new JLabel("Image Path / URL:"));
        form.add(imageField);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        JButton previewButton = new JButton("Preview Image");

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        buttons.add(previewButton);

        // Image preview
        imagePreview.setPreferredSize(new Dimension(180, 180));
        imagePreview.setBorder(
                BorderFactory.createTitledBorder("Product Image"));

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(imagePreview, BorderLayout.EAST);
        topPanel.add(buttons, BorderLayout.SOUTH);

        // Search panel
        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search Product:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        // Center table contents
        centerTableContents();

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(productTable), BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Button actions
        addButton.addActionListener(event -> addProduct());
        updateButton.addActionListener(event -> updateProduct());
        deleteButton.addActionListener(event -> deleteProduct());
        clearButton.addActionListener(event -> clearForm());
        previewButton.addActionListener(event -> previewImage());

        searchButton.addActionListener(
                event -> loadProducts(searchField.getText().trim()));

        refreshButton.addActionListener(event -> {
            searchField.setText("");
            loadProducts("");
        });

        // Table selection
        productTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()
                    && productTable.getSelectedRow() >= 0) {
                selectProduct();
            }
        });

        setupCategoryRenderer();
        loadCategories();
        loadProducts("");
    }

    // Center table headings and values
    private void centerTableContents() {

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < productTable.getColumnCount(); i++) {
            productTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        DefaultTableCellRenderer headerRenderer =
                new DefaultTableCellRenderer();

        headerRenderer.setHorizontalAlignment(JLabel.CENTER);

        productTable.getTableHeader()
                .setDefaultRenderer(headerRenderer);

        productTable.setRowHeight(35);
    }

    // Category placeholder
    private void setupCategoryRenderer() {

        categoryBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public java.awt.Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                if (value == null) {
                    value = "Select Category";
                }

                return super.getListCellRendererComponent(
                        list, value, index,
                        isSelected, cellHasFocus);
            }
        });
    }

    // Load categories
    private void loadCategories() {

        try {
            categoryBox.removeAllItems();
            categoryBox.addItem(null);

            for (Category category : categoryDAO.getAllCategories()) {
                categoryBox.addItem(category);
            }

            categoryBox.setSelectedIndex(0);

        } catch (SQLException exception) {
            showError(exception);
        }
    }

    // Load products
    private void loadProducts(String keyword) {

        try {
            tableModel.setRowCount(0);

            for (Product product : productDAO.searchProducts(keyword)) {
                tableModel.addRow(new Object[]{
                    product.getProductId(),
                    product.getProductName(),
                    product.getCategoryId(),
                    product.getDescription(),
                    product.getImagePath()
                });
            }

        } catch (SQLException exception) {
            showError(exception);
        }
    }

    // Preview local image or URL
    private void previewImage() {

        String path = imageField.getText().trim();

        if (path.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter an image path or URL.");
            return;
        }

        try {
            ImageIcon icon;

            if (path.startsWith("http://")
                    || path.startsWith("https://")) {

                icon = new ImageIcon(new URL(path));

            } else {

                File file = new File(path);

                if (!file.isAbsolute()) {
                    file = new File(
                            System.getProperty("user.dir"), path);
                }

                if (!file.exists()) {
                    throw new Exception("Image file not found: " + file);
                }

                icon = new ImageIcon(file.getAbsolutePath());
            }

            if (icon.getIconWidth() <= 0
                    || icon.getIconHeight() <= 0) {
                throw new Exception("Unable to load this image.");
            }

            Image image = icon.getImage().getScaledInstance(
                    160, 160, Image.SCALE_SMOOTH);

            imagePreview.setIcon(new ImageIcon(image));
            imagePreview.setText("");

        } catch (Exception exception) {

            imagePreview.setIcon(null);
            imagePreview.setText("Image Not Found");

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load image.\n" + exception.getMessage(),
                    "Image Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Add product
    private void addProduct() {

        Category category = (Category) categoryBox.getSelectedItem();

        if (!validateForm(category)) {
            return;
        }

        try {
            Product product = new Product(
                    0,
                    nameField.getText().trim(),
                    category.getCategoryId(),
                    descriptionField.getText().trim(),
                    imageField.getText().trim());

            if (productDAO.addProduct(product)) {
                JOptionPane.showMessageDialog(
                        this, "Product added successfully.");

                clearForm();
                loadProducts("");
            }

        } catch (SQLException exception) {
            showError(exception);
        }
    }

    // Update product
    private void updateProduct() {

        Category category = (Category) categoryBox.getSelectedItem();

        if (selectedProductId < 1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a product to update.");
            return;
        }

        if (!validateForm(category)) {
            return;
        }

        try {
            Product product = new Product(
                    selectedProductId,
                    nameField.getText().trim(),
                    category.getCategoryId(),
                    descriptionField.getText().trim(),
                    imageField.getText().trim());

            if (productDAO.updateProduct(product)) {
                JOptionPane.showMessageDialog(
                        this, "Product updated successfully.");

                clearForm();
                loadProducts("");
            }

        } catch (SQLException exception) {
            showError(exception);
        }
    }

    // Delete product
    private void deleteProduct() {

        if (selectedProductId < 1) {
            JOptionPane.showMessageDialog(
                    this, "Select a product to delete.");
            return;
        }

        int confirmed = JOptionPane.showConfirmDialog(
                this,
                "Delete the selected product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirmed != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (productDAO.deleteProduct(selectedProductId)) {
                JOptionPane.showMessageDialog(
                        this, "Product deleted successfully.");

                clearForm();
                loadProducts("");
            }

        } catch (SQLException exception) {
            showError(exception);
        }
    }

    // Select product from table
    private void selectProduct() {

        int row = productTable.getSelectedRow();

        if (row < 0) {
            return;
        }

        selectedProductId =
                ((Number) tableModel.getValueAt(row, 0)).intValue();

        nameField.setText(
                String.valueOf(tableModel.getValueAt(row, 1)));

        descriptionField.setText(
                tableModel.getValueAt(row, 3) == null
                        ? ""
                        : String.valueOf(tableModel.getValueAt(row, 3)));

        imageField.setText(
                tableModel.getValueAt(row, 4) == null
                        ? ""
                        : String.valueOf(tableModel.getValueAt(row, 4)));

        int categoryId =
                ((Number) tableModel.getValueAt(row, 2)).intValue();

        for (int i = 1; i < categoryBox.getItemCount(); i++) {

            Category category = categoryBox.getItemAt(i);

            if (category.getCategoryId() == categoryId) {
                categoryBox.setSelectedIndex(i);
                break;
            }
        }

        if (!imageField.getText().isEmpty()) {
            previewImage();
        } else {
            imagePreview.setIcon(null);
            imagePreview.setText("No Image Selected");
        }
    }

    // Validate form
    private boolean validateForm(Category category) {

        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Product name is required.");
            return false;
        }

        if (category == null) {
            JOptionPane.showMessageDialog(
                    this, "Please select a category.");
            return false;
        }

        return true;
    }

    // Clear form
    private void clearForm() {

        selectedProductId = -1;

        nameField.setText("");
        descriptionField.setText("");
        imageField.setText("");
        searchField.setText("");

        categoryBox.setSelectedIndex(0);

        imagePreview.setIcon(null);
        imagePreview.setText("No Image Selected");

        productTable.clearSelection();
    }

    // Show errors
    private void showError(Exception exception) {

        JOptionPane.showMessageDialog(
                this,
                exception.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}


