package j$.nio.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.PathMatcher;
import java.nio.file.WatchService;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.spi.FileSystemProvider;
import java.util.Set;

/* JADX INFO: renamed from: j$.nio.file.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0874h extends FileSystem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0875i f48102a;

    private /* synthetic */ C0874h(AbstractC0875i abstractC0875i) {
        this.f48102a = abstractC0875i;
    }

    public static /* synthetic */ FileSystem a(AbstractC0875i abstractC0875i) {
        if (abstractC0875i == null) {
            return null;
        }
        return abstractC0875i instanceof C0873g ? ((C0873g) abstractC0875i).f48101a : new C0874h(abstractC0875i);
    }

    @Override // java.nio.file.FileSystem, java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f48102a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        AbstractC0875i abstractC0875i = this.f48102a;
        if (obj instanceof C0874h) {
            obj = ((C0874h) obj).f48102a;
        }
        return abstractC0875i.equals(obj);
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Iterable getFileStores() {
        return this.f48102a.a();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ java.nio.file.Path getPath(String str, String[] strArr) {
        return Path.Wrapper.convert(this.f48102a.b(str, strArr));
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ PathMatcher getPathMatcher(String str) {
        return E.a(this.f48102a.c(str));
    }

    @Override // java.nio.file.FileSystem
    public final Iterable getRootDirectories() {
        return new B(this.f48102a.d());
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ String getSeparator() {
        return this.f48102a.e();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ UserPrincipalLookupService getUserPrincipalLookupService() {
        j$.nio.file.attribute.E eF = this.f48102a.f();
        int i7 = j$.nio.file.attribute.F.f48072a;
        if (eF == null) {
            return null;
        }
        return eF.f48071a;
    }

    public final /* synthetic */ int hashCode() {
        return this.f48102a.hashCode();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ boolean isOpen() {
        return this.f48102a.isOpen();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ boolean isReadOnly() {
        return this.f48102a.g();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ WatchService newWatchService() {
        O oH = this.f48102a.h();
        if (oH == null) {
            return null;
        }
        return oH.f48065a;
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ FileSystemProvider provider() {
        return j$.nio.file.spi.b.a(this.f48102a.i());
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Set supportedFileAttributeViews() {
        return this.f48102a.j();
    }
}
