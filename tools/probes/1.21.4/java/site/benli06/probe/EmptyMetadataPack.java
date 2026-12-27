package site.benli06.probe;

import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.metadata.MetadataSectionType;

interface EmptyMetadataPack extends PackResources {
    @Override default <T> T getMetadataSection(MetadataSectionType<T> section) { return null; }
}
