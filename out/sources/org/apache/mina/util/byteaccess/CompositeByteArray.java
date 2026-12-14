package org.apache.mina.util.byteaccess;

import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import net.easyconn.carman.utils.FileUtils;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class CompositeByteArray extends AbstractByteArray {
    private final ByteArrayList bas;
    private final ByteArrayFactory byteArrayFactory;
    private ByteOrder order;

    private class CursorImpl implements ByteArray.Cursor {
        private ByteArray.Cursor componentCursor;
        private int componentIndex;
        private ByteArrayList.Node componentNode;
        private int index;
        private final CursorListener listener;

        public CursorImpl(CompositeByteArray compositeByteArray) {
            this(0, null);
        }

        private void prepareForAccess(int i7) {
            ByteArrayList.Node node = this.componentNode;
            if (node != null && node.isRemoved()) {
                this.componentNode = null;
                this.componentCursor = null;
            }
            CompositeByteArray.this.checkBounds(this.index, i7);
            ByteArrayList.Node node2 = this.componentNode;
            if (node2 == null) {
                if (this.index <= ((CompositeByteArray.this.last() - CompositeByteArray.this.first()) / 2) + CompositeByteArray.this.first()) {
                    this.componentNode = CompositeByteArray.this.bas.getFirst();
                    int iFirst = CompositeByteArray.this.first();
                    this.componentIndex = iFirst;
                    CursorListener cursorListener = this.listener;
                    if (cursorListener != null) {
                        cursorListener.enteredFirstComponent(iFirst, this.componentNode.getByteArray());
                    }
                } else {
                    this.componentNode = CompositeByteArray.this.bas.getLast();
                    int iLast = CompositeByteArray.this.last() - this.componentNode.getByteArray().last();
                    this.componentIndex = iLast;
                    CursorListener cursorListener2 = this.listener;
                    if (cursorListener2 != null) {
                        cursorListener2.enteredLastComponent(iLast, this.componentNode.getByteArray());
                    }
                }
            }
            while (this.index < this.componentIndex) {
                ByteArrayList.Node previousNode = this.componentNode.getPreviousNode();
                this.componentNode = previousNode;
                int iLast2 = this.componentIndex - previousNode.getByteArray().last();
                this.componentIndex = iLast2;
                CursorListener cursorListener3 = this.listener;
                if (cursorListener3 != null) {
                    cursorListener3.enteredPreviousComponent(iLast2, this.componentNode.getByteArray());
                }
            }
            while (this.index >= this.componentIndex + this.componentNode.getByteArray().length()) {
                this.componentIndex += this.componentNode.getByteArray().last();
                ByteArrayList.Node nextNode = this.componentNode.getNextNode();
                this.componentNode = nextNode;
                CursorListener cursorListener4 = this.listener;
                if (cursorListener4 != null) {
                    cursorListener4.enteredNextComponent(this.componentIndex, nextNode.getByteArray());
                }
            }
            int i8 = this.index - this.componentIndex;
            ByteArrayList.Node node3 = this.componentNode;
            if (node3 == node2) {
                this.componentCursor.setIndex(i8);
            } else {
                this.componentCursor = node3.getByteArray().cursor(i8);
            }
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader
        public byte get() {
            prepareForAccess(1);
            byte b7 = this.componentCursor.get();
            this.index++;
            return b7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public char getChar() {
            int i7;
            prepareForAccess(2);
            if (this.componentCursor.getRemaining() >= 4) {
                char c7 = this.componentCursor.getChar();
                this.index += 2;
                return c7;
            }
            byte b7 = get();
            byte b8 = get();
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                i7 = (b7 << 8) | (b8 & 255);
            } else {
                i7 = (b7 & 255) | (b8 << 8);
            }
            return (char) i7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public double getDouble() {
            prepareForAccess(8);
            if (this.componentCursor.getRemaining() < 4) {
                return Double.longBitsToDouble(getLong());
            }
            double d7 = this.componentCursor.getDouble();
            this.index += 8;
            return d7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public float getFloat() {
            prepareForAccess(4);
            if (this.componentCursor.getRemaining() < 4) {
                return Float.intBitsToFloat(getInt());
            }
            float f7 = this.componentCursor.getFloat();
            this.index += 4;
            return f7;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor
        public int getIndex() {
            return this.index;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader
        public int getInt() {
            prepareForAccess(4);
            if (this.componentCursor.getRemaining() >= 4) {
                int i7 = this.componentCursor.getInt();
                this.index += 4;
                return i7;
            }
            byte b7 = get();
            byte b8 = get();
            byte b9 = get();
            byte b10 = get();
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                return (b7 << 24) | ((b8 & 255) << 16) | ((b9 & 255) << 8) | (b10 & 255);
            }
            return (b7 & 255) | ((b8 & 255) << 8) | ((b9 & 255) << 16) | (b10 << 24);
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public long getLong() {
            prepareForAccess(8);
            if (this.componentCursor.getRemaining() >= 4) {
                long j7 = this.componentCursor.getLong();
                this.index += 8;
                return j7;
            }
            byte b7 = get();
            byte b8 = get();
            byte b9 = get();
            byte b10 = get();
            byte b11 = get();
            byte b12 = get();
            byte b13 = get();
            byte b14 = get();
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                return ((((long) b7) & 255) << 56) | ((((long) b8) & 255) << 48) | ((((long) b9) & 255) << 40) | ((((long) b10) & 255) << 32) | ((((long) b11) & 255) << 24) | ((((long) b12) & 255) << 16) | ((((long) b13) & 255) << 8) | (((long) b14) & 255);
            }
            return (((long) b7) & 255) | ((((long) b14) & 255) << 56) | ((((long) b13) & 255) << 48) | ((((long) b12) & 255) << 40) | ((((long) b11) & 255) << 32) | ((((long) b10) & 255) << 24) | ((((long) b9) & 255) << 16) | ((((long) b8) & 255) << 8);
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public int getRemaining() {
            return (CompositeByteArray.this.last() - this.index) + 1;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public short getShort() {
            int i7;
            prepareForAccess(2);
            if (this.componentCursor.getRemaining() >= 4) {
                short s6 = this.componentCursor.getShort();
                this.index += 2;
                return s6;
            }
            byte b7 = get();
            byte b8 = get();
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                i7 = (b7 << 8) | (b8 & 255);
            } else {
                i7 = (b7 & 255) | (b8 << 8);
            }
            return (short) i7;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public boolean hasRemaining() {
            return getRemaining() > 0;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public ByteOrder order() {
            return CompositeByteArray.this.order();
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void put(byte b7) {
            prepareForAccess(1);
            this.componentCursor.put(b7);
            this.index++;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putChar(char c7) {
            byte b7;
            int i7;
            prepareForAccess(2);
            if (this.componentCursor.getRemaining() >= 4) {
                this.componentCursor.putChar(c7);
                this.index += 2;
                return;
            }
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                b7 = (byte) ((c7 >> '\b') & 255);
                i7 = c7;
            } else {
                b7 = (byte) (c7 & 255);
                i7 = c7 >> '\b';
            }
            byte b8 = (byte) (i7 & 255);
            put(b7);
            put(b8);
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putDouble(double d7) {
            prepareForAccess(8);
            if (this.componentCursor.getRemaining() < 4) {
                putLong(Double.doubleToLongBits(d7));
            } else {
                this.componentCursor.putDouble(d7);
                this.index += 8;
            }
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putFloat(float f7) {
            prepareForAccess(4);
            if (this.componentCursor.getRemaining() < 4) {
                putInt(Float.floatToIntBits(f7));
            } else {
                this.componentCursor.putFloat(f7);
                this.index += 4;
            }
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putInt(int i7) {
            byte b7;
            byte b8;
            byte b9;
            prepareForAccess(4);
            if (this.componentCursor.getRemaining() >= 4) {
                this.componentCursor.putInt(i7);
                this.index += 4;
                return;
            }
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                b7 = (byte) ((i7 >> 24) & 255);
                b8 = (byte) ((i7 >> 16) & 255);
                b9 = (byte) ((i7 >> 8) & 255);
            } else {
                b7 = (byte) (i7 & 255);
                b8 = (byte) ((i7 >> 8) & 255);
                b9 = (byte) ((i7 >> 16) & 255);
                i7 >>= 24;
            }
            byte b10 = (byte) (i7 & 255);
            put(b7);
            put(b8);
            put(b9);
            put(b10);
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putLong(long j7) {
            byte b7;
            byte b8;
            byte b9;
            byte b10;
            byte b11;
            byte b12;
            byte b13;
            byte b14;
            prepareForAccess(8);
            if (this.componentCursor.getRemaining() >= 4) {
                this.componentCursor.putLong(j7);
                this.index += 8;
                return;
            }
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                b7 = (byte) ((j7 >> 56) & 255);
                b9 = (byte) ((j7 >> 48) & 255);
                b11 = (byte) ((j7 >> 40) & 255);
                b13 = (byte) ((j7 >> 32) & 255);
                b14 = (byte) ((j7 >> 24) & 255);
                b12 = (byte) ((j7 >> 16) & 255);
                b10 = (byte) ((j7 >> 8) & 255);
                b8 = (byte) (j7 & 255);
            } else {
                b7 = (byte) (j7 & 255);
                b8 = (byte) ((j7 >> 56) & 255);
                b9 = (byte) ((j7 >> 8) & 255);
                b10 = (byte) ((j7 >> 48) & 255);
                b11 = (byte) ((j7 >> 16) & 255);
                b12 = (byte) ((j7 >> 40) & 255);
                b13 = (byte) ((j7 >> 24) & 255);
                b14 = (byte) ((j7 >> 32) & 255);
            }
            put(b7);
            put(b9);
            put(b11);
            put(b13);
            put(b14);
            put(b12);
            put(b10);
            put(b8);
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void putShort(short s6) {
            byte b7;
            int i7;
            prepareForAccess(2);
            if (this.componentCursor.getRemaining() >= 4) {
                this.componentCursor.putShort(s6);
                this.index += 2;
                return;
            }
            if (CompositeByteArray.this.order.equals(ByteOrder.BIG_ENDIAN)) {
                b7 = (byte) ((s6 >> 8) & 255);
                i7 = s6;
            } else {
                b7 = (byte) (s6 & 255);
                i7 = s6 >> 8;
            }
            byte b8 = (byte) (i7 & 255);
            put(b7);
            put(b8);
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor
        public void setIndex(int i7) {
            CompositeByteArray.this.checkBounds(i7, 0);
            this.index = i7;
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader, org.apache.mina.util.byteaccess.IoRelativeWriter
        public void skip(int i7) {
            setIndex(this.index + i7);
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeReader
        public ByteArray slice(int i7) {
            CompositeByteArray compositeByteArray = new CompositeByteArray(CompositeByteArray.this.byteArrayFactory);
            while (i7 > 0) {
                prepareForAccess(i7);
                int iMin = Math.min(i7, this.componentCursor.getRemaining());
                compositeByteArray.addLast(this.componentCursor.slice(iMin));
                this.index += iMin;
                i7 -= iMin;
            }
            return compositeByteArray;
        }

        public CursorImpl(CompositeByteArray compositeByteArray, int i7) {
            this(i7, null);
        }

        public CursorImpl(CompositeByteArray compositeByteArray, CursorListener cursorListener) {
            this(0, cursorListener);
        }

        public CursorImpl(int i7, CursorListener cursorListener) {
            this.index = i7;
            this.listener = cursorListener;
        }

        @Override // org.apache.mina.util.byteaccess.ByteArray.Cursor, org.apache.mina.util.byteaccess.IoRelativeReader
        public void get(IoBuffer ioBuffer) {
            while (ioBuffer.hasRemaining()) {
                int iRemaining = ioBuffer.remaining();
                prepareForAccess(iRemaining);
                this.componentCursor.get(ioBuffer);
                this.index += iRemaining - ioBuffer.remaining();
            }
        }

        @Override // org.apache.mina.util.byteaccess.IoRelativeWriter
        public void put(IoBuffer ioBuffer) {
            while (ioBuffer.hasRemaining()) {
                int iRemaining = ioBuffer.remaining();
                prepareForAccess(iRemaining);
                this.componentCursor.put(ioBuffer);
                this.index += iRemaining - ioBuffer.remaining();
            }
        }
    }

    public interface CursorListener {
        void enteredFirstComponent(int i7, ByteArray byteArray);

        void enteredLastComponent(int i7, ByteArray byteArray);

        void enteredNextComponent(int i7, ByteArray byteArray);

        void enteredPreviousComponent(int i7, ByteArray byteArray);
    }

    public CompositeByteArray() {
        this(null);
    }

    private void addHook(ByteArray byteArray) {
        if (byteArray.first() != 0) {
            throw new IllegalArgumentException("Cannot add byte array that doesn't start from 0: " + byteArray.first());
        }
        ByteOrder byteOrder = this.order;
        if (byteOrder == null) {
            this.order = byteArray.order();
        } else {
            if (byteOrder.equals(byteArray.order())) {
                return;
            }
            throw new IllegalArgumentException("Cannot add byte array with different byte order: " + byteArray.order());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBounds(int i7, int i8) {
        int i9 = i8 + i7;
        if (i7 < first()) {
            throw new IndexOutOfBoundsException("Index " + i7 + " less than start " + first() + FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        if (i9 <= last()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i9 + " greater than length " + last() + FileUtils.FILE_EXTENSION_SEPARATOR);
    }

    public void addFirst(ByteArray byteArray) {
        addHook(byteArray);
        this.bas.addFirst(byteArray);
    }

    public void addLast(ByteArray byteArray) {
        addHook(byteArray);
        this.bas.addLast(byteArray);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public ByteArray.Cursor cursor() {
        return new CursorImpl(this);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader, org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public int first() {
        return this.bas.firstByte();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public void free() {
        while (!this.bas.isEmpty()) {
            this.bas.getLast().getByteArray().free();
            this.bas.removeLast();
        }
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader
    public byte get(int i7) {
        return cursor(i7).get();
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public char getChar(int i7) {
        return cursor(i7).getChar();
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public double getDouble(int i7) {
        return cursor(i7).getDouble();
    }

    public ByteArray getFirst() {
        if (this.bas.isEmpty()) {
            return null;
        }
        return this.bas.getFirst().getByteArray();
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public float getFloat(int i7) {
        return cursor(i7).getFloat();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader
    public int getInt(int i7) {
        return cursor(i7).getInt();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public Iterable<IoBuffer> getIoBuffers() {
        if (this.bas.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ByteArrayList.Node first = this.bas.getFirst();
        Iterator<IoBuffer> it = first.getByteArray().getIoBuffers().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        while (first.hasNextNode()) {
            first = first.getNextNode();
            Iterator<IoBuffer> it2 = first.getByteArray().getIoBuffers().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        return arrayList;
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public long getLong(int i7) {
        return cursor(i7).getLong();
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public short getShort(int i7) {
        return cursor(i7).getShort();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public IoBuffer getSingleIoBuffer() {
        if (this.byteArrayFactory == null) {
            throw new IllegalStateException("Can't get single buffer from CompositeByteArray unless it has a ByteArrayFactory.");
        }
        if (this.bas.isEmpty()) {
            return this.byteArrayFactory.create(1).getSingleIoBuffer();
        }
        int iLast = last() - first();
        ByteArray byteArray = this.bas.getFirst().getByteArray();
        if (byteArray.last() == iLast) {
            return byteArray.getSingleIoBuffer();
        }
        ByteArray byteArrayCreate = this.byteArrayFactory.create(iLast);
        IoBuffer singleIoBuffer = byteArrayCreate.getSingleIoBuffer();
        cursor().put(singleIoBuffer);
        while (!this.bas.isEmpty()) {
            ByteArray byteArray2 = this.bas.getLast().getByteArray();
            this.bas.removeLast();
            byteArray2.free();
        }
        this.bas.addLast(byteArrayCreate);
        return singleIoBuffer;
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader, org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public int last() {
        return this.bas.lastByte();
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader, org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public ByteOrder order() {
        ByteOrder byteOrder = this.order;
        if (byteOrder != null) {
            return byteOrder;
        }
        throw new IllegalStateException("Byte order not yet set.");
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void put(int i7, byte b7) {
        cursor(i7).put(b7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putChar(int i7, char c7) {
        cursor(i7).putChar(c7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putDouble(int i7, double d7) {
        cursor(i7).putDouble(d7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putFloat(int i7, float f7) {
        cursor(i7).putFloat(f7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putInt(int i7, int i8) {
        cursor(i7).putInt(i8);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putLong(int i7, long j7) {
        cursor(i7).putLong(j7);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void putShort(int i7, short s6) {
        cursor(i7).putShort(s6);
    }

    public ByteArray removeFirst() {
        ByteArrayList.Node nodeRemoveFirst = this.bas.removeFirst();
        if (nodeRemoveFirst == null) {
            return null;
        }
        return nodeRemoveFirst.getByteArray();
    }

    public ByteArray removeLast() {
        ByteArrayList.Node nodeRemoveLast = this.bas.removeLast();
        if (nodeRemoveLast == null) {
            return null;
        }
        return nodeRemoveLast.getByteArray();
    }

    public ByteArray removeTo(int i7) {
        if (i7 < first() || i7 > last()) {
            throw new IndexOutOfBoundsException();
        }
        CompositeByteArray compositeByteArray = new CompositeByteArray(this.byteArrayFactory);
        int iFirst = first();
        while (true) {
            i7 -= iFirst;
            while (i7 > 0) {
                final ByteArray byteArrayRemoveFirst = removeFirst();
                if (byteArrayRemoveFirst.last() <= i7) {
                    compositeByteArray.addLast(byteArrayRemoveFirst);
                    iFirst = byteArrayRemoveFirst.last();
                } else {
                    IoBuffer singleIoBuffer = byteArrayRemoveFirst.getSingleIoBuffer();
                    int iLimit = singleIoBuffer.limit();
                    singleIoBuffer.position(0);
                    singleIoBuffer.limit(i7);
                    IoBuffer ioBufferSlice = singleIoBuffer.slice();
                    singleIoBuffer.position(i7);
                    singleIoBuffer.limit(iLimit);
                    IoBuffer ioBufferSlice2 = singleIoBuffer.slice();
                    BufferByteArray bufferByteArray = new BufferByteArray(ioBufferSlice) { // from class: org.apache.mina.util.byteaccess.CompositeByteArray.1
                        @Override // org.apache.mina.util.byteaccess.BufferByteArray, org.apache.mina.util.byteaccess.ByteArray
                        public void free() {
                        }
                    };
                    compositeByteArray.addLast(bufferByteArray);
                    i7 -= bufferByteArray.last();
                    addFirst(new BufferByteArray(ioBufferSlice2) { // from class: org.apache.mina.util.byteaccess.CompositeByteArray.2
                        @Override // org.apache.mina.util.byteaccess.BufferByteArray, org.apache.mina.util.byteaccess.ByteArray
                        public void free() {
                            byteArrayRemoveFirst.free();
                        }
                    });
                }
            }
            return compositeByteArray;
        }
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteReader
    public ByteArray slice(int i7, int i8) {
        return cursor(i7).slice(i8);
    }

    public CompositeByteArray(ByteArrayFactory byteArrayFactory) {
        this.bas = new ByteArrayList();
        this.byteArrayFactory = byteArrayFactory;
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public ByteArray.Cursor cursor(int i7) {
        return new CursorImpl(this, i7);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray, org.apache.mina.util.byteaccess.IoAbsoluteReader
    public void get(int i7, IoBuffer ioBuffer) {
        cursor(i7).get(ioBuffer);
    }

    @Override // org.apache.mina.util.byteaccess.IoAbsoluteWriter
    public void put(int i7, IoBuffer ioBuffer) {
        cursor(i7).put(ioBuffer);
    }

    public ByteArray.Cursor cursor(CursorListener cursorListener) {
        return new CursorImpl(this, cursorListener);
    }

    @Override // org.apache.mina.util.byteaccess.ByteArray
    public void order(ByteOrder byteOrder) {
        if (byteOrder == null || !byteOrder.equals(this.order)) {
            this.order = byteOrder;
            if (this.bas.isEmpty()) {
                return;
            }
            for (ByteArrayList.Node first = this.bas.getFirst(); first.hasNextNode(); first = first.getNextNode()) {
                first.getByteArray().order(byteOrder);
            }
        }
    }

    public ByteArray.Cursor cursor(int i7, CursorListener cursorListener) {
        return new CursorImpl(i7, cursorListener);
    }
}
