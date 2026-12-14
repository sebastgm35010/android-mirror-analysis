package j$.desugar.sun.nio.fs;

import j$.nio.file.AbstractC0875i;
import j$.nio.file.C0871e;
import j$.nio.file.EnumC0861a;
import j$.nio.file.Files;
import j$.nio.file.G;
import j$.nio.file.H;
import j$.nio.file.InterfaceC0870d;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.FileAttribute;
import j$.nio.file.attribute.InterfaceC0866e;
import j$.nio.file.attribute.v;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URI;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends j$.nio.file.spi.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f48030c = "/";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile i f48031d;

    m(String str) {
        this.f48029b = str;
    }

    private static void E(URI uri) {
        if (!uri.getScheme().equalsIgnoreCase("file")) {
            throw new IllegalArgumentException("URI does not match this provider");
        }
        if (uri.getRawAuthority() != null) {
            throw new IllegalArgumentException("Authority component present");
        }
        String path = uri.getPath();
        if (path == null) {
            throw new IllegalArgumentException("Path component is undefined");
        }
        if (!path.equals("/")) {
            throw new IllegalArgumentException("Path component should be '/'");
        }
        if (uri.getRawQuery() != null) {
            throw new IllegalArgumentException("Query component present");
        }
        if (uri.getRawFragment() != null) {
            throw new IllegalArgumentException("Fragment component present");
        }
    }

    private static boolean F(InterfaceC0870d[] interfaceC0870dArr, G g7) {
        for (InterfaceC0870d interfaceC0870d : interfaceC0870dArr) {
            if (interfaceC0870d == g7) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.nio.file.spi.c
    public final void A(Path path, String str, Object obj, LinkOption... linkOptionArr) {
        int iIndexOf = str.indexOf(":");
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!"basic".equals(strSubstring)) {
                throw new UnsupportedOperationException("Requested attribute type for: " + strSubstring + " is not available.");
            }
            str = str.substring(iIndexOf + 1);
        }
        b bVar = new b(path);
        if (str.equals("lastModifiedTime")) {
            bVar.b((v) obj, null, null);
            return;
        }
        if (str.equals("lastAccessTime")) {
            bVar.b(null, (v) obj, null);
        } else {
            if (str.equals("creationTime")) {
                bVar.b(null, null, (v) obj);
                return;
            }
            throw new IllegalArgumentException("'basic:" + str + "' not recognized");
        }
    }

    @Override // j$.nio.file.spi.c
    public final void a(Path path, EnumC0861a... enumC0861aArr) throws IOException {
        boolean zCanRead;
        File file = path.toFile();
        if (!file.exists()) {
            throw new NoSuchFileException(path.toString());
        }
        boolean z6 = true;
        for (EnumC0861a enumC0861a : enumC0861aArr) {
            int i7 = j.f48023a[enumC0861a.ordinal()];
            if (i7 == 1) {
                zCanRead = file.canRead();
            } else if (i7 != 2) {
                if (i7 == 3) {
                    zCanRead = file.canExecute();
                }
            } else {
                zCanRead = file.canWrite();
            }
            z6 &= zCanRead;
        }
        if (!z6) {
            throw new IOException(String.format("Unable to access file %s", path));
        }
    }

    @Override // j$.nio.file.spi.c
    public final void b(Path path, Path path2, InterfaceC0870d... interfaceC0870dArr) throws IOException {
        if (!F(interfaceC0870dArr, G.REPLACE_EXISTING) && Files.exists(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (F(interfaceC0870dArr, G.ATOMIC_MOVE)) {
            throw new UnsupportedOperationException("Unsupported copy option");
        }
        FileInputStream fileInputStream = new FileInputStream(path.toFile());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path2.toFile());
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i7 = fileInputStream.read(bArr, 0, 8192);
                    if (i7 < 0) {
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i7);
                    try {
                        fileInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream.close();
            throw th4;
        }
    }

    @Override // j$.nio.file.spi.c
    public final void c(Path path, FileAttribute... fileAttributeArr) throws NoSuchFileException, FileAlreadyExistsException {
        if (path.getParent() != null && !Files.exists(path.getParent(), new LinkOption[0])) {
            throw new NoSuchFileException(path.toString());
        }
        if (!path.toFile().mkdirs()) {
            throw new FileAlreadyExistsException(path.toString());
        }
    }

    @Override // j$.nio.file.spi.c
    public final void d(Path path, Path path2) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.c
    public final void e(Path path, Path path2, FileAttribute... fileAttributeArr) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.c
    public final void f(Path path) throws NoSuchFileException {
        try {
            a(path, new EnumC0861a[0]);
            path.toFile().delete();
        } catch (IOException unused) {
            throw new NoSuchFileException(path.toString());
        }
    }

    @Override // j$.nio.file.spi.c
    public final boolean g(Path path) {
        return path.toFile().delete();
    }

    @Override // j$.nio.file.spi.c
    public final j$.nio.file.attribute.q h(Path path, Class cls, LinkOption... linkOptionArr) {
        cls.getClass();
        if (cls == InterfaceC0866e.class) {
            return (j$.nio.file.attribute.q) cls.cast(new b(path));
        }
        return null;
    }

    @Override // j$.nio.file.spi.c
    public final C0871e i(Path path) {
        throw new SecurityException("getFileStore");
    }

    @Override // j$.nio.file.spi.c
    public final AbstractC0875i j(URI uri) {
        E(uri);
        i iVar = this.f48031d;
        if (iVar == null) {
            synchronized (this) {
                try {
                    iVar = this.f48031d;
                    if (iVar == null) {
                        iVar = new i(this, this.f48029b, this.f48030c);
                        this.f48031d = iVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return iVar;
    }

    @Override // j$.nio.file.spi.c
    public final Path k(URI uri) {
        return p.b(this.f48031d, uri, this.f48029b, this.f48030c);
    }

    @Override // j$.nio.file.spi.c
    public final String l() {
        return "file";
    }

    @Override // j$.nio.file.spi.c
    public final boolean m(Path path) {
        return path.toFile().isHidden();
    }

    @Override // j$.nio.file.spi.c
    public final boolean n(Path path, Path path2) throws IOException {
        if (path.equals(path2)) {
            return true;
        }
        a(path, new EnumC0861a[0]);
        a(path2, new EnumC0861a[0]);
        return path.toFile().equals(path2.toFile());
    }

    @Override // j$.nio.file.spi.c
    public final void o(Path path, Path path2, InterfaceC0870d... interfaceC0870dArr) throws FileAlreadyExistsException {
        if (!F(interfaceC0870dArr, G.REPLACE_EXISTING) && Files.exists(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (F(interfaceC0870dArr, G.COPY_ATTRIBUTES)) {
            throw new UnsupportedOperationException("Unsupported copy option");
        }
        path.toFile().renameTo(path2.toFile());
    }

    @Override // j$.nio.file.spi.c
    public final j$.nio.channels.a p(Path path, Set set, ExecutorService executorService, FileAttribute... fileAttributeArr) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.c
    public final SeekableByteChannel q(Path path, Set set, FileAttribute... fileAttributeArr) {
        return s(path, set, fileAttributeArr);
    }

    @Override // j$.nio.file.spi.c
    public final DirectoryStream r(Path path, DirectoryStream.Filter filter) {
        k kVar = new k();
        kVar.f48024a = new l(this, path, filter);
        return kVar;
    }

    @Override // j$.nio.file.spi.c
    public final FileChannel s(Path path, Set set, FileAttribute... fileAttributeArr) throws IOException {
        String str;
        if (path.toFile().isDirectory()) {
            throw new UnsupportedOperationException("The desugar library does not support creating a file channel on a directory: " + path);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((j$.nio.file.v) it.next()).getClass();
        }
        if (path.toFile().exists()) {
            if (set.contains(H.CREATE_NEW) && set.contains(H.WRITE)) {
                throw new FileAlreadyExistsException(path.toString());
            }
        } else if (!set.contains(H.CREATE) && !set.contains(H.CREATE_NEW)) {
            throw new NoSuchFileException(path.toString());
        }
        if (set.contains(H.READ) && set.contains(H.APPEND)) {
            throw new IllegalArgumentException("READ + APPEND not allowed");
        }
        H h7 = H.APPEND;
        if (set.contains(h7) && set.contains(H.TRUNCATE_EXISTING)) {
            throw new IllegalArgumentException("APPEND + TRUNCATE_EXISTING not allowed");
        }
        File file = path.toFile();
        H h8 = H.WRITE;
        if (!set.contains(h8) && !set.contains(h7)) {
            str = "r";
        } else if (set.contains(H.SYNC)) {
            str = "rws";
        } else {
            str = set.contains(H.DSYNC) ? "rwd" : "rw";
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, str);
        if (set.contains(H.TRUNCATE_EXISTING) && set.contains(h8)) {
            randomAccessFile.setLength(0L);
        }
        return (set.contains(h7) || set.contains(H.DELETE_ON_CLOSE)) ? e.a(randomAccessFile.getChannel(), set, path) : randomAccessFile.getChannel();
    }

    @Override // j$.nio.file.spi.c
    public final AbstractC0875i u(URI uri, Map map) {
        E(uri);
        throw new FileSystemAlreadyExistsException();
    }

    @Override // j$.nio.file.spi.c
    public final BasicFileAttributes x(Path path, Class cls, LinkOption... linkOptionArr) {
        if (cls == BasicFileAttributes.class) {
            return (BasicFileAttributes) cls.cast(((InterfaceC0866e) h(path, InterfaceC0866e.class, linkOptionArr)).readAttributes());
        }
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.c
    public final Map y(Path path, String str, LinkOption... linkOptionArr) {
        int iIndexOf = str.indexOf(":");
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!"basic".equals(strSubstring)) {
                throw new UnsupportedOperationException("Requested attribute type for: " + strSubstring + " is not available.");
            }
            str = str.substring(iIndexOf + 1);
        }
        String[] strArrSplit = str.split(",");
        b bVar = new b(path);
        a aVarB = a.b(b.f48002b, strArrSplit);
        BasicFileAttributes attributes = bVar.readAttributes();
        if (aVarB.c("size")) {
            aVarB.a("size", Long.valueOf(((c) attributes).size()));
        }
        if (aVarB.c("creationTime")) {
            aVarB.a("creationTime", ((c) attributes).creationTime());
        }
        if (aVarB.c("lastAccessTime")) {
            aVarB.a("lastAccessTime", ((c) attributes).lastAccessTime());
        }
        if (aVarB.c("lastModifiedTime")) {
            aVarB.a("lastModifiedTime", ((c) attributes).lastModifiedTime());
        }
        if (aVarB.c("fileKey")) {
            aVarB.a("fileKey", ((c) attributes).fileKey());
        }
        if (aVarB.c("isDirectory")) {
            aVarB.a("isDirectory", Boolean.valueOf(((c) attributes).isDirectory()));
        }
        if (aVarB.c("isRegularFile")) {
            aVarB.a("isRegularFile", Boolean.valueOf(((c) attributes).isRegularFile()));
        }
        if (aVarB.c("isSymbolicLink")) {
            aVarB.a("isSymbolicLink", Boolean.valueOf(((c) attributes).isSymbolicLink()));
        }
        if (aVarB.c("isOther")) {
            aVarB.a("isOther", Boolean.valueOf(((c) attributes).isOther()));
        }
        return aVarB.d();
    }

    @Override // j$.nio.file.spi.c
    public final Path z(Path path) {
        return new o(this.f48031d, path.toFile().getCanonicalPath(), this.f48029b, this.f48030c);
    }
}
