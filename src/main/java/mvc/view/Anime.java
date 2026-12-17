package mvc.view;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;

import aMain.CompositionInterface;
import mvc.controller.AnimeService;
import mvc.controller.InputParser;


public class Anime {

    private final AnimeService service;

    private final JButton saveAnimeButton = UITheme.button("Save anime", UITheme.Kind.PRIMARY);
    private final JButton findByNameButton = UITheme.button("Find by name", UITheme.Kind.SECONDARY);
    private final JButton findByIdButton = UITheme.button("Find by ID", UITheme.Kind.SECONDARY);
    private final JButton updateByIdButton = UITheme.button("Update by ID", UITheme.Kind.SECONDARY);
    private final JButton deleteByIdButton = UITheme.button("Delete by ID", UITheme.Kind.DANGER);

    public Anime(AnimeService service) {
        this.service = service;

        saveAnimeButton.addActionListener(e -> saveOne());
        findByNameButton.addActionListener(e -> findAllByName());
        findByIdButton.addActionListener(e -> findOneById());
        updateByIdButton.addActionListener(e -> updateOneById());
        deleteByIdButton.addActionListener(e -> deleteOneById());
    }

    public JButton getSaveAnimeButton() { return saveAnimeButton; }
    public JButton getFindByNameButton() { return findByNameButton; }
    public JButton getFindByIdButton() { return findByIdButton; }
    public JButton getUpdateByIdButton() { return updateByIdButton; }
    public JButton getDeleteByIdButton() { return deleteByIdButton; }


    private void saveOne() {
        JPanel panel = UITheme.page("New anime", "Register an anime linked to an existing studio");

        JTextField name = UITheme.field(15);
        JTextField studioId = UITheme.field(6);
        JButton btnSubmit = UITheme.button("Register anime", UITheme.Kind.PRIMARY);
        JLabel statusLabel = UITheme.status();

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("Anime name"));
        form.add(name);
        form.add(UITheme.label("Studio id (already registered)"));
        form.add(studioId);
        form.add(btnSubmit);
        form.add(statusLabel);
        panel.add(UITheme.top(form), BorderLayout.CENTER);

        btnSubmit.addActionListener(x ->
                statusLabel.setText(service.saveOne(name.getText(), studioId.getText()).message()));

        CompositionInterface.addTab("New anime", panel);
    }


    private void findAllByName() {
        JPanel panel = UITheme.page("Search by name", "List every anime that matches the name");

        JTextField nameSearch = UITheme.field(15);
        JButton btnSearch = UITheme.button("Search", UITheme.Kind.PRIMARY);
        JTextArea resultArea = UITheme.resultArea(10, 40);

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("Name"));
        form.add(nameSearch);
        form.add(btnSearch);

        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setOpaque(false);
        content.add(form, BorderLayout.NORTH);
        content.add(UITheme.scroll(resultArea), BorderLayout.CENTER);
        panel.add(content, BorderLayout.CENTER);

        btnSearch.addActionListener(x -> {
            resultArea.setText("");
            try {
                for (mvc.model.entities.Anime anime : service.findAllByName(nameSearch.getText())) {
                    resultArea.append(anime + "\n\n");
                }
            } catch (SQLException | RuntimeException ex) {
                resultArea.setText(ex.getMessage());
            }
        });

        CompositionInterface.addTab("Searching animes names", panel);
    }


    private void findOneById() {
        JPanel panel = UITheme.page("Search by ID", "Find a single anime by its identifier");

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

        CompositionInterface.addTab("Searching anime id", panel);
    }


    private void updateOneById() {
        JPanel panel = UITheme.page("Update anime", "Change the name of an existing anime");

        JTextField txtId = UITheme.field(6);
        JTextField txtNewName = UITheme.field(15);
        JButton btnUpdate = UITheme.button("Update", UITheme.Kind.PRIMARY);
        JLabel statusLabel = UITheme.status();

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("Anime id"));
        form.add(txtId);
        form.add(UITheme.label("New name"));
        form.add(txtNewName);
        form.add(btnUpdate);
        form.add(statusLabel);
        panel.add(UITheme.top(form), BorderLayout.CENTER);

        btnUpdate.addActionListener(x ->
                statusLabel.setText(service.updateOneById(txtId.getText(), txtNewName.getText()).message()));

        CompositionInterface.addTab("Updating anime", panel);
    }


    private void deleteOneById() {
        JPanel panel = UITheme.page("Delete anime", "Remove an anime permanently by its identifier");

        JTextField txtId = UITheme.field(6);
        JButton btnDelete = UITheme.button("Delete anime", UITheme.Kind.DANGER);
        JLabel statusLabel = UITheme.status();

        JPanel form = UITheme.formCard();
        form.add(UITheme.label("Anime id"));
        form.add(txtId);
        form.add(btnDelete);
        form.add(statusLabel);
        panel.add(UITheme.top(form), BorderLayout.CENTER);

        btnDelete.addActionListener(x -> {
            try {
                int id = InputParser.parseId(txtId.getText());
                int confirm = JOptionPane.showConfirmDialog(
                        panel,
                        "Are you sure want delete " + id + "?",
                        "Allowed",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    statusLabel.setText(service.deleteOneById(id).message());
                }
            } catch (IllegalArgumentException ex) {
                statusLabel.setText(ex.getMessage());
            }
        });

        CompositionInterface.addTab("Deleting anime", panel);
    }
}
