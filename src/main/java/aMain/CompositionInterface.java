package aMain;


import javax.swing.*;
import java.awt.*;

import dataBase.animeJoinStudioRepositoryMySql.RepositoryAnimeJoinStudio;
import dataBase.animeRepositoryMySql.RepositoryAnime;
import dataBase.studioRepositoryMySql.RepositoryStudio;
import mvc.controller.AnimeJoinStudioService;
import mvc.controller.AnimeService;
import mvc.controller.StudioService;
import mvc.view.Anime;
import mvc.view.AnimeJoinStudio;
import mvc.view.Studio;
import mvc.view.UITheme;


public class CompositionInterface extends JFrame {

    private static final long serialVersionUID = 1L;


    static {
        UITheme.install();
    }

    private final JButton saveAnimeButton;
    private final JButton findByNameButton;
    private final JButton findAnimeByIdButton;
    private final JButton updateByIdButton;
    private final JButton deleteByIdButton;

    private final JButton showDatabaseButton;

    private final JButton saveStudioButton;
    private final JButton updateStudioButton;
    private final JButton findStudioByIdButton;

    private static JTabbedPane tabbedPane = UITheme.tabs();


    static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Anime animeView = new Anime(new AnimeService(new RepositoryAnime()));
            Studio studioView = new Studio(new StudioService(new RepositoryStudio()));
            AnimeJoinStudio joinView = new AnimeJoinStudio(
                    new AnimeJoinStudioService(new RepositoryAnimeJoinStudio()));

            CompositionInterface view = new CompositionInterface(animeView, studioView, joinView);
            view.start();
        });

    }

    CompositionInterface(Anime anime, Studio studio, AnimeJoinStudio joinStudio) {
        this.saveAnimeButton = anime.getSaveAnimeButton();
        this.findByNameButton = anime.getFindByNameButton();
        this.findAnimeByIdButton = anime.getFindByIdButton();
        this.updateByIdButton = anime.getUpdateByIdButton();
        this.deleteByIdButton = anime.getDeleteByIdButton();

        this.showDatabaseButton = joinStudio.getShowDatabaseButton();

        this.saveStudioButton = studio.getSaveStudioButton();
        this.updateStudioButton = studio.getUpdateStudioButton();
        this.findStudioByIdButton = studio.getFindByIdButton();
    }


    void start() {

        setTitle("WELCOME TO BETA DATABASE FOR ANIME LIST");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(UITheme.BG);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Anime List");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.TEXT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Beta database \u00B7 manage animes and studios");
        subtitle.setFont(UITheme.FONT.deriveFont(13f));
        subtitle.setForeground(UITheme.MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel toolbar = new JPanel();
        toolbar.setLayout(new BoxLayout(toolbar, BoxLayout.X_AXIS));
        toolbar.setOpaque(false);
        toolbar.setAlignmentX(Component.LEFT_ALIGNMENT);

        toolbar.add(UITheme.group("Animes",
                saveAnimeButton,
                findByNameButton,
                findAnimeByIdButton,
                updateByIdButton,
                deleteByIdButton));

        toolbar.add(Box.createHorizontalStrut(12));

        toolbar.add(UITheme.group("Studios",
                saveStudioButton,
                findStudioByIdButton,
                updateStudioButton));

        toolbar.add(Box.createHorizontalStrut(12));
        toolbar.add(UITheme.group("Database", showDatabaseButton));
        toolbar.add(Box.createHorizontalGlue());

        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.setOpaque(false);
        north.setBorder(BorderFactory.createEmptyBorder(18, 20, 8, 20));
        north.add(title);
        north.add(Box.createVerticalStrut(2));
        north.add(subtitle);
        north.add(Box.createVerticalStrut(14));
        north.add(toolbar);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(8, 20, 20, 20));
        center.add(tabbedPane, BorderLayout.CENTER);

        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        setSize(1100, 660);
        setMinimumSize(new Dimension(960, 520));
        setLocationRelativeTo(null);
        setVisible(true);


    }







    public static void addTab(String titulo, JPanel painel) {

        int index = tabbedPane.indexOfTab(titulo);

        if (index != -1) {
            tabbedPane.setSelectedIndex(index);
        } else {
            tabbedPane.addTab(titulo, painel);
            int newIndex = tabbedPane.indexOfComponent(painel);
            tabbedPane.setTabComponentAt(newIndex, UITheme.tabHeader(tabbedPane, titulo));
            tabbedPane.setSelectedComponent(painel);
        }
    }






}
