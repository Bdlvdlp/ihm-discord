package main.java.com.ubo.tp.message.ihm.login;

import java.awt.CardLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import main.java.com.ubo.tp.message.ihm.theme.DiscordTheme;

/**
 * Vue de login contenant les panneaux d'inscription et de connexion.
 */
@SuppressWarnings("serial")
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
	 * Panneau conteneur des cartes.
	 */
	protected JPanel mCardContainer;

	/**
	 * Panneau d'inscription.
	 */
	protected SignUpPanel mSignUpPanel;

	/**
	 * Panneau de connexion.
	 */
	protected SignInPanel mSignInPanel;

	/**
	 * Observer pour les événements de login.
	 */
	protected ILoginObserver mObserver;

	/**
	 * Constructeur.
	 */
	public LoginView() {
		this.initGui();
		this.initListeners();
	}

	/**
	 * Définit l'observer pour les événements de login.
	 */
	public void setObserver(ILoginObserver observer) {
		this.mObserver = observer;
	}

	/**
	 * Initialisation de l'interface graphique.
	 */
	private void initGui() {
		// Layout principal pour centrer le formulaire
		this.setLayout(new GridBagLayout());
		DiscordTheme.stylePanel(this);

		// Conteneur pour les cartes (formulaires)
		mCardContainer = new JPanel();
		mCardLayout = new CardLayout();
		mCardContainer.setLayout(mCardLayout);
		DiscordTheme.stylePanel(mCardContainer);

		mSignUpPanel = new SignUpPanel();
		mSignInPanel = new SignInPanel();

		mCardContainer.add(mSignUpPanel, SIGN_UP_PANEL);
		mCardContainer.add(mSignInPanel, SIGN_IN_PANEL);

		// Ajouter le conteneur centré
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.fill = GridBagConstraints.NONE;
		this.add(mCardContainer, gbc);

		// Afficher le panneau d'inscription par défaut
		mCardLayout.show(mCardContainer, SIGN_IN_PANEL);
	}

	/**
	 * Initialisation des listeners pour la navigation.
	 */
	private void initListeners() {
		// Basculer vers connexion
		mSignUpPanel.getSwitchToSignInButton().addActionListener(e -> showSignInPanel());

		// Basculer vers inscription
		mSignInPanel.getSwitchToSignUpButton().addActionListener(e -> showSignUpPanel());

		// Bouton inscription -> notifier l'observer
		mSignUpPanel.getSignUpButton().addActionListener(e -> {
			if (mObserver != null) {
				mObserver.onSignUpRequested(
					mSignUpPanel.getName(),
					mSignUpPanel.getTag(),
					mSignUpPanel.getPassword()
				);
			}
		});

		// Bouton connexion -> notifier l'observer
		mSignInPanel.getSignInButton().addActionListener(e -> {
			if (mObserver != null) {
				mObserver.onSignInRequested(mSignInPanel.getTag());
			}
		});
	}

	/**
	 * Affiche le panneau d'inscription.
	 */
	public void showSignUpPanel() {
		mSignUpPanel.reset();
		mCardLayout.show(mCardContainer, SIGN_UP_PANEL);
	}

	/**
	 * Affiche le panneau de connexion.
	 */
	public void showSignInPanel() {
		mSignInPanel.reset();
		mCardLayout.show(mCardContainer, SIGN_IN_PANEL);
	}

	/**
	 * Affiche un message d'erreur.
	 */
	public void showError(String message) {
		JOptionPane.showMessageDialog(
			this,
			message,
			"Erreur",
			JOptionPane.ERROR_MESSAGE
		);
	}

	/**
	 * Affiche un message de succès.
	 */
	public void showSuccess(String title, String message) {
		JOptionPane.showMessageDialog(
			this,
			message,
			title,
			JOptionPane.INFORMATION_MESSAGE
		);
	}
}
