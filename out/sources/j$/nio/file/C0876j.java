package j$.nio.file;

import java.security.PrivilegedAction;

/* JADX INFO: renamed from: j$.nio.file.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0876j implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        j$.nio.file.spi.c cVarA = j$.adapter.b.a();
        String property = System.getProperty("java.nio.file.spi.DefaultFileSystemProvider");
        if (property != null) {
            for (String str : property.split(",")) {
                try {
                    cVarA = (j$.nio.file.spi.c) Class.forName(str, true, ClassLoader.getSystemClassLoader()).getDeclaredConstructor(j$.nio.file.spi.c.class).newInstance(cVarA);
                    if (!cVarA.l().equals("file")) {
                        throw new Error("Default provider must use scheme 'file'");
                    }
                } catch (Exception e7) {
                    throw new Error(e7);
                }
            }
        }
        return cVarA;
    }
}
