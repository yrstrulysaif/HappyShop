package ci553.happyshop.utility;

import javafx.scene.text.Font;

import java.io.IOException;
import java.io.InputStream;

/**
 * FontLoader loads the Comfortaa font files from the resources folder so that
 * JavaFX can use the font family 'Comfortaa' in UIStyle.
 *
 * It must be called once before any window is shown (see Main.start()).
 * If a font file is missing, the program still runs and JavaFX uses its default font.
 *
 * Font: Comfortaa by Johan Aakerlund (2010), SIL Open Font License 1.1.
 */
public final class FontLoader {

    private static final String[] FONT_FILES = {"/Comfortaa-Regular.ttf", "/Comfortaa-Bold.ttf"};
    private static boolean loaded = false;

    // private constructor prevents instantiation (static-only utility class)
    private FontLoader() {
        throw new UnsupportedOperationException("FontLoader is a utility class");
    }

    /**
     * Loads all theme fonts. Safe to call more than once: fonts are only loaded the first time.
     *
     * @return true if every font file was found and loaded, false otherwise
     */
    public static synchronized boolean loadFonts() {
        if (loaded) {
            return true;
        }
        boolean allLoaded = true;
        for (String file : FONT_FILES) {
            if (loadFont(file) == null) {
                System.err.println("Warning: font not found: " + file + " (default font will be used)");
                allLoaded = false;
            }
        }
        loaded = allLoaded;
        return allLoaded;
    }

    // Loads one font file from the resources folder; returns null if it cannot be loaded.
    private static Font loadFont(String file) {
        try (InputStream in = FontLoader.class.getResourceAsStream(file)) {
            if (in == null) {
                return null;
            }
            return Font.loadFont(in, 14);
        } catch (IOException e) {
            return null;
        }
    }
}