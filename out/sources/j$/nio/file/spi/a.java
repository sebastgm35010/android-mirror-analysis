package j$.nio.file.spi;

import j$.nio.file.A;
import j$.nio.file.AbstractC0875i;
import j$.nio.file.AbstractC0878l;
import j$.nio.file.C0869c;
import j$.nio.file.C0871e;
import j$.nio.file.C0873g;
import j$.nio.file.EnumC0861a;
import j$.nio.file.InterfaceC0870d;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.C0867f;
import j$.nio.file.attribute.FileAttribute;
import j$.nio.file.attribute.o;
import j$.nio.file.attribute.q;
import j$.nio.file.u;
import j$.nio.file.v;
import j$.nio.file.x;
import j$.nio.file.y;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.AccessMode;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.OpenOption;
import java.nio.file.spi.FileSystemProvider;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileSystemProvider f48126b;

    private /* synthetic */ a(FileSystemProvider fileSystemProvider) {
        this.f48126b = fileSystemProvider;
    }

    public static /* synthetic */ c B(FileSystemProvider fileSystemProvider) {
        if (fileSystemProvider == null) {
            return null;
        }
        return fileSystemProvider instanceof b ? ((b) fileSystemProvider).f48127a : new a(fileSystemProvider);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void A(Path path, String str, Object obj, LinkOption[] linkOptionArr) throws IOException {
        this.f48126b.setAttribute(Path.Wrapper.convert(path), str, AbstractC0878l.f(obj), AbstractC0878l.l(linkOptionArr));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void a(Path path, EnumC0861a[] enumC0861aArr) throws IOException {
        AccessMode accessMode;
        java.nio.file.Path pathConvert = Path.Wrapper.convert(path);
        AccessMode[] accessModeArr = null;
        if (enumC0861aArr != null) {
            int length = enumC0861aArr.length;
            AccessMode[] accessModeArr2 = new AccessMode[length];
            for (int i7 = 0; i7 < length; i7++) {
                EnumC0861a enumC0861a = enumC0861aArr[i7];
                if (enumC0861a == null) {
                    accessMode = null;
                } else if (enumC0861a == EnumC0861a.READ) {
                    accessMode = AccessMode.READ;
                } else {
                    accessMode = enumC0861a == EnumC0861a.WRITE ? AccessMode.WRITE : AccessMode.EXECUTE;
                }
                accessModeArr2[i7] = accessMode;
            }
            accessModeArr = accessModeArr2;
        }
        this.f48126b.checkAccess(pathConvert, accessModeArr);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void b(Path path, Path path2, InterfaceC0870d[] interfaceC0870dArr) throws IOException {
        CopyOption[] copyOptionArr;
        java.nio.file.Path pathConvert = Path.Wrapper.convert(path);
        java.nio.file.Path pathConvert2 = Path.Wrapper.convert(path2);
        if (interfaceC0870dArr == null) {
            copyOptionArr = null;
        } else {
            int length = interfaceC0870dArr.length;
            CopyOption[] copyOptionArr2 = new CopyOption[length];
            for (int i7 = 0; i7 < length; i7++) {
                copyOptionArr2[i7] = C0869c.a(interfaceC0870dArr[i7]);
            }
            copyOptionArr = copyOptionArr2;
        }
        this.f48126b.copy(pathConvert, pathConvert2, copyOptionArr);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void c(Path path, FileAttribute[] fileAttributeArr) throws IOException {
        this.f48126b.createDirectory(Path.Wrapper.convert(path), j$.net.a.b(fileAttributeArr));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void d(Path path, Path path2) throws IOException {
        this.f48126b.createLink(Path.Wrapper.convert(path), Path.Wrapper.convert(path2));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void e(Path path, Path path2, FileAttribute[] fileAttributeArr) throws IOException {
        this.f48126b.createSymbolicLink(Path.Wrapper.convert(path), Path.Wrapper.convert(path2), j$.net.a.b(fileAttributeArr));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof a) {
            obj = ((a) obj).f48126b;
        }
        return this.f48126b.equals(obj);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void f(Path path) throws IOException {
        this.f48126b.delete(Path.Wrapper.convert(path));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ boolean g(Path path) {
        return this.f48126b.deleteIfExists(Path.Wrapper.convert(path));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ q h(Path path, Class cls, LinkOption[] linkOptionArr) {
        return o.c(this.f48126b.getFileAttributeView(Path.Wrapper.convert(path), AbstractC0878l.c(cls), AbstractC0878l.l(linkOptionArr)));
    }

    public final /* synthetic */ int hashCode() {
        return this.f48126b.hashCode();
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ C0871e i(Path path) {
        return C0871e.a(this.f48126b.getFileStore(Path.Wrapper.convert(path)));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ AbstractC0875i j(URI uri) {
        return C0873g.k(this.f48126b.getFileSystem(uri));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ Path k(URI uri) {
        return x.n(this.f48126b.getPath(uri));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ String l() {
        return this.f48126b.getScheme();
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ boolean m(Path path) {
        return this.f48126b.isHidden(Path.Wrapper.convert(path));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ boolean n(Path path, Path path2) {
        return this.f48126b.isSameFile(Path.Wrapper.convert(path), Path.Wrapper.convert(path2));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ void o(Path path, Path path2, InterfaceC0870d[] interfaceC0870dArr) throws IOException {
        CopyOption[] copyOptionArr;
        java.nio.file.Path pathConvert = Path.Wrapper.convert(path);
        java.nio.file.Path pathConvert2 = Path.Wrapper.convert(path2);
        if (interfaceC0870dArr == null) {
            copyOptionArr = null;
        } else {
            int length = interfaceC0870dArr.length;
            CopyOption[] copyOptionArr2 = new CopyOption[length];
            for (int i7 = 0; i7 < length; i7++) {
                copyOptionArr2[i7] = C0869c.a(interfaceC0870dArr[i7]);
            }
            copyOptionArr = copyOptionArr2;
        }
        this.f48126b.move(pathConvert, pathConvert2, copyOptionArr);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ j$.nio.channels.a p(Path path, Set set, ExecutorService executorService, FileAttribute[] fileAttributeArr) {
        return j$.nio.channels.a.a(this.f48126b.newAsynchronousFileChannel(Path.Wrapper.convert(path), AbstractC0878l.g(set), executorService, j$.net.a.b(fileAttributeArr)));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ SeekableByteChannel q(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f48126b.newByteChannel(Path.Wrapper.convert(path), AbstractC0878l.g(set), j$.net.a.b(fileAttributeArr));
    }

    @Override // j$.nio.file.spi.c
    public final DirectoryStream r(Path path, DirectoryStream.Filter filter) {
        return new A(this.f48126b.newDirectoryStream(Path.Wrapper.convert(path), new y(filter)));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ FileChannel s(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f48126b.newFileChannel(Path.Wrapper.convert(path), AbstractC0878l.g(set), j$.net.a.b(fileAttributeArr));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ AbstractC0875i t(Path path, Map map) {
        return C0873g.k(this.f48126b.newFileSystem(Path.Wrapper.convert(path), (Map<String, ?>) map));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ AbstractC0875i u(URI uri, Map map) {
        return C0873g.k(this.f48126b.newFileSystem(uri, (Map<String, ?>) map));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ InputStream v(Path path, v[] vVarArr) {
        OpenOption[] openOptionArr;
        java.nio.file.Path pathConvert = Path.Wrapper.convert(path);
        if (vVarArr == null) {
            openOptionArr = null;
        } else {
            int length = vVarArr.length;
            OpenOption[] openOptionArr2 = new OpenOption[length];
            for (int i7 = 0; i7 < length; i7++) {
                openOptionArr2[i7] = u.a(vVarArr[i7]);
            }
            openOptionArr = openOptionArr2;
        }
        return this.f48126b.newInputStream(pathConvert, openOptionArr);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ OutputStream w(Path path, v[] vVarArr) {
        OpenOption[] openOptionArr;
        java.nio.file.Path pathConvert = Path.Wrapper.convert(path);
        if (vVarArr == null) {
            openOptionArr = null;
        } else {
            int length = vVarArr.length;
            OpenOption[] openOptionArr2 = new OpenOption[length];
            for (int i7 = 0; i7 < length; i7++) {
                openOptionArr2[i7] = u.a(vVarArr[i7]);
            }
            openOptionArr = openOptionArr2;
        }
        return this.f48126b.newOutputStream(pathConvert, openOptionArr);
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ BasicFileAttributes x(Path path, Class cls, LinkOption[] linkOptionArr) {
        return C0867f.a(this.f48126b.readAttributes(Path.Wrapper.convert(path), AbstractC0878l.d(cls), AbstractC0878l.l(linkOptionArr)));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ Map y(Path path, String str, LinkOption[] linkOptionArr) {
        return AbstractC0878l.e(this.f48126b.readAttributes(Path.Wrapper.convert(path), str, AbstractC0878l.l(linkOptionArr)));
    }

    @Override // j$.nio.file.spi.c
    public final /* synthetic */ Path z(Path path) {
        return x.n(this.f48126b.readSymbolicLink(Path.Wrapper.convert(path)));
    }
}
