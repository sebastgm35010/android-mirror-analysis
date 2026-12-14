package j$.desugar.sun.nio.fs;

import j$.nio.file.EnumC0861a;
import j$.nio.file.Path;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.InterfaceC0866e;
import j$.nio.file.attribute.v;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class b implements InterfaceC0866e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final HashSet f48002b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f48003a;

    static {
        String[] strArr = {"size", "creationTime", "lastAccessTime", "lastModifiedTime", "fileKey", "isDirectory", "isRegularFile", "isSymbolicLink", "isOther"};
        int i7 = q.f48044b;
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < 9; i8++) {
            hashSet.add(strArr[i8]);
        }
        f48002b = hashSet;
    }

    public b(Path path) {
        this.f48003a = path;
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final void b(v vVar, v vVar2, v vVar3) {
        this.f48003a.toFile().setLastModified(vVar.K(TimeUnit.MILLISECONDS));
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* bridge */ /* synthetic */ String name() {
        return "basic";
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final BasicFileAttributes readAttributes() {
        boolean z6;
        Path path = this.f48003a;
        path.getFileSystem().i().a(path, new EnumC0861a[0]);
        File file = path.toFile();
        v vVarX = v.x(file.lastModified(), TimeUnit.MILLISECONDS);
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        try {
            File file2 = file.getParent() == null ? file : new File(file.getParentFile().getCanonicalFile(), file.getName());
            z6 = !file2.getCanonicalFile().equals(file2.getAbsoluteFile());
        } catch (IOException unused) {
            z6 = false;
        }
        return new c(vVarX, vVarX, vVarX, zIsFile, zIsDirectory, z6, (zIsFile || zIsDirectory || z6) ? false : true, file.length(), Integer.valueOf(file.hashCode()));
    }
}
