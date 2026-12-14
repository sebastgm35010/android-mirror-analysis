package j$.nio.file.attribute;

import java.nio.file.attribute.DosFileAttributes;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements BasicFileAttributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DosFileAttributes f48079a;

    private /* synthetic */ i(DosFileAttributes dosFileAttributes) {
        this.f48079a = dosFileAttributes;
    }

    public static /* synthetic */ i a(DosFileAttributes dosFileAttributes) {
        if (dosFileAttributes == null) {
            return null;
        }
        return new i(dosFileAttributes);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v creationTime() {
        return n.b(this.f48079a.creationTime());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof i) {
            obj = ((i) obj).f48079a;
        }
        return this.f48079a.equals(obj);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        return this.f48079a.fileKey();
    }

    public final /* synthetic */ int hashCode() {
        return this.f48079a.hashCode();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        return this.f48079a.isDirectory();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        return this.f48079a.isOther();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        return this.f48079a.isRegularFile();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        return this.f48079a.isSymbolicLink();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v lastAccessTime() {
        return n.b(this.f48079a.lastAccessTime());
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ v lastModifiedTime() {
        return n.b(this.f48079a.lastModifiedTime());
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        return this.f48079a.size();
    }
}
