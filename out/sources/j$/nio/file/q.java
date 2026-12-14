package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import java.io.Closeable;
import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.FileSystemLoopException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class q implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f48119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkOption[] f48120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f48122d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f48123e;

    q(Collection collection, int i7) {
        Iterator it = collection.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (AbstractC0879m.f48108a[((FileVisitOption) it.next()).ordinal()] != 1) {
                throw new AssertionError("Should not get here");
            }
            z6 = true;
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("'maxDepth' is negative");
        }
        this.f48119a = z6;
        this.f48120b = z6 ? new LinkOption[0] : new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
        this.f48121c = i7;
    }

    private BasicFileAttributes a(Path path) throws IOException {
        try {
            return Files.readAttributes(path, BasicFileAttributes.class, this.f48120b);
        } catch (IOException e7) {
            if (this.f48119a) {
                return Files.readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            }
            throw e7;
        }
    }

    private C0881o e(Path path, boolean z6, boolean z7) {
        try {
            BasicFileAttributes basicFileAttributesA = a(path);
            ArrayDeque<C0880n> arrayDeque = this.f48122d;
            if (arrayDeque.size() >= this.f48121c || !basicFileAttributesA.isDirectory()) {
                return new C0881o(p.ENTRY, path, basicFileAttributesA);
            }
            if (this.f48119a) {
                Object objFileKey = basicFileAttributesA.fileKey();
                for (C0880n c0880n : arrayDeque) {
                    Object objC = c0880n.c();
                    if (objFileKey == null || objC == null) {
                        try {
                            if (Files.isSameFile(path, c0880n.a())) {
                                return new C0881o(p.ENTRY, path, new FileSystemLoopException(path.toString()));
                            }
                        } catch (IOException | SecurityException unused) {
                            continue;
                        }
                    } else if (objFileKey.equals(objC)) {
                        return new C0881o(p.ENTRY, path, new FileSystemLoopException(path.toString()));
                    }
                }
            }
            try {
                arrayDeque.push(new C0880n(path, basicFileAttributesA.fileKey(), Files.b(path)));
                return new C0881o(p.START_DIRECTORY, path, basicFileAttributesA);
            } catch (IOException e7) {
                return new C0881o(p.ENTRY, path, e7);
            } catch (SecurityException e8) {
                if (z6) {
                    return null;
                }
                throw e8;
            }
        } catch (IOException e9) {
            return new C0881o(p.ENTRY, path, e9);
        } catch (SecurityException e10) {
            if (z6) {
                return null;
            }
            throw e10;
        }
    }

    final C0881o b() {
        Path path;
        IOException cause;
        C0881o c0881oE;
        ArrayDeque arrayDeque = this.f48122d;
        C0880n c0880n = (C0880n) arrayDeque.peek();
        if (c0880n == null) {
            return null;
        }
        do {
            if (c0880n.e()) {
                path = null;
                cause = null;
            } else {
                Iterator itB = c0880n.b();
                try {
                    path = itB.hasNext() ? (Path) itB.next() : null;
                    cause = null;
                } catch (DirectoryIteratorException e7) {
                    cause = e7.getCause();
                    path = null;
                }
            }
            if (path == null) {
                try {
                    c0880n.f().close();
                } catch (IOException e8) {
                    if (cause == null) {
                        cause = e8;
                    } else {
                        cause.addSuppressed(e8);
                    }
                }
                arrayDeque.pop();
                return new C0881o(p.END_DIRECTORY, c0880n.a(), cause);
            }
            c0881oE = e(path, true, true);
        } while (c0881oE == null);
        return c0881oE;
    }

    final void c() {
        ArrayDeque arrayDeque = this.f48122d;
        if (arrayDeque.isEmpty()) {
            return;
        }
        try {
            ((C0880n) arrayDeque.pop()).f().close();
        } catch (IOException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f48123e) {
            return;
        }
        while (!this.f48122d.isEmpty()) {
            c();
        }
        this.f48123e = true;
    }

    final void d() {
        ArrayDeque arrayDeque = this.f48122d;
        if (arrayDeque.isEmpty()) {
            return;
        }
        ((C0880n) arrayDeque.peek()).d();
    }

    final C0881o f(Path path) {
        if (this.f48123e) {
            throw new IllegalStateException("Closed");
        }
        return e(path, false, false);
    }
}
