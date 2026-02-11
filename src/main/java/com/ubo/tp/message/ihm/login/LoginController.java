package main.java.com.ubo.tp.message.ihm.login;

import java.util.Set;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.core.database.IDatabase;
import main.java.com.ubo.tp.message.core.database.DbConnector;
import main.java.com.ubo.tp.message.core.session.ISession;
import main.java.com.ubo.tp.message.datamodel.User;

/**
 * Contrôleur pour la gestion du login (inscription et connexion).
 */
public class LoginController implements ILoginObserver {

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

		// S'enregistrer comme observer de la vue
		this.mLoginView.setObserver(this);
	}

	@Override
	public void onSignUpRequested(String name, String tag, String password) {
		// Validation des champs obligatoires (SRS-MAP-USR-002)
		if (name.isEmpty() || tag.isEmpty()) {
			mLoginView.showError("Le nom et le tag sont obligatoires.");
			return;
		}

		// Vérification de l'unicité du tag (SRS-MAP-USR-003)
		if (isTagExists(tag)) {
			mLoginView.showError("Ce tag est déjà utilisé. Veuillez en choisir un autre.");
			return;
		}

		// Création de l'utilisateur (SRS-MAP-USR-001)
		User newUser = new User(tag, password, name);
		mDbConnector.addUser(newUser);

		// Écriture du fichier utilisateur pour persistance
		mDataManager.sendUser(newUser);

		// Connexion automatique après inscription
		mSession.connect(newUser);

		mLoginView.showSuccess("Inscription réussie", "Compte créé avec succès ! Bienvenue " + name + " (@" + tag + ")");
	}

	@Override
	public void onSignInRequested(String tag) {
		// Validation du champ
		if (tag.isEmpty()) {
			mLoginView.showError("Le tag est obligatoire.");
			return;
		}

		// Recherche de l'utilisateur (SRS-MAP-USR-004)
		User user = findUserByTag(tag);

		if (user == null) {
			mLoginView.showError("Aucun compte trouvé avec ce tag.");
			return;
		}

		// Connexion
		mSession.connect(user);

		mLoginView.showSuccess("Connexion réussie", "Bienvenue " + user.getName() + " (@" + user.getUserTag() + ")");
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
