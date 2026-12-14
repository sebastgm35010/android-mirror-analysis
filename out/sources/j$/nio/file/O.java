package j$.nio.file;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.WatchService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WatchService f48065a;

    private /* synthetic */ O(WatchService watchService) {
        this.f48065a = watchService;
    }

    public static /* synthetic */ O a(WatchService watchService) {
        if (watchService == null) {
            return null;
        }
        return new O(watchService);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f48065a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof O) {
            obj = ((O) obj).f48065a;
        }
        return this.f48065a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48065a.hashCode();
    }
}
