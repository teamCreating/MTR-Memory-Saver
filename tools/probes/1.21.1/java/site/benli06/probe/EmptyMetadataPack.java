package site.benli06.probe;

import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;

interface EmptyMetadataPack extends PackResources {
    @Override default <T> T getMetadataSection(MetadataSectionSerializer<T> section) { return null; }
}
