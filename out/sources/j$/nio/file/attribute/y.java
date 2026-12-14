package j$.nio.file.attribute;

import java.nio.file.attribute.PosixFileAttributes;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements BasicFileAttributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PosixFileAttributes f48095a;

    private /* synthetic */ y(PosixFileAttributes posixFileAttributes) {
        this.f48095a = posixFileAttributes;
    }

    public static /* synthetic */ y a(PosixFileAttributes posixFileAttributes) {
        if (posixFileAttributes == null) {
            return null;
        }
        return new y(posixFileAttributes);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v creationTime() {
        return n.b(this.f48095a.creationTime());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof y) {
            obj = ((y) obj).f48095a;
        }
        return this.f48095a.equals(obj);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        return this.f48095a.fileKey();
    }

    public final /* synthetic */ int hashCode() {
        return this.f48095a.hashCode();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        return this.f48095a.isDirectory();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        return this.f48095a.isOther();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        return this.f48095a.isRegularFile();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        return this.f48095a.isSymbolicLink();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v lastAccessTime() {
        return n.b(this.f48095a.lastAccessTime());
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v lastModifiedTime() {
        return n.b(this.f48095a.lastModifiedTime());
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        return this.f48095a.size();
    }
}
