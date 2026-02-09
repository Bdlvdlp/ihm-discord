package main.java.com.ubo.tp.message.ihm;

import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

import main.java.com.ubo.tp.message.core.DataManager;

/**
 * Classe principale l'application.
 *
 * @author S.Lucas
 */
public class MessageApp {
	/**
	 * Base de données.
	 */
	protected DataManager mDataManager;

	/**
	 * Vue principale de l'application.
	 */
	protected MessageAppMainView mMainView;

	/**
	 * Constructeur.
	 *
	 * @param dataManager
	 */
	public MessageApp(DataManager dataManager) {
		this.mDataManager = dataManager;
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
		mMainView = new MessageAppMainView();
	}

	/**
	 * Initialisation du répertoire d'échange (depuis la conf ou depuis un file
	 * chooser). <br/>
	 * <b>Le chemin doit obligatoirement avoir été saisi et être valide avant de
	 * pouvoir utiliser l'application</b>
	 */
	protected void initDirectory() {
		File selectedDirectory = null;

		while (!isValidExchangeDirectory(selectedDirectory)) {
			JFileChooser fileChooser = new JFileChooser();
			fileChooser.setDialogTitle("Choisir le répertoire d'échange");
			fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
			fileChooser.setAcceptAllFileFilterUsed(false);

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

	public void show() {
		mMainView.setVisible(true);
	}
}
