package main.java.com.ubo.tp.message.ihm.login;

import java.awt.CardLayout;

import javax.swing.JPanel;

/**
 * Vue de login contenant les panneaux d'inscription et de connexion.
 */
public class LoginView extends JPanel {

	/**
	 * Constante pour le panneau d'inscription.
	 */
	public static final String SIGN_UP_PANEL = "SIGN_UP";

	/**
	 * Constante pour le panneau de connexion.
	 */
	public static final String SIGN_IN_PANEL = "SIGN_IN";

	/**
	 * Layout pour la navigation entre panneaux.
	 */
	protected CardLayout mCardLayout;

	/**
	 * Panneau d'inscription.
	 */
	protected SignUpPanel mSignUpPanel;

	/**
	 * Panneau de connexion.
	 */
	protected SignInPanel mSignInPanel;

	/**
	 * Constructeur.
	 */
	public LoginView() {
		this.initGui();
		this.initListeners();
	}

	/**
	 * Initialisation de l'interface graphique.
	 */
	private void initGui() {
		mCardLayout = new CardLayout();
		this.setLayout(mCardLayout);

		mSignUpPanel = new SignUpPanel();
		mSignInPanel = new SignInPanel();

		this.add(mSignUpPanel, SIGN_UP_PANEL);
		this.add(mSignInPanel, SIGN_IN_PANEL);

		// Afficher le panneau d'inscription par défaut
		mCardLayout.show(this, SIGN_UP_PANEL);
	}

	/**
	 * Initialisation des listeners pour la navigation.
	 */
	private void initListeners() {
		// Basculer vers connexion
		mSignUpPanel.getSwitchToSignInButton().addActionListener(e -> showSignInPanel());

		// Basculer vers inscription
		mSignInPanel.getSwitchToSignUpButton().addActionListener(e -> showSignUpPanel());
	}

	/**
	 * Affiche le panneau d'inscription.
	 */
	public void showSignUpPanel() {
		mSignUpPanel.reset();
		mCardLayout.show(this, SIGN_UP_PANEL);
	}

	/**
	 * Affiche le panneau de connexion.
	 */
	public void showSignInPanel() {
		mSignInPanel.reset();
		mCardLayout.show(this, SIGN_IN_PANEL);
	}

	/**
	 * Retourne le panneau d'inscription.
	 */
	public SignUpPanel getSignUpPanel() {
		return mSignUpPanel;
	}

	/**
	 * Retourne le panneau de connexion.
	 */
	public SignInPanel getSignInPanel() {
		return mSignInPanel;
	}
}
