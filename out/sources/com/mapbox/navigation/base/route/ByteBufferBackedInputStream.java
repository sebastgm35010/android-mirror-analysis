package com.mapbox.navigation.base.route;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;
import org.wlf.filedownloader.base.BaseUrlFileInfo;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/base/route/ByteBufferBackedInputStream;", "Ljava/io/InputStream;", "buffer", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)V", "available", "", "read", BaseUrlFileInfo.RANGE_TYPE_BYTES, "", "off", "len", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class ByteBufferBackedInputStream extends InputStream implements InputStreamRetargetInterface {

    @NotNull
    private final ByteBuffer buffer;

    public ByteBufferBackedInputStream(@NotNull ByteBuffer buffer) {
        Intrinsics.j(buffer, "buffer");
        this.buffer = buffer;
        buffer.position(0);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.buffer.remaining();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.buffer.hasRemaining()) {
            return this.buffer.get();
        }
        return -1;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public int read(@NotNull byte[] bytes, int off, int len) {
        Intrinsics.j(bytes, "bytes");
        if (!this.buffer.hasRemaining()) {
            return -1;
        }
        int iJ = d.j(len, this.buffer.remaining());
        this.buffer.get(bytes, off, iJ);
        return iJ;
    }
}
