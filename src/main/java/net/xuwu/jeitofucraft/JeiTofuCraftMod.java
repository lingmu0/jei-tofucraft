package net.xuwu.jeitofucraft;

import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkConstants;

@Mod(JeiTofuCraftMod.MOD_ID)
public final class JeiTofuCraftMod {
    public static final String MOD_ID = "jei_tofucraft";

    public JeiTofuCraftMod() {
        ModLoadingContext.get().registerExtensionPoint(
                IExtensionPoint.DisplayTest.class,
                () -> new IExtensionPoint.DisplayTest(
                        () -> NetworkConstants.IGNORESERVERONLY,
                        (remote, isServer) -> true
                )
        );
    }
}
