package j$.desugar.sun.nio.fs;

import java.nio.file.DirectoryStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class k implements DirectoryStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    l f48024a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.nio.file.DirectoryStream, java.lang.Iterable
    public final Iterator iterator() {
        return this.f48024a;
    }
}
