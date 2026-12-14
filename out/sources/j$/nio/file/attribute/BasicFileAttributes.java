package j$.nio.file.attribute;

/* JADX INFO: loaded from: classes2.dex */
public interface BasicFileAttributes {
    v creationTime();

    Object fileKey();

    boolean isDirectory();

    boolean isOther();

    boolean isRegularFile();

    boolean isSymbolicLink();

    v lastAccessTime();

    v lastModifiedTime();

    long size();
}
