package j$.nio.file.attribute;

import java.nio.file.attribute.FileTime;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements java.nio.file.attribute.BasicFileAttributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasicFileAttributes f48077a;

    private /* synthetic */ g(BasicFileAttributes basicFileAttributes) {
        this.f48077a = basicFileAttributes;
    }

    public static /* synthetic */ java.nio.file.attribute.BasicFileAttributes a(BasicFileAttributes basicFileAttributes) {
        if (basicFileAttributes == null) {
            return null;
        }
        if (basicFileAttributes instanceof C0867f) {
            return ((C0867f) basicFileAttributes).f48076a;
        }
        if (basicFileAttributes instanceof i) {
            return ((i) basicFileAttributes).f48079a;
        }
        return basicFileAttributes instanceof y ? ((y) basicFileAttributes).f48095a : new g(basicFileAttributes);
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime creationTime() {
        return n.d(this.f48077a.creationTime());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BasicFileAttributes basicFileAttributes = this.f48077a;
        if (obj instanceof g) {
            obj = ((g) obj).f48077a;
        }
        return basicFileAttributes.equals(obj);
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        return this.f48077a.fileKey();
    }

    public final /* synthetic */ int hashCode() {
        return this.f48077a.hashCode();
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        return this.f48077a.isDirectory();
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        return this.f48077a.isOther();
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        return this.f48077a.isRegularFile();
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        return this.f48077a.isSymbolicLink();
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime lastAccessTime() {
        return n.d(this.f48077a.lastAccessTime());
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime lastModifiedTime() {
        return n.d(this.f48077a.lastModifiedTime());
    }

    @Override // java.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        return this.f48077a.size();
    }
}
