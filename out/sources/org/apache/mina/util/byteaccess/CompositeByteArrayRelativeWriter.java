package org.apache.mina.util.byteaccess;

import java.nio.ByteOrder;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class CompositeByteArrayRelativeWriter extends CompositeByteArrayRelativeBase implements IoRelativeWriter {
    private final boolean autoFlush;
    private final Expander expander;
    private final Flusher flusher;

    public static class ChunkedExpander implements Expander {
        private final ByteArrayFactory baf;
        private final int newComponentSize;

        public ChunkedExpander(ByteArrayFactory byteArrayFactory, int i7) {
            this.baf = byteArrayFactory;
            this.newComponentSize = i7;
        }

        @Override // org.apache.mina.util.byteaccess.CompositeByteArrayRelativeWriter.Expander
        public void expand(CompositeByteArray compositeByteArray, int i7) {
            while (i7 > 0) {
                compositeByteArray.addLast(this.baf.create(this.newComponentSize));
                i7 -= this.newComponentSize;
            }
        }
    }

    public interface Expander {
        void expand(CompositeByteArray compositeByteArray, int i7);
    }

    public interface Flusher {
        void flush(ByteArray byteArray);
    }

    public static class NopExpander implements Expander {
        @Override // org.apache.mina.util.byteaccess.CompositeByteArrayRelativeWriter.Expander
        public void expand(CompositeByteArray compositeByteArray, int i7) {
        }
    }

    public CompositeByteArrayRelativeWriter(CompositeByteArray compositeByteArray, Expander expander, Flusher flusher, boolean z6) {
        super(compositeByteArray);
        this.expander = expander;
        this.flusher = flusher;
        this.autoFlush = z6;
    }

    private void prepareForAccess(int i7) {
        int index = (this.cursor.getIndex() + i7) - last();
        if (index > 0) {
            this.expander.expand(this.cba, index);
        }
    }

    @Override // org.apache.mina.util.byteaccess.CompositeByteArrayRelativeBase
    protected void cursorPassedFirstComponent() {
        if (this.autoFlush) {
            flushTo(this.cba.first() + this.cba.getFirst().length());
        }
    }

    public void flush() {
        flushTo(this.cursor.getIndex());
    }

    public void flushTo(int i7) {
        this.flusher.flush(this.cba.removeTo(i7));
    }

    @Override // org.apache.mina.util.byteaccess.CompositeByteArrayRelativeBase, org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
    public /* bridge */ /* synthetic */ ByteOrder order() {
        return super.order();
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void put(byte b7) {
        prepareForAccess(1);
        this.cursor.put(b7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void putChar(char c7) {
        prepareForAccess(2);
        this.cursor.putChar(c7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void putDouble(double d7) {
        prepareForAccess(8);
        this.cursor.putDouble(d7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void putFloat(float f7) {
        prepareForAccess(4);
        this.cursor.putFloat(f7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void putInt(int i7) {
        prepareForAccess(4);
        this.cursor.putInt(i7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void putLong(long j7) {
        prepareForAccess(8);
        this.cursor.putLong(j7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void putShort(short s6) {
        prepareForAccess(2);
        this.cursor.putShort(s6);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void skip(int i7) {
        this.cursor.skip(i7);
    }

    @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
    public void put(IoBuffer ioBuffer) {
        prepareForAccess(ioBuffer.remaining());
        this.cursor.put(ioBuffer);
    }
}
