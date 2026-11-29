package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // Es un problema comparar Strings con "==" porque "==" compara las referencias en memoria
        // (si ambos apuntan al mismo objeto) y no el contenido de texto real. Para comparar el
        // contenido de dos Strings de forma segura en Java siempre se debe usar .equals().
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}