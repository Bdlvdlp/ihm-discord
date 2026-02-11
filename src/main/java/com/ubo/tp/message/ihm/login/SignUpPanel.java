package main.java.com.ubo.tp.message.ihm.login;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import main.java.com.ubo.tp.message.ihm.theme.DiscordTheme;

/**
 * Panneau d'inscription (création de compte).
 */
@SuppressWarnings("serial")
public class SignUpPanel extends JPanel {

	/**
	 * Champ de saisie du nom.
	 */
	protected JTextField mNameField;

	/**
	 * Champ de saisie du tag.
	 */
	protected JTextField mTagField;

	/**
	 * Champ de saisie du mot de passe.
	 */
	protected JPasswordField mPasswordField;

	/**
	 * Bouton de création de compte.
	 */
	protected JButton mSignUpButton;

	/**
	 * Bouton pour basculer vers la connexion.
	 */
	protected JButton mSwitchToSignInButton;

	/**
	 * Constructeur.
	 */
	public SignUpPanel() {
		this.initGui();
	}

	/**
	 * Initialisation de l'interface graphique.
	 */
	private void initGui() {
		this.setLayout(new GridBagLayout());
		DiscordTheme.stylePanel(this);

		// Label titre
		JLabel titleLabel = new JLabel("Créer un compte");
		DiscordTheme.styleTitleLabel(titleLabel);
		this.add(titleLabel, new GridBagConstraints(
			0, 0,
			2, 1,
			0, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.NONE,
			new Insets(10, 10, 30, 10),
			0, 0
		));

		// Label nom
		JLabel nameLabel = new JLabel("NOM D'UTILISATEUR");
		DiscordTheme.styleLabel(nameLabel);
		this.add(nameLabel, new GridBagConstraints(
			0, 1,
			2, 1,
			0, 0,
			GridBagConstraints.WEST,
			GridBagConstraints.NONE,
			new Insets(5, 10, 5, 10),
			0, 0
		));

		// Champ nom
		mNameField = new JTextField(25);
		DiscordTheme.styleTextField(mNameField);
		this.add(mNameField, new GridBagConstraints(
			0, 2,
			2, 1,
			1, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.HORIZONTAL,
			new Insets(0, 10, 15, 10),
			0, 0
		));

		// Label tag
		JLabel tagLabel = new JLabel("TAG");
		DiscordTheme.styleLabel(tagLabel);
		this.add(tagLabel, new GridBagConstraints(
			0, 3,
			2, 1,
			0, 0,
			GridBagConstraints.WEST,
			GridBagConstraints.NONE,
			new Insets(5, 10, 5, 10),
			0, 0
		));

		// Champ tag
		mTagField = new JTextField(25);
		DiscordTheme.styleTextField(mTagField);
		this.add(mTagField, new GridBagConstraints(
			0, 4,
			2, 1,
			1, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.HORIZONTAL,
			new Insets(0, 10, 15, 10),
			0, 0
		));

		// Label mot de passe
		JLabel passwordLabel = new JLabel("MOT DE PASSE");
		DiscordTheme.styleLabel(passwordLabel);
		this.add(passwordLabel, new GridBagConstraints(
			0, 5,
			2, 1,
			0, 0,
			GridBagConstraints.WEST,
			GridBagConstraints.NONE,
			new Insets(5, 10, 5, 10),
			0, 0
		));

		// Champ mot de passe
		mPasswordField = new JPasswordField(25);
		DiscordTheme.stylePasswordField(mPasswordField);
		this.add(mPasswordField, new GridBagConstraints(
			0, 6,
			2, 1,
			1, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.HORIZONTAL,
			new Insets(0, 10, 20, 10),
			0, 0
		));

		// Bouton créer compte
		mSignUpButton = new JButton("Continuer");
		DiscordTheme.stylePrimaryButton(mSignUpButton);
		this.add(mSignUpButton, new GridBagConstraints(
			0, 7,
			2, 1,
			1, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.HORIZONTAL,
			new Insets(10, 10, 10, 10),
			0, 10
		));

		// Bouton basculer vers connexion (avec HTML pour colorier "Se connecter")
		mSwitchToSignInButton = new JButton("<html>Tu as déjà un compte ? <font color='#5865F2'>Se connecter</font></html>");
		DiscordTheme.styleLinkButton(mSwitchToSignInButton);
		this.add(mSwitchToSignInButton, new GridBagConstraints(
			0, 8,
			2, 1,
			0, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.NONE,
			new Insets(5, 10, 10, 10),
			0, 0
		));
	}

	/**
	 * Retourne le nom saisi.
	 */
	public String getName() {
		return mNameField.getText().trim();
	}

	/**
	 * Retourne le tag saisi.
	 */
	public String getTag() {
		return mTagField.getText().trim();
	}

	/**
	 * Retourne le mot de passe saisi.
	 */
	public String getPassword() {
		return new String(mPasswordField.getPassword()).trim();
	}

	/**
	 * Retourne le bouton de création de compte.
	 */
	public JButton getSignUpButton() {
		return mSignUpButton;
	}

	/**
	 * Retourne le bouton de basculement vers connexion.
	 */
	public JButton getSwitchToSignInButton() {
		return mSwitchToSignInButton;
	}

	/**
	 * Réinitialise les champs.
	 */
	public void reset() {
		mNameField.setText("");
		mTagField.setText("");
		mPasswordField.setText("");
	}
}
