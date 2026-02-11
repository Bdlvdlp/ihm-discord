package main.java.com.ubo.tp.message.ihm.home;

import java.awt.CardLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JPanel;

import main.java.com.ubo.tp.message.core.session.ISession;
import main.java.com.ubo.tp.message.ihm.sidebar.SidebarPanel;

import main.java.com.ubo.tp.message.ihm.theme.DiscordTheme;

/**
 * Vue d'accueil après connexion, affichant les différentes sections de l'application.
 * elle doit contenir une sidebar pour la navigation et un panneau principal pour afficher le contenu de chaque section.
 */

@SuppressWarnings("serial")
public class HomeView extends JPanel{

    protected CardLayout mCardLayout;
    protected SidebarPanel mSidebarPanel;
    protected JPanel mMainPanel;
    protected ISession mSession;

    public HomeView(ISession session) {
        this.mSession = session;
        this.initGui();
    }

    private void initGui() {
        this.setLayout(new GridBagLayout());
        DiscordTheme.stylePanel(this);

        mCardLayout = new CardLayout();
        mMainPanel = new JPanel(mCardLayout);
        DiscordTheme.stylePanel(mMainPanel);
        mSidebarPanel = new SidebarPanel(mSession);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        this.add(mSidebarPanel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.8;
        this.add(mMainPanel, gbc);
        
    }

    
}
