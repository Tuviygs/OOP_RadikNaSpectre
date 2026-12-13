package ru.nsu.oop.tuviygs.entities.utils;

/**
 * форматирование строки.
 */
public class ShieldingString {

    /**
     * спецсимволы.
     */
    private static final String SPECIAL_SYMBOLS = "\\`*_~[]()#<>|";


    /**
     * экранирование спецсимволов в строке.
     *
     * @param string исходная строка.
     */
    public static String shieldString(String string) {

        StringBuilder formatedString = new StringBuilder(string.length());
        for (int i = 0; i < string.length(); i++) {
            char currentCharacter = string.charAt(i);

            if (SPECIAL_SYMBOLS.indexOf(currentCharacter) != -1) {
                formatedString.append('\\');
            }
            formatedString.append(currentCharacter);
        }

        return formatedString.toString();
    }
}
