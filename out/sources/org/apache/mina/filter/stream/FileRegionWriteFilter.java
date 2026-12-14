package org.apache.mina.filter.stream;

import java.io.IOException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;

/* JADX INFO: loaded from: classes8.dex */
public class FileRegionWriteFilter extends AbstractStreamWriteFilter<FileRegion> {
    @Override // org.apache.mina.filter.stream.AbstractStreamWriteFilter
    protected Class<FileRegion> getMessageClass() {
        return FileRegion.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.filter.stream.AbstractStreamWriteFilter
    public IoBuffer getNextBuffer(FileRegion fileRegion) throws IOException {
        if (fileRegion.getRemainingBytes() <= 0) {
            return null;
        }
        IoBuffer ioBufferAllocate = IoBuffer.allocate((int) Math.min(getWriteBufferSize(), fileRegion.getRemainingBytes()));
        fileRegion.update(fileRegion.getFileChannel().read(ioBufferAllocate.buf(), fileRegion.getPosition()));
        ioBufferAllocate.flip();
        return ioBufferAllocate;
    }
}
