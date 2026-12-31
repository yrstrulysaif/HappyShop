package ci553.happyshop.utility;

/**
 * UIStyle is a centralized Java final class that holds all JavaFX UI-related style and size constants
 * used across all client views in the system.
 *
 * These values are grouped here rather than being hardcoded throughout the codebase:
 * - improves maintainability, ensures style consistency,
 * - avoids hardcoded values scattered across the codebase.
 *
 * Theme (ui-theme branch):
 * All windows now share one visual theme based on the HappyShop logo:
 * navy (#033D89) for titles and main actions, orange (#FE7102) for highlights,
 * a light grey-blue background (#F4F6FA) and the Comfortaa font (Aakerlund, 2010).
 * The colours and font are defined once as constants below and reused by every style,
 * so the whole theme can be changed in one place.
 *
 * Example usages:
 * - UIStyle.HistoryWinHeight for setting the height of the order history window
 * - UIStyle.labelStyle for applying consistent styling to labels
 *
 * Design rationale:
 * - Declared as a final class: prevents inheritance and misuse
 * - Private constructor: prevents instantiation (this is a static-only utility class)
 * - Holds only static constants: ensures minimal memory usage and clean syntax
 */

public final class UIStyle {

    //private constructor prevents instantiation
    private UIStyle() {
        throw new UnsupportedOperationException("UIStyle is a utility class");
    }

    // ===================== Theme colours and font =====================
    public static final String NAVY = "#033D89";          // logo blue: titles, main buttons
    public static final String ORANGE = "#FE7102";        // logo orange: highlights, key actions
    public static final String BACKGROUND = "#F4F6FA";    // window background
    public static final String SURFACE = "#FFFFFF";       // cards, text areas
    public static final String NAVY_TINT = "#EEF3FB";     // light blue panels and labels
    public static final String ORANGE_TINT = "#FFF1E6";   // light orange panels
    public static final String TEXT = "#1A2233";          // normal text
    public static final String BORDER = "#C9D3E3";        // borders
    public static final String GREY = "#6B7280";          // secondary buttons
    public static final String DANGER = "#C0392B";        // errors and warnings

    public static final String FONT = "-fx-font-family: 'Comfortaa'; ";
    private static final String ROUNDED = "-fx-background-radius: 6; -fx-border-radius: 6; ";

    // ===================== Window sizes =====================
    public static final int customerWinWidth = 700;
    public static final int customerWinHeight = 300;
    public static final int removeProNotifierWinWidth = customerWinWidth / 2 + 160;
    public static final int removeProNotifierWinHeight = 230;

    public static final int pickerWinWidth = 310;
    public static final int pickerWinHeight = 300;

    public static final int orderDashBoardWinWidth = 210;
    public static final int orderDashBoardWinHeight = 300;

    public static final int warehouseWinWidth = 700;
    public static final int warehouseWinHeight = 300;
    public static final int AlertSimulatorWinWidth = 300;
    public static final int AlertSimulatorWinHeight = 170;
    public static final int HistoryWinWidth = 300;
    public static final int HistoryWinHeight = 140;

    public static final int EmergencyExitWinWidth = 200;
    public static final int EmergencyExitWinHeight = 300;

    // ===================== Button styles =====================
    // Outline button: white with navy text and border (Search, Cancel, Check Out, ...)
    public static final String buttonStyle = FONT + ROUNDED +
            "-fx-font-size: 13px; -fx-background-color: " + SURFACE + "; " +
            "-fx-text-fill: " + NAVY + "; -fx-border-color: " + NAVY + "; -fx-cursor: hand;";
    // Orange filled button (was green): main positive action, e.g. Edit
    public static final String greenFillBtnStyle = FONT + ROUNDED +
            "-fx-background-color: " + ORANGE + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;";
    // Grey filled button: secondary action, e.g. Delete, Clear, Cancel
    public static final String grayFillBtnStyle = FONT + ROUNDED +
            "-fx-background-color: " + GREY + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;";
    // Navy filled button (was blue): submit actions, e.g. Submit, Add New Product
    public static final String blueFillBtnStyle = FONT + ROUNDED +
            "-fx-background-color: " + NAVY + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;";
    // Red filled button: dangerous actions
    public static final String redFillBtnStyle = FONT + ROUNDED +
            "-fx-background-color: " + DANGER + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;";
    // Bold orange button (was purple)
    public static final String boldPurpleFillBtnStyle = FONT + ROUNDED +
            "-fx-background-color: " + ORANGE + "; -fx-text-fill: white; -fx-font-size: 14px; " +
            "-fx-font-weight: bold; -fx-cursor: hand;";

