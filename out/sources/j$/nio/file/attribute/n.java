package j$.nio.file.attribute;

import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {
    public static FileAttribute a(java.nio.file.attribute.FileAttribute fileAttribute) {
        if (fileAttribute == null) {
            return null;
        }
        return e(fileAttribute.value()) ? new l(fileAttribute) : j.a(fileAttribute);
    }

    public static v b(FileTime fileTime) {
        if (fileTime == null) {
            return null;
        }
        return v.H(fileTime.toMillis());
    }

    public static java.nio.file.attribute.FileAttribute c(FileAttribute fileAttribute) {
        if (fileAttribute == null) {
            return null;
        }
        return e(fileAttribute.value()) ? new m(fileAttribute) : k.a(fileAttribute);
    }

    public static FileTime d(v vVar) {
        if (vVar == null) {
            return null;
        }
        return FileTime.fromMillis(vVar.Z());
    }

    private static boolean e(Object obj) {
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set.isEmpty()) {
            return false;
        }
        Object next = set.iterator().next();
        return (next instanceof z) || (next instanceof PosixFilePermission);
    }
}
