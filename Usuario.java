/*
Registro: AuthService crea salt y hash, construye new Usuario(nombre, salt, hash) y lo guarda con UsuariosRepoCSV.
Login: AuthService pide a UsuariosRepoCSV.buscar(nombre) un Usuario; con su salt y hash verifica la contraseña.
Usuario.java es el modelo (la ficha) de cada usuario en tu sistema. Solo guarda los datos mínimos que necesitas para autenticar:
*/

public class Usuario {
    private final String nombre;     // unico diferente
    private final String saltB64;    // salt aleatorio en Base64, generado al registrarse
    private final String hashB64;    // hash PBKDF2 de la contraseña (en Base64)

    public Usuario(String nombre, String saltB64, String hashB64) {
        this.nombre = nombre;
        this.saltB64 = saltB64;
        this.hashB64 = hashB64;
    }

    public String nombre()  { 
        return nombre; 
    }

    public String saltB64() { 
        return saltB64; 
    }

    public String hashB64() { 
        return hashB64; 
    }
}
