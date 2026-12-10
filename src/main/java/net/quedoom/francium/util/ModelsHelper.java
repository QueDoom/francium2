package net.quedoom.francium.util;

import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.quedoom.francium.Francium;

import java.util.Optional;

public class ModelsHelper {
    public static class Items {
        public static ModelTemplate sewer(String parent, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Francium.of("input/sewer/" + parent)), Optional.empty(), requiredTextureKeys);
        }
        public static ModelTemplate sewer(String parent, String variant, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Francium.of("input/sewer/" + parent)), Optional.of(variant), requiredTextureKeys);
        }

        // helper method for creating Models
        public static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Francium.of("input/" + parent)), Optional.empty(), requiredTextureKeys);
        }

        // helper method for creating Models with variants
        public static ModelTemplate block(String parent, String variant, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Francium.of("input/" + parent)), Optional.of(variant), requiredTextureKeys);
        }
        // helper method for creating Models
        public static ModelTemplate item(String parent, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Francium.of("item/" + parent)), Optional.empty(), requiredTextureKeys);
        }

        // helper method for creating Models with variants
        public static ModelTemplate item(String parent, String variant, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Francium.of("item/" + parent)), Optional.of(variant), requiredTextureKeys);
        }

        public static class TextureSlots {

        }

        public static class TextureMappings {

        }
    }

    public static class Blocks {


        public static class TextureSlots {

        }

        public static class TextureMappings {

        }
    }
}
