package org.apache.mina.filter.codec.serialization;

import com.mapbox.api.geocoding.v6.models.V6Worldview;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.OutputStream;
import java.io.StreamCorruptedException;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class ObjectSerializationInputStream extends InputStream implements ObjectInput, InputStreamRetargetInterface {
    private final ClassLoader classLoader;
    private final DataInputStream in;
    private int maxObjectSize;

    public ObjectSerializationInputStream(InputStream inputStream) {
        this(inputStream, null);
    }

    public int getMaxObjectSize() {
        return this.maxObjectSize;
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public int read() throws IOException {
        return this.in.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        return this.in.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        return this.in.readByte();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        return this.in.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return this.in.readDouble();
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return this.in.readFloat();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.in.readFully(bArr);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        return this.in.readInt();
    }

    @Override // java.io.DataInput
    @Deprecated
    public String readLine() throws IOException {
        return this.in.readLine();
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        return this.in.readLong();
    }

    @Override // java.io.ObjectInput
    public Object readObject() throws IOException, ClassNotFoundException {
        int i7 = this.in.readInt();
        if (i7 <= 0) {
            throw new StreamCorruptedException("Invalid objectSize: " + i7);
        }
        if (i7 <= this.maxObjectSize) {
            int i8 = i7 + 4;
            IoBuffer ioBufferAllocate = IoBuffer.allocate(i8, false);
            ioBufferAllocate.putInt(i7);
            this.in.readFully(ioBufferAllocate.array(), 4, i7);
            ioBufferAllocate.position(0);
            ioBufferAllocate.limit(i8);
            return ioBufferAllocate.getObject(this.classLoader);
        }
        throw new StreamCorruptedException("ObjectSize too big: " + i7 + " (expected: <= " + this.maxObjectSize + ')');
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        return this.in.readShort();
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        return this.in.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        return this.in.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return this.in.readUnsignedShort();
    }

    public void setMaxObjectSize(int i7) {
        if (i7 > 0) {
            this.maxObjectSize = i7;
            return;
        }
        throw new IllegalArgumentException("maxObjectSize: " + i7);
    }

    @Override // java.io.DataInput
    public int skipBytes(int i7) throws IOException {
        return this.in.skipBytes(i7);
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    public ObjectSerializationInputStream(InputStream inputStream, ClassLoader classLoader) {
        this.maxObjectSize = 1048576;
        if (inputStream == null) {
            throw new IllegalArgumentException(V6Worldview.INDIA);
        }
        classLoader = classLoader == null ? Thread.currentThread().getContextClassLoader() : classLoader;
        if (inputStream instanceof DataInputStream) {
            this.in = (DataInputStream) inputStream;
        } else {
            this.in = new DataInputStream(inputStream);
        }
        this.classLoader = classLoader;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i7, int i8) throws IOException {
        this.in.readFully(bArr, i7, i8);
    }
}
