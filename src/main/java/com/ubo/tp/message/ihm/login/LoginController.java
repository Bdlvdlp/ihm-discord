package main.java.com.ubo.tp.message.ihm.login;

import java.util.Set;

import javax.swing.JOptionPane;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.core.database.IDatabase;
import main.java.com.ubo.tp.message.core.database.DbConnector;
import main.java.com.ubo.tp.message.core.session.ISession;
import main.java.com.ubo.tp.message.datamodel.User;

/**
 * Contrôleur pour la gestion du login (inscription et connexion).
 */
public class LoginController {

	/**
	 * Vue de login.
	 */
	protected LoginView mLoginView;

	/**
	 * Connecteur à la base de données.
	 */
	protected DbConnector mDbConnector;

	/**
	 * Gestionnaire de données.
	 */
	protected DataManager mDataManager;

	/**
	 * Base de données.
	 */
	protected IDatabase mDatabase;

	/**
	 * Session utilisateur.
	 */
	protected ISession mSession;

	/**
	 * Constructeur.
	 */
	public LoginController(LoginView loginView, DbConnector dbConnector, DataManager dataManager, IDatabase database, ISession session) {
		this.mLoginView = loginView;
		this.mDbConnector = dbConnector;
		this.mDataManager = dataManager;
		this.mDatabase = database;
		this.mSession = session;

		this.initListeners();
	}

	/**
	 * Initialisation des listeners.
	 */
	private void initListeners() {
		// Bouton inscription
		mLoginView.getSignUpPanel().getSignUpButton().addActionListener(e -> handleSignUp());

		// Bouton connexion
		mLoginView.getSignInPanel().getSignInButton().addActionListener(e -> handleSignIn());
	}

	/**
	 * Gère l'inscription d'un nouvel utilisateur.
	 */
	private void handleSignUp() {
		String name = mLoginView.getSignUpPanel().getName();
		String tag = mLoginView.getSignUpPanel().getTag();
		String password = mLoginView.getSignUpPanel().getPassword();

		// Validation des champs obligatoires (SRS-MAP-USR-002)
		if (name.isEmpty() || tag.isEmpty()) {
			JOptionPane.showMessageDialog(
				mLoginView,
				"Le nom et le tag sont obligatoires.",
				"Erreur",
				JOptionPane.ERROR_MESSAGE
			);
			return;
		}

		// Vérification de l'unicité du tag (SRS-MAP-USR-003)
		if (isTagExists(tag)) {
			JOptionPane.showMessageDialog(
				mLoginView,
				"Ce tag est déjà utilisé. Veuillez en choisir un autre.",
				"Erreur",
				JOptionPane.ERROR_MESSAGE
			);
			return;
		}

		// Création de l'utilisateur (SRS-MAP-USR-001)
		User newUser = new User(tag, password, name);
		mDbConnector.addUser(newUser);

		// Écriture du fichier utilisateur pour persistance
		mDataManager.sendUser(newUser);

		// Connexion automatique après inscription
		mSession.connect(newUser);

		JOptionPane.showMessageDialog(
			mLoginView,
			"Compte créé avec succès ! Bienvenue " + name + " (@" + tag + ")",
			"Inscription réussie",
			JOptionPane.INFORMATION_MESSAGE
		);
	}

	/**
	 * Gère la connexion d'un utilisateur existant.
	 */
	private void handleSignIn() {
		String tag = mLoginView.getSignInPanel().getTag();

		// Validation du champ
		if (tag.isEmpty()) {
			JOptionPane.showMessageDialog(
				mLoginView,
				"Le tag est obligatoire.",
				"Erreur",
				JOptionPane.ERROR_MESSAGE
			);
			return;
		}

		// Recherche de l'utilisateur (SRS-MAP-USR-004)
		User user = findUserByTag(tag);

		if (user == null) {
			JOptionPane.showMessageDialog(
				mLoginView,
				"Aucun compte trouvé avec ce tag.",
				"Erreur",
				JOptionPane.ERROR_MESSAGE
			);
			return;
		}

		// Connexion
		mSession.connect(user);

		JOptionPane.showMessageDialog(
			mLoginView,
			"Connexion réussie ! Bienvenue " + user.getName() + " (@" + user.getUserTag() + ")",
			"Connexion réussie",
			JOptionPane.INFORMATION_MESSAGE
		);
	}

	/**
	 * Vérifie si un tag existe déjà dans la base de données.
	 */
	private boolean isTagExists(String tag) {
		Set<User> users = mDatabase.getUsers();
		for (User user : users) {
			if (user.getUserTag().equalsIgnoreCase(tag)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Recherche un utilisateur par son tag.
	 */
	private User findUserByTag(String tag) {
		Set<User> users = mDatabase.getUsers();
		for (User user : users) {
			if (user.getUserTag().equalsIgnoreCase(tag)) {
				return user;
			}
		}
		return null;
	}
}
