package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleFileVisitor<T> implements FileVisitor<T> {
    protected SimpleFileVisitor() {
    }

    @Override // j$.nio.file.FileVisitor
    public final FileVisitResult a(Path path, IOException iOException) throws IOException {
        Objects.requireNonNull(path);
        if (iOException == null) {
            return FileVisitResult.CONTINUE;
        }
        throw iOException;
    }

    @Override // j$.nio.file.FileVisitor
    public final FileVisitResult b(Path path, IOException iOException) throws IOException {
        Objects.requireNonNull(path);
        throw iOException;
    }

    @Override // j$.nio.file.FileVisitor
    public FileVisitResult preVisitDirectory(T t6, BasicFileAttributes basicFileAttributes) {
        Objects.requireNonNull(t6);
        Objects.requireNonNull(basicFileAttributes);
        return FileVisitResult.CONTINUE;
    }

    @Override // j$.nio.file.FileVisitor
    public FileVisitResult visitFile(T t6, BasicFileAttributes basicFileAttributes) {
        Objects.requireNonNull(t6);
        Objects.requireNonNull(basicFileAttributes);
        return FileVisitResult.CONTINUE;
    }
}
