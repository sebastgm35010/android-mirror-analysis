package org.apache.mina.filter.stream;

import java.io.IOException;
import java.io.InputStream;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class StreamWriteFilter extends AbstractStreamWriteFilter<InputStream> {
    @Override // org.apache.mina.filter.stream.AbstractStreamWriteFilter
    protected Class<InputStream> getMessageClass() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.filter.stream.AbstractStreamWriteFilter
    public IoBuffer getNextBuffer(InputStream inputStream) throws IOException {
        int writeBufferSize = getWriteBufferSize();
        byte[] bArr = new byte[writeBufferSize];
        int i7 = 0;
        int i8 = 0;
        while (i7 < writeBufferSize && (i8 = inputStream.read(bArr, i7, writeBufferSize - i7)) != -1) {
            i7 += i8;
        }
        if (i8 == -1 && i7 == 0) {
            return null;
        }
        return IoBuffer.wrap(bArr, 0, i7);
    }
}
