package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class Files {
    static {
        j$.desugar.sun.nio.fs.g.c(new Object[]{H.CREATE_NEW, H.WRITE});
    }

    public static SeekableByteChannel a(Path path, v... vVarArr) {
        Set setEmptySet;
        if (vVarArr.length == 0) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet();
            Collections.addAll(hashSet, vVarArr);
            setEmptySet = hashSet;
        }
        return c(path).q(path, setEmptySet, new FileAttribute[0]);
    }

    public static DirectoryStream b(Path path) {
        return c(path).r(path, s.f48125a);
    }

    private static j$.nio.file.spi.c c(Path path) {
        return path.getFileSystem().i();
    }

    public static Path createDirectory(Path path, FileAttribute<?>... fileAttributeArr) {
        c(path).c(path, fileAttributeArr);
        return path;
    }

    public static boolean exists(Path path, LinkOption... linkOptionArr) {
        if (linkOptionArr.length == 0) {
            c(path);
        }
        try {
            int length = linkOptionArr.length;
            int i7 = 0;
            boolean z6 = true;
            while (i7 < length) {
                LinkOption linkOption = linkOptionArr[i7];
                if (linkOption != LinkOption.NOFOLLOW_LINKS) {
                    linkOption.getClass();
                    throw new AssertionError("Should not get here");
                }
                i7++;
                z6 = false;
            }
            if (z6) {
                c(path).a(path, new EnumC0861a[0]);
            } else {
                readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean isDirectory(Path path, LinkOption... linkOptionArr) {
        if (linkOptionArr.length == 0) {
            c(path);
        }
        try {
            return readAttributes(path, BasicFileAttributes.class, linkOptionArr).isDirectory();
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean isSameFile(Path path, Path path2) {
        return c(path).n(path, path2);
    }

    public static <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> cls, LinkOption... linkOptionArr) {
        return (A) c(path).x(path, cls, linkOptionArr);
    }

    public static Path walkFileTree(Path path, Set<FileVisitOption> set, int i7, FileVisitor<? super Path> fileVisitor) {
        FileVisitResult fileVisitResultVisitFile;
        q qVar = new q(set, i7);
        try {
            C0881o c0881oF = qVar.f(path);
            do {
                int i8 = r.f48124a[c0881oF.d().ordinal()];
                if (i8 == 1) {
                    IOException iOExceptionC = c0881oF.c();
                    if (iOExceptionC != null) {
                        fileVisitor.b(c0881oF.b(), iOExceptionC);
                        throw null;
                    }
                    fileVisitResultVisitFile = fileVisitor.visitFile(c0881oF.b(), c0881oF.a());
                } else if (i8 == 2) {
                    fileVisitResultVisitFile = fileVisitor.preVisitDirectory(c0881oF.b(), c0881oF.a());
                    if (fileVisitResultVisitFile == FileVisitResult.SKIP_SUBTREE || fileVisitResultVisitFile == FileVisitResult.SKIP_SIBLINGS) {
                        qVar.c();
                    }
                } else {
                    if (i8 != 3) {
                        throw new AssertionError("Should not get here");
                    }
                    fileVisitResultVisitFile = fileVisitor.a(c0881oF.b(), c0881oF.c());
                    if (fileVisitResultVisitFile == FileVisitResult.SKIP_SIBLINGS) {
                        fileVisitResultVisitFile = FileVisitResult.CONTINUE;
                    }
                }
                Objects.requireNonNull(fileVisitResultVisitFile);
                if (fileVisitResultVisitFile != FileVisitResult.CONTINUE) {
                    if (fileVisitResultVisitFile == FileVisitResult.TERMINATE) {
                        break;
                    }
                    if (fileVisitResultVisitFile == FileVisitResult.SKIP_SIBLINGS) {
                        qVar.d();
                    }
                    c0881oF = qVar.b();
                } else {
                    c0881oF = qVar.b();
                }
            } while (c0881oF != null);
            qVar.close();
            return path;
        } catch (Throwable th) {
            try {
                qVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
