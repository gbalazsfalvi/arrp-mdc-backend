package hu.balazsfalvi.arrp.mdc.domain.admin;

public interface AdminSecurityManager {
    String hashPassword(String plaintext);
    boolean checkBCrypt(String candidatePassword, String storedPassword);
}
