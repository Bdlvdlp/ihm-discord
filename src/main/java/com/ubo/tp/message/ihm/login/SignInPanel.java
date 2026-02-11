package main.java.com.ubo.tp.message.ihm.login;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import main.java.com.ubo.tp.message.ihm.theme.DiscordTheme;

/**
 * Panneau de connexion.
 */
@SuppressWarnings("serial")
public class SignInPanel extends JPanel {

	/**
	 * Champ de saisie du tag.
	 */
	protected JTextField mTagField;

	/**
	 * Bouton de connexion.
	 */
	protected JButton mSignInButton;

	/**
	 * Bouton pour basculer vers l'inscription.
	 */
	protected JButton mSwitchToSignUpButton;

	/**
	 * Constructeur.
	 */
	public SignInPanel() {
		this.initGui();
	}

	/**
	 * Initialisation de l'interface graphique.
	 */
	private void initGui() {
		this.setLayout(new GridBagLayout());
		DiscordTheme.stylePanel(this);

		// Label titre
		JLabel titleLabel = new JLabel("Content de te revoir !");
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

		// Label tag
		JLabel tagLabel = new JLabel("TAG");
		DiscordTheme.styleLabel(tagLabel);
		this.add(tagLabel, new GridBagConstraints(
			0, 1,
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
			0, 2,
			2, 1,
			1, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.HORIZONTAL,
			new Insets(0, 10, 20, 10),
			0, 0
		));

		// Bouton connexion
		mSignInButton = new JButton("Connexion");
		DiscordTheme.stylePrimaryButton(mSignInButton);
		this.add(mSignInButton, new GridBagConstraints(
			0, 3,
			2, 1,
			1, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.HORIZONTAL,
			new Insets(10, 10, 10, 10),
			0, 10
		));

		// Bouton basculer vers inscription (avec HTML pour colorier "S'inscrire")
		mSwitchToSignUpButton = new JButton("<html>Tu n'as pas de compte ? <font color='#5865F2'>S'inscrire</font></html>");
		DiscordTheme.styleLinkButton(mSwitchToSignUpButton);
		this.add(mSwitchToSignUpButton, new GridBagConstraints(
			0, 4,
			2, 1,
			0, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.NONE,
			new Insets(5, 10, 10, 10),
			0, 0
		));
	}

	/**
	 * Retourne le tag saisi.
	 */
	public String getTag() {
		return mTagField.getText().trim();
	}

	/**
	 * Retourne le bouton de connexion.
	 */
	public JButton getSignInButton() {
		return mSignInButton;
	}

	/**
	 * Retourne le bouton de basculement vers inscription.
	 */
	public JButton getSwitchToSignUpButton() {
		return mSwitchToSignUpButton;
	}

	/**
	 * Réinitialise les champs.
	 */
	public void reset() {
		mTagField.setText("");
	}
}
