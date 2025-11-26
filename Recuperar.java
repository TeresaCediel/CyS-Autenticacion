/** Utilidad para descifrar indicando el ID. Lee de ./<id>/ y escribe RECUPERADO_<nombre> en el directorio actual. */
public class Recuperar {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("Uso: java Recuperar <ID>");
            System.out.println("Ejemplo: java Recuperar 001 o simplemente 1, 22, 105...");
            return;
        }
        String idBruto = args[0].trim();
        String idNormalizado = idBruto;
        if (idBruto.matches("\\d+")) {
            int valor = Integer.parseInt(idBruto);
            idNormalizado = String.format("%03d", valor);
        }
        Cifrado.descifrarArchivoYVolcar(idNormalizado);
    }
}
