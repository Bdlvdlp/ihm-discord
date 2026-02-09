package main.java.com.ubo.tp.message.ihm.login;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Panneau d'inscription (création de compte).
 */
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

		// Label titre
		JLabel titleLabel = new JLabel("Créer un compte");
		titleLabel.setFont(titleLabel.getFont().deriveFont(20f));
		this.add(titleLabel, new GridBagConstraints(
			0, 0,  // gridx, gridy
			2, 1,  // gridwidth, gridheight
			0, 0,  // weightx, weighty
			GridBagConstraints.CENTER,  // anchor
			GridBagConstraints.NONE,    // fill
			new Insets(10, 10, 20, 10), // insets
			0, 0   // ipadx, ipady
		));

		// Label nom
		JLabel nameLabel = new JLabel("Nom :");
		this.add(nameLabel, new GridBagConstraints(
			0, 1,
			1, 1,
			0, 0,
			GridBagConstraints.EAST,
			GridBagConstraints.NONE,
			new Insets(5, 10, 5, 5),
			0, 0
		));

		// Champ nom
		mNameField = new JTextField(20);
		this.add(mNameField, new GridBagConstraints(
			1, 1,
			1, 1,
			1, 0,
			GridBagConstraints.WEST,
			GridBagConstraints.HORIZONTAL,
			new Insets(5, 5, 5, 10),
			0, 0
		));

		// Label tag
		JLabel tagLabel = new JLabel("Tag (@) :");
		this.add(tagLabel, new GridBagConstraints(
			0, 2,
			1, 1,
			0, 0,
			GridBagConstraints.EAST,
			GridBagConstraints.NONE,
			new Insets(5, 10, 5, 5),
			0, 0
		));

		// Champ tag
		mTagField = new JTextField(20);
		this.add(mTagField, new GridBagConstraints(
			1, 2,
			1, 1,
			1, 0,
			GridBagConstraints.WEST,
			GridBagConstraints.HORIZONTAL,
			new Insets(5, 5, 5, 10),
			0, 0
		));

		// Label mot de passe
		JLabel passwordLabel = new JLabel("Mot de passe :");
		this.add(passwordLabel, new GridBagConstraints(
			0, 3,
			1, 1,
			0, 0,
			GridBagConstraints.EAST,
			GridBagConstraints.NONE,
			new Insets(5, 10, 5, 5),
			0, 0
		));

		// Champ mot de passe
		mPasswordField = new JPasswordField(20);
		this.add(mPasswordField, new GridBagConstraints(
			1, 3,
			1, 1,
			1, 0,
			GridBagConstraints.WEST,
			GridBagConstraints.HORIZONTAL,
			new Insets(5, 5, 5, 10),
			0, 0
		));

		// Bouton créer compte
		mSignUpButton = new JButton("Créer un compte");
		this.add(mSignUpButton, new GridBagConstraints(
			0, 4,
			2, 1,
			0, 0,
			GridBagConstraints.CENTER,
			GridBagConstraints.NONE,
			new Insets(20, 10, 5, 10),
			0, 0
		));

		// Bouton basculer vers connexion
		mSwitchToSignInButton = new JButton("Déjà un compte ? Se connecter");
		this.add(mSwitchToSignInButton, new GridBagConstraints(
			0, 5,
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
