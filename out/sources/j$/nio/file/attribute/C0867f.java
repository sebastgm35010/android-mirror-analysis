package j$.nio.file.attribute;

import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.PosixFileAttributes;

/* JADX INFO: renamed from: j$.nio.file.attribute.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0867f implements BasicFileAttributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.nio.file.attribute.BasicFileAttributes f48076a;

    private /* synthetic */ C0867f(java.nio.file.attribute.BasicFileAttributes basicFileAttributes) {
        this.f48076a = basicFileAttributes;
    }

    public static /* synthetic */ BasicFileAttributes a(java.nio.file.attribute.BasicFileAttributes basicFileAttributes) {
        if (basicFileAttributes == null) {
            return null;
        }
        if (basicFileAttributes instanceof g) {
            return ((g) basicFileAttributes).f48077a;
        }
        if (basicFileAttributes instanceof DosFileAttributes) {
            return i.a((DosFileAttributes) basicFileAttributes);
        }
        return basicFileAttributes instanceof PosixFileAttributes ? y.a((PosixFileAttributes) basicFileAttributes) : new C0867f(basicFileAttributes);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v creationTime() {
        return n.b(this.f48076a.creationTime());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0867f) {
            obj = ((C0867f) obj).f48076a;
        }
        return this.f48076a.equals(obj);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        return this.f48076a.fileKey();
    }

    public final /* synthetic */ int hashCode() {
        return this.f48076a.hashCode();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        return this.f48076a.isDirectory();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        return this.f48076a.isOther();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        return this.f48076a.isRegularFile();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        return this.f48076a.isSymbolicLink();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v lastAccessTime() {
        return n.b(this.f48076a.lastAccessTime());
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v lastModifiedTime() {
        return n.b(this.f48076a.lastModifiedTime());
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        return this.f48076a.size();
    }
}
