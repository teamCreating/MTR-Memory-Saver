package site.benli06;

import org.mtr.libraries.de.javagl.obj.Obj;
import org.mtr.libraries.de.javagl.obj.ObjUtils;
import org.mtr.libraries.de.javagl.obj.ReadableObj;

/** MTR's writeVertex reads three independent corner indices, never a unified vertex index. */
public final class ObjFaceInput {
    private ObjFaceInput() {}

    public static Obj triangles(ReadableObj input) {
        if (!(input instanceof Obj obj)) return ObjUtils.convertToRenderable(input);
        boolean triangles = true;
        for (int i = 0; i < obj.getNumFaces(); i++) {
            var face = obj.getFace(i);
            if (!face.containsTexCoordIndices() || !face.containsNormalIndices() || face.getNumVertices() < 3)
                return ObjUtils.convertToRenderable(input);
            if (face.getNumVertices() != 3) triangles = false;
        }
        return triangles ? obj : ObjUtils.triangulate(obj);
    }
}
