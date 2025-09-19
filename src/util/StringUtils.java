package util;

/**
 * 🛠️ UTILIDADES: Métodos helper para manejo de strings y formateo
 *
 * PRINCIPIO APLICADO: DRY (Don't Repeat Yourself)
 * - Centraliza funciones comunes de formateo
 * - Reutilizable en todo el proyecto
 * - Fácil de testear y mantener
 */
public class StringUtils {

    /**
     * 🎯 MÉTODO: Capitalizar primera letra de cada palabra
     * CONCEPTO: Utility method - función helper reutilizable
     *
     * @param text Texto a capitalizar
     * @return Texto con primera letra de cada palabra en mayúscula
     */
    public static String capitalizeFirstLetter(String text) {
        if (text == null || text.trim().isEmpty()) {
            return text;
        }

        String[] words = text.trim().toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                result.append(Character.toUpperCase(words[i].charAt(0)));
                if (words[i].length() > 1) {
                    result.append(words[i].substring(1));
                }
            }

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    /**
     * 🎯 MÉTODO: Validar que un string no esté vacío
     * CONCEPTO: Validation utility - centralizar validaciones comunes
     */
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /**
     * 🎯 MÉTODO: Formatear texto con padding para alineación
     * CONCEPTO: Formatting utility - mejorar presentación
     */
    public static String padRight(String text, int length) {
        if (text == null) text = "";
        if (text.length() >= length) return text;

        StringBuilder sb = new StringBuilder(text);
        while (sb.length() < length) {
            sb.append(" ");
        }
        return sb.toString();
    }

    /**
     * 🎯 MÉTODO: Limpiar input del usuario
     * CONCEPTO: Input sanitization - limpiar entrada de usuario
     */
    public static String cleanInput(String input) {
        if (input == null) return "";
        return input.trim().replaceAll("\\s+", " ");
    }
}
