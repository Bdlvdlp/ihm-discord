package main.java.com.ubo.tp.message.ihm;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

/**
 * Classe de la vue principale de l'application.
 */
public class MessageAppMainView extends JFrame {

	/**
	 * Constructeur.
	 */
	public MessageAppMainView() {
		this.initGui();
	}

	/**
	 * Initialisation de l'interface graphique.
	 */
	private void initGui() {
		this.initFrame();
		this.initMenuBar();
	}

	/**
	 * Initialisation de la fenêtre.
	 */
	private void initFrame() {
		// Titre de la fenêtre
		this.setTitle("MessageApp");

		// Chargement et ajout de l'icône
		ImageIcon icon = new ImageIcon(getClass().getResource("/images/logo_50.png"));
		this.setIconImage(icon.getImage());

		// Configuration de la fenêtre
		this.setSize(800, 600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
	}

	/**
	 * Initialisation de la barre de menu.
	 */
	private void initMenuBar() {
		JMenuBar menuBar = new JMenuBar();

		menuBar.add(this.createFileMenu());
		menuBar.add(this.createHelpMenu());

		this.setJMenuBar(menuBar);
	}

	/**
	 * Création du menu Fichier.
	 */
	private JMenu createFileMenu() {
		JMenu fileMenu = new JMenu("Fichier");

		JMenuItem quitItem = new JMenuItem("Quitter");
		quitItem.setIcon(new ImageIcon(getClass().getResource("/images/exitIcon_20.png")));
		quitItem.setToolTipText("Fermer l'application");
		quitItem.addActionListener(e -> System.exit(0));

		fileMenu.add(quitItem);

		return fileMenu;
	}

	/**
	 * Création du menu Aide (?).
	 */
	private JMenu createHelpMenu() {
		JMenu helpMenu = new JMenu("?");

		JMenuItem aboutItem = new JMenuItem("A propos");
		aboutItem.addActionListener(e -> showAboutDialog());

		helpMenu.add(aboutItem);

		return helpMenu;
	}

	/**
	 * Affiche la boîte de dialogue "A propos".
	 */
	private void showAboutDialog() {
		ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo_50.png"));
		JOptionPane.showMessageDialog(
			this,
			"UBO M2-TIIL\nDépartement Informatique",
			"A propos",
			JOptionPane.INFORMATION_MESSAGE,
			logoIcon
		);
	}
}
