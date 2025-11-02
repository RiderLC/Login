package procesos;

// Creacion de un login para la aplicacion
//

class login {
    // Creacion de los atributos del login
    //Crear un atributo para el nombre de usuario
    //Crear un atributo para la contraseña (password)
    private String nombreUsuario;
    private String password;

    // Crear los constructores del login
    public login(String nombreUsuario, String password) {
        this.nombreUsuario = nombreUsuario;
        this.password = password;
    }

    // Crear un metodo para validar el login
    public boolean validarLogin(String nombreUsuario, String password) {
        return this.nombreUsuario.equals(nombreUsuario) && this.password.equals(password);
    }

}