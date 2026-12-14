package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import java.io.IOException;

/* JADX INFO: renamed from: j$.nio.file.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0881o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f48114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f48115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BasicFileAttributes f48116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IOException f48117d;

    C0881o(p pVar, Path path, BasicFileAttributes basicFileAttributes) {
        this(pVar, path, basicFileAttributes, null);
    }

    private C0881o(p pVar, Path path, BasicFileAttributes basicFileAttributes, IOException iOException) {
        this.f48114a = pVar;
        this.f48115b = path;
        this.f48116c = basicFileAttributes;
        this.f48117d = iOException;
    }

    C0881o(p pVar, Path path, IOException iOException) {
        this(pVar, path, null, iOException);
    }

    final BasicFileAttributes a() {
        return this.f48116c;
    }

    final Path b() {
        return this.f48115b;
    }

    final IOException c() {
        return this.f48117d;
    }

    final p d() {
        return this.f48114a;
    }
}
