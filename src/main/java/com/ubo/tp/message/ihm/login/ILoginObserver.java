package main.java.com.ubo.tp.message.ihm.login;

/**
 * Interface pour observer les événements de login.
 */
public interface ILoginObserver {

	/**
	 * Appelé lors d'une demande d'inscription.
	 *
	 * @param name     Nom de l'utilisateur.
	 * @param tag      Tag de l'utilisateur.
	 * @param password Mot de passe.
	 */
	void onSignUpRequested(String name, String tag, String password);

	/**
	 * Appelé lors d'une demande de connexion.
	 *
	 * @param tag Tag de l'utilisateur.
	 */
	void onSignInRequested(String tag);
}
