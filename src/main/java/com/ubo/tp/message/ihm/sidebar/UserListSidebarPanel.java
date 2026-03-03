package main.java.com.ubo.tp.message.ihm.sidebar;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import main.java.com.ubo.tp.message.core.session.ISession;
import main.java.com.ubo.tp.message.datamodel.User;
import main.java.com.ubo.tp.message.ihm.theme.DiscordTheme;
import main.java.com.ubo.tp.message.core.DataManager;

@SuppressWarnings("serial")
public class UserListSidebarPanel extends JPanel {

    protected ISession mSession;
    protected DataManager mDataManager;

    public UserListSidebarPanel(ISession session, DataManager dataManager) {
        this.mSession = session;
        this.mDataManager = dataManager;
        this.initGui();
    }

    private void initGui() {
        this.setLayout(new BorderLayout());
        this.setBackground(DiscordTheme.BACKGROUND_SECONDARY);

        JLabel titleLabel = new JLabel("Utilisateurs");
        titleLabel.setForeground(DiscordTheme.TEXT_PRIMARY);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        this.add(titleLabel, BorderLayout.NORTH);

        JPanel usersPanel = new JPanel();
        usersPanel.setLayout(new BoxLayout(usersPanel, BoxLayout.Y_AXIS));
        usersPanel.setBackground(DiscordTheme.BACKGROUND_SECONDARY);

        Set<User> users = mDataManager.getUsers();  // Assure-toi que cette méthode existe
       for (User user : users) {
            String tag = user.getUserTag();
            if (tag == null || tag.trim().isEmpty() || tag.equals("<Inconnu>") || tag.equals(mSession.getConnectedUser().getUserTag())) {
                continue;
            }
            JLabel userLabel = new JLabel("@" + tag);
            userLabel.setForeground(DiscordTheme.TEXT_SECONDARY);
            userLabel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
            usersPanel.add(userLabel);
        }

        this.add(usersPanel, BorderLayout.CENTER);
    }
}