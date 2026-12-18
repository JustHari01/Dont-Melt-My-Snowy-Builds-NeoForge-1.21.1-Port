package dev.hariporter.nomelt;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/** NeoForge version of GauntRecluse's MIT vanilla block-light controls. */
@Mod(NoMeltSnowyBuilds.ID)
public final class NoMeltSnowyBuilds {
    public static final String ID="nomeltsnowybuilds", FILE="no-melt-snowy-builds-neoforge.toml";
    private static final ModConfigSpec.Builder B=new ModConfigSpec.Builder();
    public static final ModConfigSpec.BooleanValue SNOW=B.comment("Whether ordinary snow layers may melt from block-emitted light. Default false.").define("shouldSnowMelt",false);
    public static final ModConfigSpec.IntValue SNOW_LEVEL=B.comment("Compare actual block light strictly greater than this threshold. Default 11.").defineInRange("snowMeltingLightLevel",11,0,15);
    public static final ModConfigSpec.BooleanValue ICE=B.comment("Whether plain ice may melt from block-emitted light. Default true, matching vanilla.").define("shouldIceMelt",true);
    public static final ModConfigSpec.IntValue ICE_LEVEL=B.comment("Default 11. The normal vanilla block opacity is subtracted before the strict comparison.").defineInRange("iceMeltingLightLevel",11,0,15);
    private static final ModConfigSpec SPEC=B.build();
    public NoMeltSnowyBuilds(ModContainer container){container.registerConfig(ModConfig.Type.COMMON,SPEC,FILE);}
    public static boolean shouldSnowMelt(){return SPEC.isLoaded()&&SNOW.get();}
    public static boolean shouldIceMelt(){return !SPEC.isLoaded()||ICE.get();}
    public static int snowThreshold(int original){return SPEC.isLoaded()&&SNOW_LEVEL.get()!=11?SNOW_LEVEL.get():original;}
    public static int iceThreshold(int original){return SPEC.isLoaded()&&ICE_LEVEL.get()!=11?ICE_LEVEL.get():original;}
}