    // ===================== Label styles =====================
    public static final String labelStyle = FONT +
            "-fx-font-weight: bold; -fx-font-size: 14px; " +
            "-fx-text-fill: " + NAVY + "; -fx-background-color: " + NAVY_TINT + "; " +
            "-fx-padding: 2 0 2 0; -fx-background-radius: 4;";
    public static final String labelTitleStyle = FONT +
            "-fx-font-weight: bold; -fx-font-size: 15px; -fx-text-fill: " + NAVY + ";";
    public static final String labelMulLineStyle = FONT +
            "-fx-font-size: 15px; -fx-text-fill: " + TEXT + "; " +
            "-fx-background-color: " + NAVY_TINT + "; -fx-padding: 4 8 4 8; -fx-background-radius: 6;";
    public static final String labelPriceStyle = FONT +
            "-fx-font-size: 16px; -fx-text-fill: " + ORANGE + "; " +
            "-fx-background-color: " + ORANGE_TINT + "; -fx-padding: 2 6 2 6; -fx-background-radius: 4;";
    public static final String labelLowStockStyle = FONT +
            "-fx-font-size: 12px; -fx-text-fill: " + DANGER + ";";

    // ===================== TextField / TextArea styles =====================
    private static final String FOCUS = "-fx-focus-color: " + ORANGE + "; -fx-faint-focus-color: transparent; ";
    public static final String textFieldStyle = FONT + FOCUS +
            "-fx-font-size: 15px; -fx-text-fill: " + TEXT + ";";
    public static final String customerTextFieldStyle = FONT + FOCUS +
            "-fx-font-size: 14px; -fx-pref-width: 175px; -fx-text-fill: " + TEXT + ";";
    public static final String warehouseProductFormTextFieldStyle = FONT + FOCUS +
            "-fx-font-size: 14px; -fx-pref-width: 80px; -fx-text-fill: " + TEXT + ";";
    public static final String smallTextFieldStyle = FONT + FOCUS + "-fx-font-size: 14px;";
    public static final String tinyTextFieldStyle = FONT + FOCUS + "-fx-font-size: 12px;";

    // ===================== Styles for AlertSimulator =====================
    public static final String alertBtnStyle = FONT + ROUNDED +
            "-fx-background-color: " + ORANGE + "; -fx-text-fill: white; " +
            "-fx-font-size: 12px; -fx-font-weight: bold; -fx-cursor: hand;";
    public static final String alertTitleLabelStyle = FONT +
            "-fx-font-size: 16px; -fx-font-weight: bold; " +
            "-fx-text-fill: " + DANGER + "; -fx-background-color: " + ORANGE_TINT + "; " +
            "-fx-padding: 2 6 2 6; -fx-background-radius: 4;";
    public static final String alertContentTextAreaStyle = FONT +
            "-fx-font-size: 14px; -fx-font-weight: normal; " +
            "-fx-control-inner-background: " + ORANGE_TINT + "; -fx-text-fill: " + NAVY + ";";
    public static final String alertContentUserActionStyle = FONT +
            "-fx-font-size: 14px; -fx-font-weight: normal; -fx-text-fill: " + NAVY + ";";

    // ListView, used in warehouse search page, display a list of products
    public static final String listViewStyle = FONT +
            "-fx-border-color: " + BORDER + "; -fx-border-width: 1px; " +
            "-fx-background-color: " + SURFACE + "; -fx-font-size: 14px;";

    // ComboBox style, used in warehouse stock management page
    public static final String comboBoxStyle = FONT +
            "-fx-font-weight: bold; -fx-font-size: 14px;";

    public static final String manageStockEditChildStyle =
            "-fx-background-color: " + SURFACE + "; -fx-border-color: " + BORDER + "; " +
                    "-fx-border-width: 1px; -fx-padding: 5px; -fx-background-radius: 8; -fx-border-radius: 8;";

    public static final String manageStockNewChildStyle =
            "-fx-background-color: " + ORANGE_TINT + "; -fx-border-color: " + ORANGE + "; " +
                    "-fx-border-width: 1px; -fx-padding: 5px; -fx-background-radius: 8; -fx-border-radius: 8;";

    // ===================== Root (window background) styles =====================
    // All windows now share the same background so the system looks like one product.
    // The old names are kept for now so the views do not need to change in this step.
    private static final String ROOT = FONT + "-fx-padding: 8px; -fx-background-color: ";
    public static final String rootStyleGreen = ROOT + BACKGROUND + ";";
    public static final String rootStyleBlue = ROOT + NAVY_TINT + ";";
    public static final String rootStyleGray = ROOT + BACKGROUND + ";";
    public static final String rootStyleYellow = ROOT + BACKGROUND + ";";
    public static final String rootStylePink = ROOT + BACKGROUND + ";";

    // Other styles for future use
    public static final String tooltipStyle = FONT +
            "-fx-background-color: " + NAVY + "; -fx-text-fill: white;";
    public static final String rootVipCustomerStyle = ROOT + ORANGE_TINT + ";";
    public static final String spinnerArrowStyle = "-fx-font-size: 12px; -fx-padding: 0;";
}