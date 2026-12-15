package hu.balazsfalvi.arrp.mdc.domain.email.banadmin;


import hu.balazsfalvi.arrp.mdc.domain.email.MailLanguage;
import hu.balazsfalvi.arrp.mdc.domain.email.MailMessageParams;

public interface BanAdminNotification {
	void sendBanAdminNotification(Credentials credentials);

	interface Credentials {
		static Credentials getInstance(String recipients, String username, boolean banned, MailLanguage language, String colorTheme) {
			return new CredentialsImpl(recipients, username, banned, language, colorTheme);
		}

		MailMessageParams getMailMessageParams();
	}
}
