package fn10.mods.tribulations.reg;

import fn10.mods.tribulations.Tribulations;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;

import java.util.HashMap;
import java.util.function.Function;

import static fn10.mods.tribulations.Tribulations.id;

public class TSoundEvents {
    public static final HashMap<String, String> subs = new HashMap<>();

    public static final SoundEvent INSIGHT_EFFECT = make("Gains Insight", "insight_effect", SoundEvent::createVariableRangeEvent);

    //-----------------------------


    public static void reg() {

    }

    public static SoundEvent make(String subtitle, String id, Function<Identifier, SoundEvent> supp) {
        ResourceKey<SoundEvent> key = create(id);
        if (Boolean.parseBoolean(System.getProperty("fabric.datagen"))) {
            subs.put("sound."+ Tribulations.MOD_ID+"."+id, subtitle);
        }
        return register(key, supp.apply(key.identifier()));
    }

    public static SoundEvent register(ResourceKey<SoundEvent> SoundEventKey, SoundEvent event) {
        // Register the SoundEvent.
        return Registry.register(BuiltInRegistries.SOUND_EVENT, SoundEventKey, event);
    }

    public static ResourceKey<SoundEvent> create(String name) {
        // Create the SoundEvent key.
        return ResourceKey.create(Registries.SOUND_EVENT, id(name));
    }
}
