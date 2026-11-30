package net.xuwu.bettersophisticatedstorage.client;

import java.util.function.ToIntFunction;

/** Width-aware text fitting with the active font's metrics and Unicode-safe truncation. */
public final class SidebarText
{
    private static final String[] AMOUNT_UNITS = {"", "K", "M", "B", "T", "Qa", "Qi"};

    private SidebarText()
    {
    }

    /** Null lets vanilla omit the count for a normalized single-item display stack. */
    public static String amountLabel(long amount)
    {
        if (amount == 1L)
        {
            return null;
        }
        int unit = 0;
        long tenths = 0;
        while (amount >= 1_000L)
        {
            tenths = amount % 1_000L / 100L;
            amount /= 1_000L;
            unit++;
        }
        String whole = Long.toString(amount);
        return (tenths == 0L ? whole : whole + "." + tenths) + AMOUNT_UNITS[unit];
    }

    public static String ellipsize(String text, int maxWidth, ToIntFunction<String> width)
    {
        if (maxWidth <= 0)
        {
            return "";
        }
        if (width.applyAsInt(text) <= maxWidth)
        {
            return text;
        }
        String suffix = "...";
        while (width.applyAsInt(suffix) > maxWidth)
        {
            suffix = suffix.substring(0, suffix.length() - 1);
        }
        int end = text.length();
        while (end > 0 && width.applyAsInt(text.substring(0, end) + suffix) > maxWidth)
        {
            end = text.offsetByCodePoints(end, -1);
        }
        return text.substring(0, end) + suffix;
    }
}
