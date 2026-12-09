package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Clase contenedora de Excepciones Personalizadas y sus métodos de validación.
 * @author Nikol Daniela
 */
public class Excepciones {

    // 1. DEFINICIÓN DE EXCEPCIONES PERSONALIZADAS

    public static class DatoNumericoInvalidoException extends Exception {
        public DatoNumericoInvalidoException(String mensaje) {
            super(mensaje); 
        }
    }

    public static class IpInvalidaException extends Exception {
        public IpInvalidaException(String mensaje) {
            super(mensaje);
        
        }
    }

    public static class CorreoInvalidoException extends Exception {
        public CorreoInvalidoException(String mensaje) {
            super(mensaje);
        }
    }

    public static class FechaInvalidaException extends Exception {
        public FechaInvalidaException(String mensaje) { 
            super(mensaje); 
        }
    }

    public static class SkuInvalidoException extends Exception {
        public SkuInvalidoException(String mensaje) { 
            super(mensaje); 
        }
    }

    public static class PasswordInvalidaException extends Exception {
        public PasswordInvalidaException(String mensaje) {
            super(mensaje); 
        }
    }

    public static class NombreInvalidoException extends Exception {
        public NombreInvalidoException(String mensaje) { 
            super(mensaje); 
        }
    }
    
    public static class CodigoAlfanumericoInvalidoException extends Exception {
        public CodigoAlfanumericoInvalidoException(String mensaje) { super(mensaje); }
    }

    // 2. MÉTODOS DE VALIDACIÓN (LANZAN LAS EXCEPCIONES)


    /**
     * Valida Precio/Salario (decimal) o Stock/Cantidad (entero) positivos.
     * @param texto
     * @param nombreCampo
     * @param permiteDecimales
     * @throws controlador.Excepciones.DatoNumericoInvalidoException
     */
    public static void validarNumero(String texto, String nombreCampo, boolean permiteDecimales) 
            throws DatoNumericoInvalidoException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new DatoNumericoInvalidoException("El campo '" + nombreCampo + "' no puede estar vacío.");
        }
        try {
            if (permiteDecimales) {
                double val = Double.parseDouble(texto.trim());
                if (val < 0) throw new DatoNumericoInvalidoException("El '" + nombreCampo + "' no puede ser negativo.");
            } else {
                // Usamos Long para que acepte números enteros largos como teléfonos (ej. 3201112233)
                long val = Long.parseLong(texto.trim());
                if (val < 0) throw new DatoNumericoInvalidoException("El '" + nombreCampo + "' no puede ser negativo.");
            }
        } catch (NumberFormatException e) {
            String tipo = permiteDecimales ? "un número válido (ej. 1500.50)" : "un número entero sin decimales";
            throw new DatoNumericoInvalidoException("El campo '" + nombreCampo + "' solo acepta " + tipo + ".");
        }
    }


    /**
     * Valida direcciones IPv4 estándar (0.0.0.0 a 255.255.255.255).
     */
    public static void validarIP(String ip) throws IpInvalidaException {
        if (ip == null || ip.trim().isEmpty()) {
            throw new IpInvalidaException("La dirección IP no puede estar vacía.");
        }
        String regexIP = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";
        if (!ip.trim().matches(regexIP)) {
            throw new IpInvalidaException("Dirección IP inválida. Debe tener formato IPv4 (ej. 192.168.1.1).");
        }
    }

    /**
     * Valida estructura de correo electrónico corporativo.
     */
    public static void validarCorreo(String correo) throws CorreoInvalidoException {
        if (correo == null || correo.trim().isEmpty()) {
            throw new CorreoInvalidoException("El correo corporativo no puede estar vacío.");
        }
        String regexCorreo = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!correo.trim().matches(regexCorreo)) {
            throw new CorreoInvalidoException("Formato de correo electrónico inválido (ej. usuario@empresa.com).");
        }
    }

    /**
     * Valida formato estricto DD/MM/AAAA y que la fecha exista en el calendario (ej. rechaza 31/02/2026).
     * @param fecha
     * @throws controlador.Excepciones.FechaInvalidaException
     */
    public static void validarFecha(String fecha) throws FechaInvalidaException {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new FechaInvalidaException("La fecha no puede estar vacía.");
        }
        try {
            // uuuu con ResolverStyle.STRICT valida años bisiestos y días exactos por mes
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalDate.parse(fecha.trim(), formato);
        } catch (DateTimeParseException e) {
            throw new FechaInvalidaException("Fecha inválida. Use el formato estricto DD/MM/AAAA con una fecha real.");
        }
    }

    /**
     * Valida SKU: 3 letras + guion + 4 números (ej. ELT-4012, longitud exacta de 8).
     */
    public static void validarSKU(String sku) throws SkuInvalidoException {
        if (sku == null || sku.trim().isEmpty()) {
            throw new SkuInvalidoException("El código SKU no puede estar vacío.");
        }
        // 3 letras (mayúsculas o minúsculas), un guion y 4 dígitos
        String regexSKU = "^[A-Za-z]{3}-[0-9]{4}$";
        if (!sku.trim().matches(regexSKU)) {
            throw new SkuInvalidoException("Código SKU inválido. Debe iniciar con 3 letras, guion y 4 números (ej. ELT-4012).");
        }
    }

    /**
     * Valida Password: mín 8 caracteres, 1 mayúscula, 1 dígito y 1 carácter especial.
     * @param password
     * @throws controlador.Excepciones.PasswordInvalidaException
     */
    public static void validarPassword(String password) throws PasswordInvalidaException {
        if (password == null || password.isEmpty()) {
            throw new PasswordInvalidaException("La contraseña no puede estar vacía.");
        }
        // Lookaheads para verificar cada condición en cualquier posición
        String regexPass = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9\\s]).{8,}$";
        if (!password.matches(regexPass)) {
            throw new PasswordInvalidaException(
                "La contraseña debe tener mínimo 8 caracteres, al menos 1 mayúscula, 1 número y 1 carácter especial."
            );
        }
    }
    
    public static void validarCodigoRack(String codigo) throws CodigoAlfanumericoInvalidoException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new CodigoAlfanumericoInvalidoException("El código alfanumérico no puede estar vacío.");
        }
        // Acepta 2 letras, guion y 2 números (ej. RK-01)
        if (!codigo.trim().matches("^[A-Za-z]{2}-[0-9]{2}$")) {
            throw new CodigoAlfanumericoInvalidoException("Código inválido. Debe tener 2 letras, guion y 2 números (ej. RK-01).");
        }
    }

    /**
     * Valida Nombres de usuarios/dispositivos: mín 3 caracteres, permite espacios y tildes, sin símbolos.
     * @param nombre
     * @param tipo
     * @throws controlador.Excepciones.NombreInvalidoException
     */
    public static void validarNombre(String nombre, String tipo) throws NombreInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new NombreInvalidoException("El nombre de " + tipo + " no puede estar vacío.");
        }
        // Letras (incluyendo ñ y tildes) y espacios, con longitud mínima de 3 caracteres
        String regexNombre = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{3,}$";
        if (!nombre.trim().matches(regexNombre)) {
            throw new NombreInvalidoException(
                "El nombre de " + tipo + " debe tener al menos 3 letras, puede contener espacios y no acepta números ni símbolos."
            );
        }
    }
}
