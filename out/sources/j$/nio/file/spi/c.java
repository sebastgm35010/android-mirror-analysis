package j$.nio.file.spi;

import j$.desugar.sun.nio.fs.g;
import j$.nio.file.AbstractC0875i;
import j$.nio.file.C0871e;
import j$.nio.file.EnumC0861a;
import j$.nio.file.Files;
import j$.nio.file.H;
import j$.nio.file.InterfaceC0870d;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.FileAttribute;
import j$.nio.file.attribute.q;
import j$.nio.file.v;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f48128a = g.c(new Object[]{H.CREATE, H.TRUNCATE_EXISTING, H.WRITE});

    protected c() {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new RuntimePermission("fileSystemProvider"));
        }
    }

    public abstract void A(Path path, String str, Object obj, LinkOption... linkOptionArr);

    public abstract void a(Path path, EnumC0861a... enumC0861aArr);

    public abstract void b(Path path, Path path2, InterfaceC0870d... interfaceC0870dArr);

    public abstract void c(Path path, FileAttribute... fileAttributeArr);

    public abstract void d(Path path, Path path2);

    public abstract void e(Path path, Path path2, FileAttribute... fileAttributeArr);

    public abstract void f(Path path);

    public abstract boolean g(Path path);

    public abstract q h(Path path, Class cls, LinkOption... linkOptionArr);

    public abstract C0871e i(Path path);

    public abstract AbstractC0875i j(URI uri);

    public abstract Path k(URI uri);

    public abstract String l();

    public abstract boolean m(Path path);

    public abstract boolean n(Path path, Path path2);

    public abstract void o(Path path, Path path2, InterfaceC0870d... interfaceC0870dArr);

    public abstract j$.nio.channels.a p(Path path, Set set, ExecutorService executorService, FileAttribute... fileAttributeArr);

    public abstract SeekableByteChannel q(Path path, Set set, FileAttribute... fileAttributeArr);

    public abstract DirectoryStream r(Path path, DirectoryStream.Filter filter);

    public abstract FileChannel s(Path path, Set set, FileAttribute... fileAttributeArr);

    public AbstractC0875i t(Path path, Map map) {
        throw new UnsupportedOperationException();
    }

    public abstract AbstractC0875i u(URI uri, Map map);

    public InputStream v(Path path, v... vVarArr) {
        if (vVarArr.length > 0) {
            for (v vVar : vVarArr) {
                if (vVar == H.APPEND || vVar == H.WRITE) {
                    throw new UnsupportedOperationException("'" + vVar + "' not allowed");
                }
            }
        }
        return Channels.newInputStream(Files.a(path, vVarArr));
    }

    public OutputStream w(Path path, v... vVarArr) {
        Set set;
        if (vVarArr.length == 0) {
            set = f48128a;
        } else {
            HashSet hashSet = new HashSet();
            for (v vVar : vVarArr) {
                if (vVar == H.READ) {
                    throw new IllegalArgumentException("READ not allowed");
                }
                hashSet.add(vVar);
            }
            hashSet.add(H.WRITE);
            set = hashSet;
        }
        return Channels.newOutputStream(q(path, set, new FileAttribute[0]));
    }

    public abstract BasicFileAttributes x(Path path, Class cls, LinkOption... linkOptionArr);

    public abstract Map y(Path path, String str, LinkOption... linkOptionArr);

    public abstract Path z(Path path);
}
