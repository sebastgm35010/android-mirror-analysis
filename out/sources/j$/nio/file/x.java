package j$.nio.file;

import java.io.File;
import java.net.URI;
import java.nio.file.WatchEvent;
import java.nio.file.WatchService;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements Path {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.nio.file.Path f48133a;

    private /* synthetic */ x(java.nio.file.Path path) {
        this.f48133a = path;
    }

    public static /* synthetic */ Path n(java.nio.file.Path path) {
        if (path == null) {
            return null;
        }
        return path instanceof Path.Wrapper ? Path.this : new x(path);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ N A(O o6, L[] lArr) {
        return N.a(this.f48133a.register(o6 == null ? null : o6.f48065a, AbstractC0878l.m(lArr)));
    }

    @Override // j$.nio.file.Path
    /* JADX INFO: renamed from: D */
    public final /* synthetic */ int compareTo(Path path) {
        return this.f48133a.compareTo(Path.Wrapper.convert(path));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ N N(O o6, L[] lArr, M[] mArr) {
        WatchEvent.Modifier[] modifierArr = null;
        WatchService watchService = o6 == null ? null : o6.f48065a;
        WatchEvent.Kind<?>[] kindArrM = AbstractC0878l.m(lArr);
        if (mArr != null) {
            int length = mArr.length;
            WatchEvent.Modifier[] modifierArr2 = new WatchEvent.Modifier[length];
            for (int i7 = 0; i7 < length; i7++) {
                M m6 = mArr[i7];
                modifierArr2[i7] = m6 == null ? null : m6.f48063a;
            }
            modifierArr = modifierArr2;
        }
        return N.a(this.f48133a.register(watchService, kindArrM, modifierArr));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean O(Path path) {
        return this.f48133a.startsWith(Path.Wrapper.convert(path));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path U(Path path) {
        return n(this.f48133a.relativize(Path.Wrapper.convert(path)));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean W(Path path) {
        return this.f48133a.endsWith(Path.Wrapper.convert(path));
    }

    @Override // j$.nio.file.Path, java.lang.Comparable
    public final /* synthetic */ int compareTo(Path path) {
        return this.f48133a.compareTo(AbstractC0878l.b(path));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean endsWith(String str) {
        return this.f48133a.endsWith(str);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof x) {
            obj = ((x) obj).f48133a;
        }
        return this.f48133a.equals(obj);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ void forEach(Consumer<? super Path> consumer) {
        this.f48133a.forEach(consumer);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getFileName() {
        return n(this.f48133a.getFileName());
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ AbstractC0875i getFileSystem() {
        return C0873g.k(this.f48133a.getFileSystem());
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getName(int i7) {
        return n(this.f48133a.getName(i7));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ int getNameCount() {
        return this.f48133a.getNameCount();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getParent() {
        return n(this.f48133a.getParent());
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getRoot() {
        return n(this.f48133a.getRoot());
    }

    public final /* synthetic */ int hashCode() {
        return this.f48133a.hashCode();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean isAbsolute() {
        return this.f48133a.isAbsolute();
    }

    @Override // j$.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        return new C(this.f48133a.iterator());
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path normalize() {
        return n(this.f48133a.normalize());
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path q(Path path) {
        return n(this.f48133a.resolve(Path.Wrapper.convert(path)));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path r(LinkOption[] linkOptionArr) {
        return n(this.f48133a.toRealPath(AbstractC0878l.l(linkOptionArr)));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path resolve(String str) {
        return n(this.f48133a.resolve(str));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path resolveSibling(String str) {
        return n(this.f48133a.resolveSibling(str));
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator<Path> spliterator() {
        return this.f48133a.spliterator();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean startsWith(String str) {
        return this.f48133a.startsWith(str);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path subpath(int i7, int i8) {
        return n(this.f48133a.subpath(i7, i8));
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path toAbsolutePath() {
        return n(this.f48133a.toAbsolutePath());
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ File toFile() {
        return this.f48133a.toFile();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ String toString() {
        return this.f48133a.toString();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ URI toUri() {
        return this.f48133a.toUri();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path z(Path path) {
        return n(this.f48133a.resolveSibling(Path.Wrapper.convert(path)));
    }
}
