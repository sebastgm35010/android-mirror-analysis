package org.apache.mina.filter.codec.serialization;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.OutputStream;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class ObjectSerializationOutputStream extends OutputStream implements ObjectOutput {
    private int maxObjectSize = Integer.MAX_VALUE;
    private final DataOutputStream out;

    public ObjectSerializationOutputStream(OutputStream outputStream) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out");
        }
        if (outputStream instanceof DataOutputStream) {
            this.out = (DataOutputStream) outputStream;
        } else {
            this.out = new DataOutputStream(outputStream);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.ObjectOutput
    public void close() throws IOException {
        this.out.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable, java.io.ObjectOutput
    public void flush() throws IOException {
        this.out.flush();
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

    @Override // java.io.OutputStream, java.io.ObjectOutput, java.io.DataOutput
    public void write(int i7) throws IOException {
        this.out.write(i7);
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean z6) throws IOException {
        this.out.writeBoolean(z6);
    }

    @Override // java.io.DataOutput
    public void writeByte(int i7) throws IOException {
        this.out.writeByte(i7);
    }

    @Override // java.io.DataOutput
    public void writeBytes(String str) throws IOException {
        this.out.writeBytes(str);
    }

    @Override // java.io.DataOutput
    public void writeChar(int i7) throws IOException {
        this.out.writeChar(i7);
    }

    @Override // java.io.DataOutput
    public void writeChars(String str) throws IOException {
        this.out.writeChars(str);
    }

    @Override // java.io.DataOutput
    public void writeDouble(double d7) throws IOException {
        this.out.writeDouble(d7);
    }

    @Override // java.io.DataOutput
    public void writeFloat(float f7) throws IOException {
        this.out.writeFloat(f7);
    }

    @Override // java.io.DataOutput
    public void writeInt(int i7) throws IOException {
        this.out.writeInt(i7);
    }

    @Override // java.io.DataOutput
    public void writeLong(long j7) throws IOException {
        this.out.writeLong(j7);
    }

    @Override // java.io.ObjectOutput
    public void writeObject(Object obj) throws IOException {
        IoBuffer ioBufferAllocate = IoBuffer.allocate(64, false);
        ioBufferAllocate.setAutoExpand(true);
        ioBufferAllocate.putObject(obj);
        int iPosition = ioBufferAllocate.position() - 4;
        if (iPosition <= this.maxObjectSize) {
            this.out.write(ioBufferAllocate.array(), 0, ioBufferAllocate.position());
            return;
        }
        throw new IllegalArgumentException("The encoded object is too big: " + iPosition + " (> " + this.maxObjectSize + ')');
    }

    @Override // java.io.DataOutput
    public void writeShort(int i7) throws IOException {
        this.out.writeShort(i7);
    }

    @Override // java.io.DataOutput
    public void writeUTF(String str) throws IOException {
        this.out.writeUTF(str);
    }

    @Override // java.io.OutputStream, java.io.ObjectOutput, java.io.DataOutput
    public void write(byte[] bArr) throws IOException {
        this.out.write(bArr);
    }

    @Override // java.io.OutputStream, java.io.ObjectOutput, java.io.DataOutput
    public void write(byte[] bArr, int i7, int i8) throws IOException {
        this.out.write(bArr, i7, i8);
    }
}
