package j$.nio.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.util.Set;

/* JADX INFO: renamed from: j$.nio.file.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0873g extends AbstractC0875i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileSystem f48101a;

    private C0873g(FileSystem fileSystem) {
        this.f48101a = fileSystem;
    }

    public static /* synthetic */ AbstractC0875i k(FileSystem fileSystem) {
        if (fileSystem == null) {
            return null;
        }
        return fileSystem instanceof C0874h ? ((C0874h) fileSystem).f48102a : new C0873g(fileSystem);
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ Iterable a() {
        return this.f48101a.getFileStores();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ Path b(String str, String[] strArr) {
        return x.n(this.f48101a.getPath(str, strArr));
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ F c(String str) {
        return D.b(this.f48101a.getPathMatcher(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f48101a.close();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final Iterable d() {
        return new B(this.f48101a.getRootDirectories());
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ String e() {
        return this.f48101a.getSeparator();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0873g) {
            obj = ((C0873g) obj).f48101a;
        }
        return this.f48101a.equals(obj);
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ j$.nio.file.attribute.E f() {
        return j$.nio.file.attribute.E.a(this.f48101a.getUserPrincipalLookupService());
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ boolean g() {
        return this.f48101a.isReadOnly();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ O h() {
        return O.a(this.f48101a.newWatchService());
    }

    public final /* synthetic */ int hashCode() {
        return this.f48101a.hashCode();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ j$.nio.file.spi.c i() {
        return j$.nio.file.spi.a.B(this.f48101a.provider());
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ boolean isOpen() {
        return this.f48101a.isOpen();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final /* synthetic */ Set j() {
        return this.f48101a.supportedFileAttributeViews();
    }
}
