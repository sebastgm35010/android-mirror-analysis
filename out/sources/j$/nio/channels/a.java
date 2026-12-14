package j$.nio.channels;

import j$.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.Channel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Channel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FileAttribute[] f48046b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AsynchronousFileChannel f48047a;

    private a(AsynchronousFileChannel asynchronousFileChannel) {
        this.f48047a = asynchronousFileChannel;
    }

    public static /* synthetic */ a a(AsynchronousFileChannel asynchronousFileChannel) {
        if (asynchronousFileChannel == null) {
            return null;
        }
        return new a(asynchronousFileChannel);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f48047a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof a) {
            obj = ((a) obj).f48047a;
        }
        return this.f48047a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48047a.hashCode();
    }

    @Override // java.nio.channels.Channel
    public final /* synthetic */ boolean isOpen() {
        return this.f48047a.isOpen();
    }
}
