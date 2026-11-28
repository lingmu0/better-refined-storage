package net.xuwu.bettersophisticatedstorage.client;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGlobalGuiHandler;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.ResourceLocation;
import net.xuwu.bettersophisticatedstorage.BetterSophisticatedStorage;

import java.util.Collection;
import java.util.List;

/** Keeps JEI's item list clear of the Refined Storage sidebar when it is visible. */
@JeiPlugin
public final class JeiCompatPlugin implements IModPlugin
{
    @Override
    public ResourceLocation getPluginUid()
    {
        return ResourceLocation.fromNamespaceAndPath(BetterSophisticatedStorage.MODID, "jei");
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration)
    {
        registration.addGlobalGuiHandler(new IGlobalGuiHandler()
        {
            @Override
            public Collection<Rect2i> getGuiExtraAreas()
            {
                Screen screen = Minecraft.getInstance().screen;
                if (!(screen instanceof SidebarScreenAccess host)
                        || host.bss$isSidebarExcludedScreen()
                        || !host.bss$isSidebarEnabled()
                        || host.bss$getSearchBox() == null
                        || host.bss$isSidebarHidden()
                        || !ClientStorageState.available())
                {
                    return List.of();
                }

                return List.of(new Rect2i(host.bss$getSidebarX(), host.bss$getSidebarY(),
                        SidebarRenderer.WIDTH, SidebarRenderer.getPanelHeight()));
            }
        });
    }
}
