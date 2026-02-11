package main.java.com.ubo.tp.message.ihm.theme;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.Border;

/**
 * Thème inspiré de Discord.
 */
public class DiscordTheme {

	// Couleurs principales Discord
	public static final Color BACKGROUND_PRIMARY = new Color(54, 57, 63);      // #36393f
	public static final Color BACKGROUND_SECONDARY = new Color(47, 49, 54);    // #2f3136
	public static final Color BACKGROUND_TERTIARY = new Color(32, 34, 37);     // #202225
	public static final Color INPUT_BACKGROUND = new Color(64, 68, 75);        // #40444b

	public static final Color TEXT_PRIMARY = new Color(255, 255, 255);         // #ffffff
	public static final Color TEXT_SECONDARY = new Color(185, 187, 190);       // #b9bbbe
	public static final Color TEXT_MUTED = new Color(114, 118, 125);           // #72767d

	public static final Color BLURPLE = new Color(88, 101, 242);               // #5865F2
	public static final Color BLURPLE_HOVER = new Color(71, 82, 196);          // #4752c4
	public static final Color GREEN = new Color(87, 242, 135);                 // #57F287
	public static final Color RED = new Color(237, 66, 69);                    // #ED4245

	public static final Color BUTTON_SECONDARY = new Color(79, 84, 92);        // #4f545c

	/**
	 * Applique le style à un panneau.
	 */
	public static void stylePanel(JPanel panel) {
		panel.setBackground(BACKGROUND_PRIMARY);
	}

	/**
	 * Applique le style à un label de titre.
	 */
	public static void styleTitleLabel(JLabel label) {
		label.setForeground(TEXT_PRIMARY);
		label.setFont(label.getFont().deriveFont(Font.BOLD, 24f));
	}

	/**
	 * Applique le style à un label standard.
	 */
	public static void styleLabel(JLabel label) {
		label.setForeground(TEXT_SECONDARY);
		label.setFont(label.getFont().deriveFont(Font.BOLD, 12f));
	}

	/**
	 * Applique le style à un champ de texte.
	 */
	public static void styleTextField(JTextField field) {
		field.setBackground(INPUT_BACKGROUND);
		field.setForeground(TEXT_PRIMARY);
		field.setCaretColor(TEXT_PRIMARY);
		field.setBorder(createInputBorder());
		field.setFont(field.getFont().deriveFont(14f));
	}

	/**
	 * Applique le style à un champ de mot de passe.
	 */
	public static void stylePasswordField(JPasswordField field) {
		field.setBackground(INPUT_BACKGROUND);
		field.setForeground(TEXT_PRIMARY);
		field.setCaretColor(TEXT_PRIMARY);
		field.setBorder(createInputBorder());
		field.setFont(field.getFont().deriveFont(14f));
	}

	/**
	 * Applique le style à un bouton principal (blurple).
	 */
	public static void stylePrimaryButton(JButton button) {
		button.setBackground(BLURPLE);
		button.setForeground(TEXT_PRIMARY);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setFont(button.getFont().deriveFont(Font.BOLD, 14f));
		button.setCursor(new Cursor(Cursor.HAND_CURSOR));
		button.setOpaque(true);
	}

	/**
	 * Applique le style à un bouton secondaire (lien).
	 */
	public static void styleLinkButton(JButton button) {
		button.setBackground(BACKGROUND_PRIMARY);
		button.setForeground(TEXT_SECONDARY);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setContentAreaFilled(false);
		button.setFont(button.getFont().deriveFont(12f));
		button.setCursor(new Cursor(Cursor.HAND_CURSOR));
	}

	/**
	 * Crée une bordure pour les champs de saisie.
	 */
	private static Border createInputBorder() {
		return BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(BACKGROUND_TERTIARY, 1),
			BorderFactory.createEmptyBorder(10, 10, 10, 10)
		);
	}
}
