package org.apache.mina.filter.codec.serialization;

import java.io.NotSerializableException;
import java.io.Serializable;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolEncoderAdapter;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class ObjectSerializationEncoder extends ProtocolEncoderAdapter {
    private int maxObjectSize = Integer.MAX_VALUE;

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void encode(IoSession ioSession, Object obj, ProtocolEncoderOutput protocolEncoderOutput) throws Exception {
        if (!(obj instanceof Serializable)) {
            throw new NotSerializableException();
        }
        IoBuffer ioBufferAllocate = IoBuffer.allocate(64);
        ioBufferAllocate.setAutoExpand(true);
        ioBufferAllocate.putObject(obj);
        int iPosition = ioBufferAllocate.position() - 4;
        if (iPosition <= this.maxObjectSize) {
            ioBufferAllocate.flip();
            protocolEncoderOutput.write(ioBufferAllocate);
            return;
        }
        throw new IllegalArgumentException("The encoded object is too big: " + iPosition + " (> " + this.maxObjectSize + ')');
    }

    public int getMaxObjectSize() {
        return this.maxObjectSize;
    }

    public void setMaxObjectSize(int i7) {
        if (i7 > 0) {
            this.maxObjectSize = i7;
            return;
        }
        throw new IllegalArgumentException("maxObjectSize: " + i7);
    }
}
