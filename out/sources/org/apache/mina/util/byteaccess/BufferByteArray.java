package org.apache.mina.util.byteaccess;

import java.nio.ByteOrder;
import java.util.Collections;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BufferByteArray extends AbstractByteArray {
    protected IoBuffer bb;

    private class CursorImpl implements ByteArray.Cursor {
        private int index;

        public CursorImpl() {
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader
        public byte get() {
            byte b7 = BufferByteArray.this.get(this.index);
            this.index++;
            return b7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public char getChar() {
            char c7 = BufferByteArray.this.getChar(this.index);
            this.index += 2;
            return c7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public double getDouble() {
            double d7 = BufferByteArray.this.getDouble(this.index);
            this.index += 8;
            return d7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public float getFloat() {
            float f7 = BufferByteArray.this.getFloat(this.index);
            this.index += 4;
            return f7;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor
        public int getIndex() {
            return this.index;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader
        public int getInt() {
            int i7 = BufferByteArray.this.getInt(this.index);
            this.index += 4;
            return i7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public long getLong() {
            long j7 = BufferByteArray.this.getLong(this.index);
            this.index += 8;
            return j7;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public int getRemaining() {
            return BufferByteArray.this.last() - this.index;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public short getShort() {
            short s6 = BufferByteArray.this.getShort(this.index);
            this.index += 2;
            return s6;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public boolean hasRemaining() {
            return getRemaining() > 0;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public ByteOrder order() {
            return BufferByteArray.this.order();
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void put(byte b7) {
            BufferByteArray.this.put(this.index, b7);
            this.index++;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putChar(char c7) {
            BufferByteArray.this.putChar(this.index, c7);
            this.index += 2;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putDouble(double d7) {
            BufferByteArray.this.putDouble(this.index, d7);
            this.index += 8;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putFloat(float f7) {
            BufferByteArray.this.putFloat(this.index, f7);
            this.index += 4;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putInt(int i7) {
            BufferByteArray.this.putInt(this.index, i7);
            this.index += 4;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putLong(long j7) {
            BufferByteArray.this.putLong(this.index, j7);
            this.index += 8;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putShort(short s6) {
            BufferByteArray.this.putShort(this.index, s6);
            this.index += 2;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor
        public void setIndex(int i7) {
            if (i7 < 0 || i7 > BufferByteArray.this.last()) {
                throw new IndexOutOfBoundsException();
            }
            this.index = i7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public void skip(int i7) {
            setIndex(this.index + i7);
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public ByteArray slice(int i7) {
            ByteArray byteArraySlice = BufferByteArray.this.slice(this.index, i7);
            this.index += i7;
            return byteArraySlice;
        }

        public CursorImpl(int i7) {
            setIndex(i7);
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader
        public void get(IoBuffer ioBuffer) {
            int iMin = Math.min(getRemaining(), ioBuffer.remaining());
            BufferByteArray.this.get(this.index, ioBuffer);
            this.index += iMin;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void put(IoBuffer ioBuffer) {
            int iRemaining = ioBuffer.remaining();
            BufferByteArray.this.put(this.index, ioBuffer);
            this.index += iRemaining;
        }
    }

    public BufferByteArray(IoBuffer ioBuffer) {
        this.bb = ioBuffer;
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public ByteArray.Cursor cursor() {
        return new CursorImpl();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader, org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public int first() {
        return 0;
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public abstract void free();

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader
    public byte get(int i7) {
        return this.bb.get(i7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public char getChar(int i7) {
        return this.bb.getChar(i7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public double getDouble(int i7) {
        return this.bb.getDouble(i7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public float getFloat(int i7) {
        return this.bb.getFloat(i7);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader
    public int getInt(int i7) {
        return this.bb.getInt(i7);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public Iterable<IoBuffer> getIoBuffers() {
        return Collections.singletonList(this.bb);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public long getLong(int i7) {
        return this.bb.getLong(i7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public short getShort(int i7) {
        return this.bb.getShort(i7);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public IoBuffer getSingleIoBuffer() {
        return this.bb;
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader, org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public int last() {
        return this.bb.limit();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader, org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public ByteOrder order() {
        return this.bb.order();
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void put(int i7, byte b7) {
        this.bb.put(i7, b7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putChar(int i7, char c7) {
        this.bb.putChar(i7, c7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putDouble(int i7, double d7) {
        this.bb.putDouble(i7, d7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putFloat(int i7, float f7) {
        this.bb.putFloat(i7, f7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putInt(int i7, int i8) {
        this.bb.putInt(i7, i8);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putLong(int i7, long j7) {
        this.bb.putLong(i7, j7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putShort(int i7, short s6) {
        this.bb.putShort(i7, s6);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public ByteArray slice(int i7, int i8) {
        int iLimit = this.bb.limit();
        this.bb.position(i7);
        this.bb.limit(i7 + i8);
        IoBuffer ioBufferSlice = this.bb.slice();
        this.bb.limit(iLimit);
        return new BufferByteArray(ioBufferSlice) { // from class: org.apache.mina.util.byteaccess.BufferByteArray.1
            @Override // org.apache.mina.util.byteaccess.BufferByteArray, org.apache.mina.util.byteaccess.ByteArray
            public void free() {
            }
        };
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public ByteArray.Cursor cursor(int i7) {
        return new CursorImpl(i7);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader
    public void get(int i7, IoBuffer ioBuffer) {
        this.bb.position(i7);
        ioBuffer.put(this.bb);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public void order(ByteOrder byteOrder) {
        this.bb.order(byteOrder);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void put(int i7, IoBuffer ioBuffer) {
        this.bb.position(i7);
        this.bb.put(ioBuffer);
    }
}
