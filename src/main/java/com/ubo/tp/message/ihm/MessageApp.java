package main.java.com.ubo.tp.message.ihm;

import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.core.database.DbConnector;
import main.java.com.ubo.tp.message.core.database.IDatabase;
import main.java.com.ubo.tp.message.core.session.ISession;
import main.java.com.ubo.tp.message.core.session.ISessionObserver;
import main.java.com.ubo.tp.message.datamodel.User;
import main.java.com.ubo.tp.message.ihm.home.HomeView;
import main.java.com.ubo.tp.message.ihm.login.LoginController;
import main.java.com.ubo.tp.message.ihm.login.LoginView;

/**
 * Classe principale l'application.
 *
 * @author S.Lucas
 */
public class MessageApp implements ISessionObserver {
	/**
	 * Gestionnaire de données.
	 */
	protected DataManager mDataManager;

	/**
	 * Connecteur à la base de données.
	 */
	protected DbConnector mDbConnector;

	/**
	 * Base de données.
	 */
	protected IDatabase mDatabase;

	/**
	 * Session utilisateur.
	 */
	protected ISession mSession;

	/**
	 * Vue principale de l'application.
	 */
	protected MessageAppMainView mMainView;

	/**
	 * Vue de login.
	 */
	protected LoginView mLoginView;

	/**
	 * Contrôleur de login.
	 */
	protected LoginController mLoginController;

	/**
	 * Constructeur.
	 *
	 * @param dataManager
	 * @param dbConnector
	 * @param database
	 * @param session
	 */
	public MessageApp(DataManager dataManager, DbConnector dbConnector, IDatabase database, ISession session) {
		this.mDataManager = dataManager;
		this.mDbConnector = dbConnector;
		this.mDatabase = database;
		this.mSession = session;

		// S'abonner aux événements de session
		this.mSession.addObserver(this);
	}

	/**
	 * Initialisation de l'application.
	 */
	public void init() {
		// Init du look and feel de l'application
		this.initLookAndFeel();

		// Initialisation de l'IHM
		this.initGui();

		// Initialisation du répertoire d'échange
		this.initDirectory();
	}

	/**
	 * Initialisation du look and feel de l'application.
	 */
	protected void initLookAndFeel() {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			System.err.println("Erreur lors de l'initialisation du Look and Feel : " + e.getMessage());
		}
	}

	/**
	 * Initialisation de l'interface graphique.
	 */
	protected void initGui() {
		// Création de la vue principale
		mMainView = new MessageAppMainView(mSession);

		// Création de la vue de login
		mLoginView = new LoginView();
		mLoginController = new LoginController(mLoginView, mDbConnector, mDataManager, mDatabase, mSession);

		// Afficher le panneau de login dans la fenêtre principale
		mMainView.setContentPane(mLoginView);
	}

	/**
	 * Initialisation du répertoire d'échange (depuis la conf ou depuis un file
	 * chooser). <br/>
	 * <b>Le chemin doit obligatoirement avoir été saisi et être valide avant de
	 * pouvoir utiliser l'application</b>
	 */
	protected void initDirectory() {
		String defaultDirectoryPath = "C:\\Users\\bapti\\Documents\\UBO\\M2\\IHM\\MessageApp";
		File selectedDirectory = null;

		while (!isValidExchangeDirectory(selectedDirectory)) {
			JFileChooser fileChooser = new JFileChooser();
			fileChooser.setDialogTitle("Choisir le répertoire d'échange");
			fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
			fileChooser.setAcceptAllFileFilterUsed(false);
			// Pré-sélection du dossier par défaut
			fileChooser.setCurrentDirectory(new File(defaultDirectoryPath));

			int result = fileChooser.showOpenDialog(mMainView);

			if (result == JFileChooser.APPROVE_OPTION) {
				selectedDirectory = fileChooser.getSelectedFile();

				if (!isValidExchangeDirectory(selectedDirectory)) {
					JOptionPane.showMessageDialog(
						mMainView,
						"Le répertoire sélectionné n'est pas valide.\nVeuillez choisir un répertoire accessible en lecture et écriture.",
						"Répertoire invalide",
						JOptionPane.ERROR_MESSAGE
					);
				}
			} else {
				// L'utilisateur a annulé, on quitte l'application
				System.exit(0);
			}
		}

		// Initialisation avec le répertoire valide
		initDirectory(selectedDirectory.getAbsolutePath());
	}

	/**
	 * Indique si le fichier donné est valide pour servir de répertoire d'échange
	 *
	 * @param directory , Répertoire à tester.
	 */
	protected boolean isValidExchangeDirectory(File directory) {
		// Valide si répertoire disponible en lecture et écriture
		return directory != null && directory.exists() && directory.isDirectory() && directory.canRead()
				&& directory.canWrite();
	}

	/**
	 * Initialisation du répertoire d'échange.
	 *
	 * @param directoryPath
	 */
	protected void initDirectory(String directoryPath) {
		mDataManager.setExchangeDirectory(directoryPath);
	}

	/**
	 * Affiche l'application.
	 */
	public void show() {
		mMainView.setVisible(true);
	}

	@Override
	public void notifyLogin(User connectedUser) {
		System.out.println("[SESSION] Utilisateur connecté : " + connectedUser.getName() + " (@" + connectedUser.getUserTag() + ")");
		// Basculer vers la vue d'accueil
		HomeView homeView = new HomeView(mSession, mDataManager);
		mMainView.updateDisconnectMenuState();
		mMainView.setContentPane(homeView);
		mMainView.revalidate();
		mMainView.repaint();
	}

	@Override
	public void notifyLogout() {
		System.out.println("[SESSION] Utilisateur déconnecté");
		// Revenir à l'écran de login
		mMainView.updateDisconnectMenuState();
		mMainView.setContentPane(mLoginView);
		mMainView.revalidate();
		mMainView.repaint();
	}

}
