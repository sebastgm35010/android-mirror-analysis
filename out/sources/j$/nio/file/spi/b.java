package j$.nio.file.spi;

import j$.nio.file.A;
import j$.nio.file.AbstractC0872f;
import j$.nio.file.AbstractC0878l;
import j$.nio.file.C0868b;
import j$.nio.file.C0871e;
import j$.nio.file.C0874h;
import j$.nio.file.EnumC0861a;
import j$.nio.file.InterfaceC0870d;
import j$.nio.file.attribute.g;
import j$.nio.file.attribute.p;
import j$.nio.file.t;
import j$.nio.file.v;
import j$.nio.file.x;
import j$.nio.file.y;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.AccessMode;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileStore;
import java.nio.file.FileSystem;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.spi.FileSystemProvider;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b extends FileSystemProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f48127a;

    private /* synthetic */ b(c cVar) {
        this.f48127a = cVar;
    }

    public static /* synthetic */ FileSystemProvider a(c cVar) {
        if (cVar == null) {
            return null;
        }
        return cVar instanceof a ? ((a) cVar).f48126b : new b(cVar);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void checkAccess(Path path, AccessMode[] accessModeArr) {
        EnumC0861a enumC0861a;
        c cVar = this.f48127a;
        j$.nio.file.Path pathN = x.n(path);
        EnumC0861a[] enumC0861aArr = null;
        if (accessModeArr != null) {
            int length = accessModeArr.length;
            EnumC0861a[] enumC0861aArr2 = new EnumC0861a[length];
            for (int i7 = 0; i7 < length; i7++) {
                AccessMode accessMode = accessModeArr[i7];
                if (accessMode == null) {
                    enumC0861a = null;
                } else if (accessMode == AccessMode.READ) {
                    enumC0861a = EnumC0861a.READ;
                } else {
                    enumC0861a = accessMode == AccessMode.WRITE ? EnumC0861a.WRITE : EnumC0861a.EXECUTE;
                }
                enumC0861aArr2[i7] = enumC0861a;
            }
            enumC0861aArr = enumC0861aArr2;
        }
        cVar.a(pathN, enumC0861aArr);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void copy(Path path, Path path2, CopyOption[] copyOptionArr) {
        InterfaceC0870d[] interfaceC0870dArr;
        c cVar = this.f48127a;
        j$.nio.file.Path pathN = x.n(path);
        j$.nio.file.Path pathN2 = x.n(path2);
        if (copyOptionArr == null) {
            interfaceC0870dArr = null;
        } else {
            int length = copyOptionArr.length;
            InterfaceC0870d[] interfaceC0870dArr2 = new InterfaceC0870d[length];
            for (int i7 = 0; i7 < length; i7++) {
                interfaceC0870dArr2[i7] = C0868b.a(copyOptionArr[i7]);
            }
            interfaceC0870dArr = interfaceC0870dArr2;
        }
        cVar.b(pathN, pathN2, interfaceC0870dArr);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void createDirectory(Path path, FileAttribute[] fileAttributeArr) {
        this.f48127a.c(x.n(path), j$.net.a.a(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void createLink(Path path, Path path2) {
        this.f48127a.d(x.n(path), x.n(path2));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void createSymbolicLink(Path path, Path path2, FileAttribute[] fileAttributeArr) {
        this.f48127a.e(x.n(path), x.n(path2), j$.net.a.a(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void delete(Path path) {
        this.f48127a.f(x.n(path));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ boolean deleteIfExists(Path path) {
        return this.f48127a.g(x.n(path));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        c cVar = this.f48127a;
        if (obj instanceof b) {
            obj = ((b) obj).f48127a;
        }
        return cVar.equals(obj);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileAttributeView getFileAttributeView(Path path, Class cls, LinkOption[] linkOptionArr) {
        return p.a(this.f48127a.h(x.n(path), AbstractC0878l.c(cls), AbstractC0878l.j(linkOptionArr)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileStore getFileStore(Path path) {
        C0871e c0871eI = this.f48127a.i(x.n(path));
        int i7 = AbstractC0872f.f48100a;
        if (c0871eI == null) {
            return null;
        }
        return c0871eI.f48099a;
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileSystem getFileSystem(URI uri) {
        return C0874h.a(this.f48127a.j(uri));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ Path getPath(URI uri) {
        return j$.nio.file.Path.Wrapper.convert(this.f48127a.k(uri));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ String getScheme() {
        return this.f48127a.l();
    }

    public final /* synthetic */ int hashCode() {
        return this.f48127a.hashCode();
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ boolean isHidden(Path path) {
        return this.f48127a.m(x.n(path));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ boolean isSameFile(Path path, Path path2) {
        return this.f48127a.n(x.n(path), x.n(path2));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void move(Path path, Path path2, CopyOption[] copyOptionArr) {
        InterfaceC0870d[] interfaceC0870dArr;
        c cVar = this.f48127a;
        j$.nio.file.Path pathN = x.n(path);
        j$.nio.file.Path pathN2 = x.n(path2);
        if (copyOptionArr == null) {
            interfaceC0870dArr = null;
        } else {
            int length = copyOptionArr.length;
            InterfaceC0870d[] interfaceC0870dArr2 = new InterfaceC0870d[length];
            for (int i7 = 0; i7 < length; i7++) {
                interfaceC0870dArr2[i7] = C0868b.a(copyOptionArr[i7]);
            }
            interfaceC0870dArr = interfaceC0870dArr2;
        }
        cVar.o(pathN, pathN2, interfaceC0870dArr);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ AsynchronousFileChannel newAsynchronousFileChannel(Path path, Set set, ExecutorService executorService, FileAttribute[] fileAttributeArr) {
        j$.nio.channels.a aVarP = this.f48127a.p(x.n(path), AbstractC0878l.g(set), executorService, j$.net.a.a(fileAttributeArr));
        int i7 = j$.nio.channels.b.f48048a;
        if (aVarP == null) {
            return null;
        }
        return aVarP.f48047a;
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ SeekableByteChannel newByteChannel(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f48127a.q(x.n(path), AbstractC0878l.g(set), j$.net.a.a(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final DirectoryStream newDirectoryStream(Path path, DirectoryStream.Filter filter) {
        return new A(this.f48127a.r(x.n(path), new y(filter)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileChannel newFileChannel(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f48127a.s(x.n(path), AbstractC0878l.g(set), j$.net.a.a(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileSystem newFileSystem(URI uri, Map map) {
        return C0874h.a(this.f48127a.u(uri, map));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileSystem newFileSystem(Path path, Map map) {
        return C0874h.a(this.f48127a.t(x.n(path), map));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ InputStream newInputStream(Path path, OpenOption[] openOptionArr) {
        v[] vVarArr;
        c cVar = this.f48127a;
        j$.nio.file.Path pathN = x.n(path);
        if (openOptionArr == null) {
            vVarArr = null;
        } else {
            int length = openOptionArr.length;
            v[] vVarArr2 = new v[length];
            for (int i7 = 0; i7 < length; i7++) {
                vVarArr2[i7] = t.a(openOptionArr[i7]);
            }
            vVarArr = vVarArr2;
        }
        return cVar.v(pathN, vVarArr);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ OutputStream newOutputStream(Path path, OpenOption[] openOptionArr) {
        v[] vVarArr;
        c cVar = this.f48127a;
        j$.nio.file.Path pathN = x.n(path);
        if (openOptionArr == null) {
            vVarArr = null;
        } else {
            int length = openOptionArr.length;
            v[] vVarArr2 = new v[length];
            for (int i7 = 0; i7 < length; i7++) {
                vVarArr2[i7] = t.a(openOptionArr[i7]);
            }
            vVarArr = vVarArr2;
        }
        return cVar.w(pathN, vVarArr);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ BasicFileAttributes readAttributes(Path path, Class cls, LinkOption[] linkOptionArr) {
        return g.a(this.f48127a.x(x.n(path), AbstractC0878l.d(cls), AbstractC0878l.j(linkOptionArr)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ Map readAttributes(Path path, String str, LinkOption[] linkOptionArr) {
        return AbstractC0878l.e(this.f48127a.y(x.n(path), str, AbstractC0878l.j(linkOptionArr)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ Path readSymbolicLink(Path path) {
        return j$.nio.file.Path.Wrapper.convert(this.f48127a.z(x.n(path)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void setAttribute(Path path, String str, Object obj, LinkOption[] linkOptionArr) {
        this.f48127a.A(x.n(path), str, AbstractC0878l.f(obj), AbstractC0878l.j(linkOptionArr));
    }
}
