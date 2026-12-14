package j$.nio.file;

import java.io.File;
import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public interface Path extends Comparable<Path>, Iterable<Path> {

    public final /* synthetic */ class Wrapper implements java.nio.file.Path {
        private /* synthetic */ Wrapper() {
        }

        public static /* synthetic */ java.nio.file.Path convert(Path path) {
            if (path == null) {
                return null;
            }
            return path instanceof x ? ((x) path).f48133a : path.new Wrapper();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(java.nio.file.Path path) {
            return Path.this.compareTo(AbstractC0878l.b(path));
        }

        @Override // java.nio.file.Path
        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public final /* synthetic */ int compareTo2(java.nio.file.Path path) {
            return Path.this.compareTo(x.n(path));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ boolean endsWith(String str) {
            return Path.this.endsWith(str);
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ boolean endsWith(java.nio.file.Path path) {
            return Path.this.W(x.n(path));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ boolean equals(Object obj) {
            Path path = Path.this;
            if (obj instanceof Wrapper) {
                obj = Path.this;
            }
            return path.equals(obj);
        }

        @Override // java.lang.Iterable
        public final /* synthetic */ void forEach(Consumer<? super java.nio.file.Path> consumer) {
            Path.this.forEach(consumer);
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path getFileName() {
            return convert(Path.this.getFileName());
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ FileSystem getFileSystem() {
            return C0874h.a(Path.this.getFileSystem());
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path getName(int i7) {
            return convert(Path.this.getName(i7));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ int getNameCount() {
            return Path.this.getNameCount();
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path getParent() {
            return convert(Path.this.getParent());
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path getRoot() {
            return convert(Path.this.getRoot());
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ int hashCode() {
            return Path.this.hashCode();
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ boolean isAbsolute() {
            return Path.this.isAbsolute();
        }

        @Override // java.nio.file.Path, java.lang.Iterable
        public final Iterator iterator() {
            return new C(Path.this.iterator());
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path normalize() {
            return convert(Path.this.normalize());
        }

        @Override // java.nio.file.Path, java.nio.file.Watchable
        public final /* synthetic */ WatchKey register(WatchService watchService, WatchEvent.Kind[] kindArr) {
            N nA = Path.this.A(O.a(watchService), AbstractC0878l.k(kindArr));
            if (nA == null) {
                return null;
            }
            return nA.f48064a;
        }

        @Override // java.nio.file.Path, java.nio.file.Watchable
        public final /* synthetic */ WatchKey register(WatchService watchService, WatchEvent.Kind[] kindArr, WatchEvent.Modifier[] modifierArr) {
            M[] mArr;
            Path path = Path.this;
            O oA = O.a(watchService);
            L[] lArrK = AbstractC0878l.k(kindArr);
            if (modifierArr == null) {
                mArr = null;
            } else {
                int length = modifierArr.length;
                mArr = new M[length];
                for (int i7 = 0; i7 < length; i7++) {
                    mArr[i7] = M.a(modifierArr[i7]);
                }
            }
            N N = path.N(oA, lArrK, mArr);
            if (N == null) {
                return null;
            }
            return N.f48064a;
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path relativize(java.nio.file.Path path) {
            return convert(Path.this.U(x.n(path)));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path resolve(String str) {
            return convert(Path.this.resolve(str));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path resolve(java.nio.file.Path path) {
            return convert(Path.this.q(x.n(path)));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path resolveSibling(String str) {
            return convert(Path.this.resolveSibling(str));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path resolveSibling(java.nio.file.Path path) {
            return convert(Path.this.z(x.n(path)));
        }

        @Override // java.lang.Iterable
        public final /* synthetic */ Spliterator<java.nio.file.Path> spliterator() {
            return Path.this.spliterator();
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ boolean startsWith(String str) {
            return Path.this.startsWith(str);
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ boolean startsWith(java.nio.file.Path path) {
            return Path.this.O(x.n(path));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path subpath(int i7, int i8) {
            return convert(Path.this.subpath(i7, i8));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path toAbsolutePath() {
            return convert(Path.this.toAbsolutePath());
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ File toFile() {
            return Path.this.toFile();
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ java.nio.file.Path toRealPath(java.nio.file.LinkOption[] linkOptionArr) {
            return convert(Path.this.r(AbstractC0878l.j(linkOptionArr)));
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ String toString() {
            return Path.this.toString();
        }

        @Override // java.nio.file.Path
        public final /* synthetic */ URI toUri() {
            return Path.this.toUri();
        }
    }

    default N A(O o6, L... lArr) {
        return N(o6, lArr, new M[0]);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    int compareTo(Path path);

    N N(O o6, L[] lArr, M... mArr);

    boolean O(Path path);

    Path U(Path path);

    boolean W(Path path);

    default boolean endsWith(String str) {
        return W(getFileSystem().b(str, new String[0]));
    }

    boolean equals(Object obj);

    Path getFileName();

    AbstractC0875i getFileSystem();

    Path getName(int i7);

    int getNameCount();

    Path getParent();

    Path getRoot();

    boolean isAbsolute();

    default Iterator iterator() {
        return new w(this);
    }

    Path normalize();

    Path q(Path path);

    Path r(LinkOption... linkOptionArr);

    default Path resolve(String str) {
        return q(getFileSystem().b(str, new String[0]));
    }

    default Path resolveSibling(String str) {
        return z(getFileSystem().b(str, new String[0]));
    }

    default boolean startsWith(String str) {
        return O(getFileSystem().b(str, new String[0]));
    }

    Path subpath(int i7, int i8);

    Path toAbsolutePath();

    default File toFile() {
        if (getFileSystem() == AbstractC0877k.f48103a) {
            return new File(toString());
        }
        throw new UnsupportedOperationException("Path not associated with default file system.");
    }

    String toString();

    URI toUri();

    default Path z(Path path) {
        path.getClass();
        Path parent = getParent();
        return parent == null ? path : parent.q(path);
    }
}
