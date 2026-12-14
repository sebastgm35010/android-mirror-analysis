package j$.nio.file;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements DirectoryStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DirectoryStream f48049a;

    public A(DirectoryStream directoryStream) {
        this.f48049a = directoryStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f48049a.close();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f48049a.forEach(new z(consumer, 0));
    }

    @Override // java.nio.file.DirectoryStream, java.lang.Iterable
    public final Iterator iterator() {
        return new C(this.f48049a.iterator());
    }
}
