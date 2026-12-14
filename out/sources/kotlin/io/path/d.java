package kotlin.io.path;

import j$.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
abstract class d extends PathsKt__PathRecursiveFunctionsKt {
    public static final String b(Path path) {
        Intrinsics.j(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }
}
