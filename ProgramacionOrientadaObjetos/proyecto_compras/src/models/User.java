package models;

public class User {
    //Atributos
    protected int userId;
    protected String userName;
    protected String userLastName;
    protected String userEmail;
    protected boolean userState;
    
    // Métodos
    
    // Métodos: Sobrecarga Constructores
    
    // Métodos: Setter y Getter

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public boolean isUserState() {
        return userState;
    }

    public void setUserState(boolean userState) {
        this.userState = userState;
    }
    
    // Métodos: Calculados
    
    // Métodos: Persistencia a la Base de Datos (CRUD)
}
