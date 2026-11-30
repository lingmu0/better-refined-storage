package net.xuwu.bettersophisticatedstorage.common;

/** Default exclusions used on both sides before adding any network slots. */
public final class SidebarGuiBlacklist
{
    private static final ClassValue<Boolean> DEFAULT_MATCHES = new ClassValue<>()
    {
        @Override
        protected Boolean computeValue(Class<?> type)
        {
            String name = type.getName();
            String simpleName = name.substring(name.lastIndexOf('.') + 1);
            return name.startsWith("com.refinedmods.refinedstorage.")
                    || name.startsWith("com.wintercogs.beyonddimensions.")
                    || name.startsWith("appeng.client.gui.me.")
                    || name.startsWith("appeng.menu.me.")
                    || name.equals("appeng.menu.implementations.PatternAccessTermMenu")
                    || name.startsWith("de.mari_023.ae2wtlib.")
                    || name.equals("net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$ItemPickerMenu")
                    || (simpleName.contains("Terminal")
                        && (simpleName.endsWith("Screen") || simpleName.endsWith("Menu")
                            || simpleName.endsWith("Gui") || simpleName.endsWith("GUI")
                            || simpleName.endsWith("Container")))
                    || (type.getSuperclass() != null && get(type.getSuperclass()));
        }
    };

    private SidebarGuiBlacklist()
    {
    }

    public static boolean isExcluded(Class<?> type)
    {
        return DEFAULT_MATCHES.get(type);
    }
}
