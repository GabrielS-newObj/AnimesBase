package mvc.view;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;

import aMain.CompositionInterface;
import mvc.controller.StudioService;


public class Studio {

    private final StudioService service;

    private final JButton saveStudioButton = UITheme.button("Save studio", UITheme.Kind.PRIMARY);
    private final JButton updateStudioButton = UITheme.button("Update studio", UITheme.Kind.SECONDARY);
    private final JButton findByIdButton = UITheme.button("Find by id", UITheme.Kind.SECONDARY);

    public Studio(StudioService service) {
        this.service = service;

        saveStudioButton.addActionListener(e -> saveStudio());
        updateStudioButton.addActionListener(e -> updateStudioById());
        findByIdButton.addActionListener(e -> findOneById());
    }

    public JButton getSaveStudioButton() { return saveStudioButton; }
    public JButton getUpdateStudioButton() { return updateStudioButton; }
    public JButton getFindByIdButton() { return findByIdButton; }


    private void saveStudio() {
        JPanel panel = UITheme.page("New studio", "Register a new animation studio");

        JTextField name = UITheme.field(15);
        JButton btnSubmit = UITheme.button("Register studio", UITheme.Kind.PRIMARY);
        JLabel statusLabel = UITheme.status();

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("Studio name"));
        form.add(name);
        form.add(btnSubmit);
        form.add(statusLabel);
        panel.add(UITheme.top(form), BorderLayout.CENTER);

        btnSubmit.addActionListener(x -> statusLabel.setText(service.saveStudio(name.getText()).message()));

        CompositionInterface.addTab("New studio", panel);
    }


    private void findOneById() {
        JPanel panel = UITheme.page("Search by ID", "Find a single studio by its identifier");

        JTextField idSearch = UITheme.field(8);
        JButton btnSearch = UITheme.button("Search ID", UITheme.Kind.PRIMARY);
        JTextArea resultArea = UITheme.resultArea(8, 40);

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("ID"));
        form.add(idSearch);
        form.add(btnSearch);

        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setOpaque(false);
        content.add(form, BorderLayout.NORTH);
        content.add(UITheme.scroll(resultArea), BorderLayout.CENTER);
        panel.add(content, BorderLayout.CENTER);

        btnSearch.addActionListener(x -> {
            try {
                resultArea.setText(service.findOneById(idSearch.getText()).toString());
            } catch (SQLException | RuntimeException ex) {
                resultArea.setText(ex.getMessage());
            }
        });

        CompositionInterface.addTab("Searching studio id", panel);
    }


    private void updateStudioById() {
        JPanel panel = UITheme.page("Update studio", "Rename an existing studio by its identifier");

        JTextField txtId = UITheme.field(6);
        JTextField txtNewName = UITheme.field(15);
        JButton btnUpdate = UITheme.button("Update studio", UITheme.Kind.PRIMARY);
        JLabel statusLabel = UITheme.status();

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("Studio id"));
        form.add(txtId);
        form.add(UITheme.label("New name"));
        form.add(txtNewName);
        form.add(btnUpdate);
        form.add(statusLabel);
        panel.add(UITheme.top(form), BorderLayout.CENTER);

        btnUpdate.addActionListener(x ->
                statusLabel.setText(service.updateStudioById(txtId.getText(), txtNewName.getText()).message()));

        CompositionInterface.addTab("Update studio name", panel);
    }
}
