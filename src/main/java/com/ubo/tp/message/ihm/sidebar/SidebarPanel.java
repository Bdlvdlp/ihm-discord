package main.java.com.ubo.tp.message.ihm.sidebar;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;

import main.java.com.ubo.tp.message.core.session.ISession;
import main.java.com.ubo.tp.message.ihm.theme.DiscordTheme;

@SuppressWarnings("serial")
public class SidebarPanel extends JPanel {

    protected ISession mSession;
    protected JLabel mTagLabel;

    public SidebarPanel(ISession session) {
        this.mSession = session;
        this.initGui();
    }

    private void initGui() {
        this.setLayout(new BorderLayout());
        this.setBackground(DiscordTheme.BACKGROUND_SECONDARY);

        mTagLabel = new JLabel();
        mTagLabel.setForeground(DiscordTheme.TEXT_PRIMARY);
        mTagLabel.setFont(mTagLabel.getFont().deriveFont(Font.BOLD, 16f));
        mTagLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        if (mSession.getConnectedUser() != null) {
            mTagLabel.setText("@" + mSession.getConnectedUser().getUserTag());
        }

        this.add(mTagLabel, BorderLayout.NORTH);
    }
}
