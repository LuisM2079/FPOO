/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

import java.io.IOException;

/**
 *
 * @author luism
 */
public class Json {

    private final String text;
    private int position;

    public Json(String text) {
        this.text = text;
        this.position = 0;
    }

    public static String quote(String value) {
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case (char) 34 -> sb.append("\\\"");
                case (char) 92 -> sb.append("\\\\");
                case (char) 10 -> sb.append("\\n");
                case (char) 13 -> sb.append("\\r");
                case (char) 9 -> sb.append("\\t");
                case (char) 8 -> sb.append("\\b");
                case (char) 12 -> sb.append("\\f");
                default -> {
                    if (c < 32) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.append("\"").toString();
    }

    private IOException error(String message) {
        return new IOException("Invalid JSON at position " + position + ": " + message);
    }

    private void skipWhitespace() {
        while (position < text.length() && Character.isWhitespace(text.charAt(position))) {
            position++;
        }
    }

    public boolean consumeIf(char expected) {
        skipWhitespace();
        if (position < text.length() && text.charAt(position) == expected) {
            position++;
            return true;
        }
        return false;
    }

    public void expect(char expected) throws IOException {
        if (!consumeIf(expected)) {
            throw error("expected '" + expected + "'");
        }
    }

    public void expectEnd() throws IOException {
        skipWhitespace();
        if (position < text.length()) {
            throw error("unexpected content after the end");
        }
    }

    public String readString() throws IOException {
        expect((char) 34);
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (position >= text.length()) {
                throw error("unterminated string");
            }
            char c = text.charAt(position++);
            if (c == 34) {
                return sb.toString();
            }
            if (c < 32) {
                throw error("control character in string");
            }
            if (c != 92) {
                sb.append(c);
                continue;
            }
            if (position >= text.length()) {
                throw error("unterminated escape");
            }
            char e = text.charAt(position++);
            switch (e) {
                case (char) 34 -> sb.append((char) 34);
                case (char) 92 -> sb.append((char) 92);
                case '/' -> sb.append('/');
                case 'b' -> sb.append((char) 8);
                case 'f' -> sb.append((char) 12);
                case 'n' -> sb.append((char) 10);
                case 'r' -> sb.append((char) 13);
                case 't' -> sb.append((char) 9);
                case 'u' -> {
                    if (position + 4 > text.length()) {
                        throw error("invalid unicode escape");
                    }
                    try {
                        sb.append((char) Integer.parseInt(text.substring(position, position + 4), 16));
                    } catch (NumberFormatException ex) {
                        throw error("invalid unicode escape");
                    }
                    position += 4;
                }
                default -> throw error("invalid escape");
            }
        }
    }

    public int readInt() throws IOException {
        skipWhitespace();
        int start = position;
        if (position < text.length() && text.charAt(position) == '-') {
            position++;
        }
        int digits = position;
        while (position < text.length() && Character.isDigit(text.charAt(position))) {
            position++;
        }
        if (position == digits) {
            throw error("expected an integer");
        }
        try {
            return Integer.parseInt(text.substring(start, position));
        } catch (NumberFormatException e) {
            throw error("integer out of range");
        }
    }
}
