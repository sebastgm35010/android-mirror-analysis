package j$.desugar.sun.nio.fs;

import j$.nio.file.AbstractC0875i;
import j$.nio.file.EnumC0861a;
import j$.nio.file.L;
import j$.nio.file.LinkOption;
import j$.nio.file.M;
import j$.nio.file.N;
import j$.nio.file.O;
import j$.nio.file.Path;
import java.io.File;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Path {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f48032h = Pattern.compile("/+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0875i f48033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f48035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f48036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f48037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f48038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f48039g;

    public o(AbstractC0875i abstractC0875i, String str, String str2, String str3) {
        this(abstractC0875i, str.startsWith("/"), str.isEmpty() ? Collections.singletonList("") : (List) Arrays.stream(f48032h.split(str)).filter(new n()).collect(j$.util.stream.f.a()), str2, str3);
    }

    private o(AbstractC0875i abstractC0875i, boolean z6, List list, String str, String str2) {
        this.f48033a = abstractC0875i;
        this.f48036d = z6;
        this.f48035c = list;
        StringBuilder sb = new StringBuilder();
        sb.append(z6 ? "/" : "");
        sb.append(g.a(list));
        this.f48034b = sb.toString();
        this.f48037e = str;
        this.f48038f = str2;
    }

    @Override // j$.nio.file.Path, java.lang.Comparable
    /* JADX INFO: renamed from: D */
    public final int compareTo(Path path) {
        return this.f48034b.compareTo(((o) path).f48034b);
    }

    @Override // j$.nio.file.Path
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final o q(Path path) {
        if (!(path instanceof o)) {
            throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
        }
        if (path.isAbsolute()) {
            return (o) path;
        }
        return new o(this.f48033a, this.f48034b + "/" + path, this.f48037e, this.f48038f);
    }

    @Override // j$.nio.file.Path
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final o z(Path path) {
        Objects.requireNonNull(path);
        if (!(path instanceof o)) {
            throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
        }
        o parent = getParent();
        return parent == null ? (o) path : parent.q(path);
    }

    @Override // j$.nio.file.Path
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final o toAbsolutePath() {
        if (this.f48036d) {
            return this;
        }
        String str = this.f48038f;
        AbstractC0875i abstractC0875i = this.f48033a;
        String str2 = this.f48037e;
        return new o(abstractC0875i, str2, str2, str).q(this);
    }

    @Override // j$.nio.file.Path
    public final N N(O o6, L[] lArr, M... mArr) {
        throw new UnsupportedOperationException("Watch Service is not supported");
    }

    @Override // j$.nio.file.Path
    public final boolean O(Path path) {
        int nameCount;
        Objects.requireNonNull(path);
        if (!(path instanceof o)) {
            return false;
        }
        if (this.f48036d != path.isAbsolute() || this.f48035c.size() < (nameCount = path.getNameCount())) {
            return false;
        }
        for (int i7 = 0; i7 < nameCount; i7++) {
            if (!getName(i7).equals(path.getName(i7))) {
                return false;
            }
        }
        return true;
    }

    @Override // j$.nio.file.Path
    public final Path U(Path path) {
        if (!(path instanceof o)) {
            throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
        }
        if (this.f48036d != path.isAbsolute()) {
            throw new IllegalArgumentException("'other' is different type of Path in absolute property.");
        }
        List list = this.f48035c;
        int size = list.size();
        List list2 = ((o) path).f48035c;
        int size2 = list2.size();
        int i7 = 0;
        while (i7 < size && i7 < size2 && ((String) list.get(i7)).equals(list2.get(i7))) {
            i7++;
        }
        ArrayList arrayList = new ArrayList();
        for (int i8 = i7; i8 < size; i8++) {
            arrayList.add("..");
        }
        while (i7 < size2) {
            arrayList.add((String) list2.get(i7));
            i7++;
        }
        return new o(this.f48033a, false, arrayList, this.f48037e, this.f48038f);
    }

    @Override // j$.nio.file.Path
    public final boolean W(Path path) {
        Objects.requireNonNull(path);
        if (!(path instanceof o)) {
            return false;
        }
        if (path.isAbsolute()) {
            return equals(path);
        }
        int nameCount = path.getNameCount();
        List list = this.f48035c;
        if (list.size() < nameCount) {
            return false;
        }
        int size = list.size();
        for (int i7 = nameCount - 1; i7 >= 0; i7--) {
            if (!getName((i7 - nameCount) + size).equals(path.getName(i7))) {
                return false;
            }
        }
        return true;
    }

    @Override // j$.nio.file.Path
    public final boolean endsWith(String str) {
        return W(new o(this.f48033a, str, this.f48037e, this.f48038f));
    }

    @Override // j$.nio.file.Path
    public final boolean equals(Object obj) {
        return (obj instanceof o) && compareTo((o) obj) == 0;
    }

    @Override // j$.nio.file.Path
    public final Path getFileName() {
        List list = this.f48035c;
        if (list.isEmpty()) {
            if (this.f48036d) {
                return null;
            }
            return this;
        }
        return new o(this.f48033a, (String) list.get(list.size() - 1), this.f48037e, this.f48038f);
    }

    @Override // j$.nio.file.Path
    public final AbstractC0875i getFileSystem() {
        return this.f48033a;
    }

    @Override // j$.nio.file.Path
    public final int getNameCount() {
        return this.f48035c.size();
    }

    @Override // j$.nio.file.Path
    public final Path getRoot() {
        if (!this.f48036d) {
            return null;
        }
        String str = this.f48037e;
        AbstractC0875i abstractC0875i = this.f48033a;
        String str2 = this.f48038f;
        return new o(abstractC0875i, str2, str, str2);
    }

    public final int hashCode() {
        return this.f48034b.hashCode();
    }

    @Override // j$.nio.file.Path
    public final boolean isAbsolute() {
        return this.f48036d;
    }

    @Override // j$.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        return super.iterator();
    }

    final byte[] n() {
        if (this.f48039g == null) {
            this.f48039g = this.f48034b.getBytes(q.a());
        }
        return this.f48039g;
    }

    @Override // j$.nio.file.Path
    public final Path normalize() {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (String str : this.f48035c) {
            str.getClass();
            if (!str.equals(FileUtils.FILE_EXTENSION_SEPARATOR)) {
                if (str.equals("..")) {
                    arrayDeque.removeLast();
                } else {
                    arrayDeque.add(str);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f48036d ? "/" : "");
        sb.append(g.a(arrayDeque));
        return new o(this.f48033a, sb.toString(), this.f48037e, this.f48038f);
    }

    @Override // j$.nio.file.Path
    public final Path r(LinkOption[] linkOptionArr) {
        AbstractC0875i abstractC0875i = this.f48033a;
        abstractC0875i.i().a(this, EnumC0861a.READ);
        return Arrays.asList(linkOptionArr).contains(LinkOption.NOFOLLOW_LINKS) ? toAbsolutePath() : new o(abstractC0875i, toFile().getCanonicalPath(), this.f48037e, this.f48038f);
    }

    @Override // j$.nio.file.Path
    public final Path resolveSibling(String str) {
        return z(new o(this.f48033a, str, this.f48037e, this.f48038f));
    }

    @Override // j$.nio.file.Path
    public final boolean startsWith(String str) {
        return O(new o(this.f48033a, str, this.f48037e, this.f48038f));
    }

    @Override // j$.nio.file.Path
    public final Path subpath(int i7, int i8) {
        return new o(this.f48033a, g.a(this.f48035c.subList(i7, i8)), this.f48037e, this.f48038f);
    }

    @Override // j$.nio.file.Path
    public final File toFile() {
        return new File(this.f48034b);
    }

    @Override // j$.nio.file.Path
    public final String toString() {
        return this.f48034b;
    }

    @Override // j$.nio.file.Path
    public final URI toUri() {
        return p.f(this);
    }

    @Override // j$.nio.file.Path
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final o getName(int i7) {
        if (i7 >= 0) {
            List list = this.f48035c;
            if (i7 < list.size()) {
                return new o(this.f48033a, (String) list.get(i7), this.f48037e, this.f48038f);
            }
        }
        throw new IllegalArgumentException(String.format("Requested name for index (%d) is out of bound in \n%s.", Integer.valueOf(i7), this));
    }

    @Override // j$.nio.file.Path
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final o getParent() {
        List list = this.f48035c;
        int size = list.size();
        if (size == 0) {
            return null;
        }
        boolean z6 = this.f48036d;
        if (size == 1 && !z6) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (z6) {
            sb.append("/");
        }
        sb.append(g.a(list.subList(0, size - 1)));
        return new o(this.f48033a, sb.toString(), this.f48037e, this.f48038f);
    }
}
