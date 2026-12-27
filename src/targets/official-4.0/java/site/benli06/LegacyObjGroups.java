package site.benli06;

import java.util.AbstractMap;
import java.util.Set;
import java.util.function.BiConsumer;
import org.mtr.libraries.de.javagl.obj.Obj;
import org.mtr.libraries.de.javagl.obj.ObjSplitting;
import org.mtr.libraries.de.javagl.obj.ObjUtils;
import org.mtr.libraries.de.javagl.obj.ReadableObj;

/** Both 4.0.5 split results are consumed immediately via Map.forEach in native order. */
public final class LegacyObjGroups extends AbstractMap<String, Obj> {
    private final ReadableObj source;
    private final boolean materials;

    public LegacyObjGroups(ReadableObj source, boolean materials) {
        this.source = source;
        this.materials = materials;
    }

    @Override public void forEach(BiConsumer<? super String, ? super Obj> action) {
        int count = materials ? source.getNumMaterialGroups() : source.getNumGroups();
        for (int i = 0; i < count; i++) {
            var group = materials ? source.getMaterialGroup(i) : source.getGroup(i);
            if (group.getNumFaces() > 0)
                action.accept(group.getName(), ObjUtils.groupToObj(source, group, null));
        }
    }

    @Override public Set<Entry<String, Obj>> entrySet() {
        return (materials ? ObjSplitting.splitByMaterialGroups(source)
                : ObjSplitting.splitByGroups(source)).entrySet();
    }
}
