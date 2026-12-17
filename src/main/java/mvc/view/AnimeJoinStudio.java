package mvc.view;

import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;

import aMain.CompositionInterface;
import mvc.controller.AnimeJoinStudioService;
import mvc.model.forAnimeJoinStudio.AnimeStudioRow;

public final class AnimeJoinStudio {

    private final AnimeJoinStudioService service;

    private final JButton showDatabaseButton = UITheme.button("Show Database", UITheme.Kind.SECONDARY);

    public AnimeJoinStudio(AnimeJoinStudioService service) {
        this.service = service;
        showDatabaseButton.addActionListener(e -> showDatabase());
    }

    public JButton getShowDatabaseButton() { return showDatabaseButton; }


    public void showDatabase() {
        DatabasePage page = new DatabasePage();
        CompositionInterface.addTab("Database", page.getPanel());
    }


    private final class DatabasePage {

        private final JPanel panel = new JPanel(new BorderLayout(10, 10));
        private JScrollPane currentScroll;

        DatabasePage() {
            panel.setBackground(UITheme.BG);
            panel.setBorder(BorderFactory.createEmptyBorder(24, 4, 8, 4));

            JLabel title = new JLabel("Database");
            title.setFont(UITheme.FONT_TITLE.deriveFont(18f));
            title.setForeground(UITheme.TEXT);
            JLabel subtitle = new JLabel("Animes and their studios");
            subtitle.setFont(UITheme.FONT.deriveFont(13f));
            subtitle.setForeground(UITheme.MUTED);

            JPanel titles = new JPanel();
            titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
            titles.setOpaque(false);
            title.setAlignmentX(Component.LEFT_ALIGNMENT);
            subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            titles.add(title);
            titles.add(Box.createVerticalStrut(2));
            titles.add(subtitle);

            JButton btnRefresh = UITheme.button("Refresh database", UITheme.Kind.PRIMARY);
            btnRefresh.addActionListener(e -> refresh());

            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.add(titles, BorderLayout.WEST);
            header.add(btnRefresh, BorderLayout.EAST);

            panel.add(header, BorderLayout.NORTH);
        }

        JPanel getPanel() {
            return panel;
        }

        private void refresh() {
            if (currentScroll != null) {
                panel.remove(currentScroll);
            }

            currentScroll = new JScrollPane(buildContent(),
                    ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                    ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            currentScroll.setBorder(null);
            currentScroll.getVerticalScrollBar().setUnitIncrement(16);

            panel.add(currentScroll, BorderLayout.CENTER);
            panel.revalidate();
            panel.repaint();
        }

        private JComponent buildContent() {
            try {
                List<AnimeStudioRow> rows = service.loadRows();
                if (rows.isEmpty()) return errorPanel("DataBase empty");
                return buildTable(rows);
            } catch (SQLException e) {
                return errorPanel(e.getMessage());
            }
        }
    }


    private static JPanel buildTable(List<AnimeStudioRow> rows) {
        JPanel grid = new JPanel(new GridLayout(0, 4, 5, 5));

        grid.add(new JLabel("Anime ID:"));
        grid.add(new JLabel("Anime Name:"));
        grid.add(new JLabel("Studio ID:"));
        grid.add(new JLabel("Studio Name:"));

        int line = 0;
        for (AnimeStudioRow row : rows) {
            boolean even = line % 2 == 0;

            grid.add(cell(row.animeId() == null ? "-" : String.valueOf(row.animeId()), even));
            grid.add(cell(row.animeName() == null ? "(empty)" : row.animeName(), even));
            grid.add(cell(String.valueOf(row.studioId()), even));
            grid.add(cell(row.studioName(), even));

            line++;
        }
        return grid;
    }

    private static JLabel cell(String text, boolean even) {
        return even ? UITheme.cel1(text) : UITheme.cel2(text);
    }

    private static JPanel errorPanel(String message) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        p.add(new JLabel(message));
        return p;
    }
}
