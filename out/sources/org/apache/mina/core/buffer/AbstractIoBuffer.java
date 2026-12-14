package org.apache.mina.core.buffer;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.common.primitives.UnsignedBytes;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractIoBuffer extends IoBuffer {
    private static final long BYTE_MASK = 255;
    private static final long INT_MASK = 4294967295L;
    private static final long SHORT_MASK = 65535;
    private boolean autoExpand;
    private boolean autoShrink;
    private final boolean derived;
    private int mark = -1;
    private int minimumCapacity;
    private boolean recapacityAllowed;

    /* JADX INFO: renamed from: org.apache.mina.core.buffer.AbstractIoBuffer$3, reason: invalid class name */
    class AnonymousClass3 extends ObjectInputStream implements InputStreamRetargetInterface {
        final /* synthetic */ ClassLoader val$classLoader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(InputStream inputStream, ClassLoader classLoader) {
            super(inputStream);
            this.val$classLoader = classLoader;
        }

        @Override // java.io.ObjectInputStream
        protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
            int i7 = read();
            if (i7 < 0) {
                throw new EOFException();
            }
            if (i7 == 0) {
                return super.readClassDescriptor();
            }
            if (i7 == 1) {
                return ObjectStreamClass.lookup(Class.forName(readUTF(), true, this.val$classLoader));
            }
            throw new StreamCorruptedException("Unexpected class descriptor type: " + i7);
        }

        @Override // java.io.ObjectInputStream
        protected Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            Class<?> clsForClass = objectStreamClass.forClass();
            if (clsForClass != null) {
                return clsForClass;
            }
            try {
                return Class.forName(objectStreamClass.getName(), false, this.val$classLoader);
            } catch (ClassNotFoundException unused) {
                return super.resolveClass(objectStreamClass);
            }
        }

        @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }
    }

    protected AbstractIoBuffer(IoBufferAllocator ioBufferAllocator, int i7) {
        this.recapacityAllowed = true;
        IoBuffer.setAllocator(ioBufferAllocator);
        this.recapacityAllowed = true;
        this.derived = false;
        this.minimumCapacity = i7;
    }

    private IoBuffer autoExpand(int i7) {
        if (isAutoExpand()) {
            expand(i7, true);
        }
        return this;
    }

    private static void checkFieldSize(int i7) {
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException("fieldSize cannot be negative: " + i7);
    }

    private String enumConversionErrorMessage(Enum<?> r6, String str) {
        return String.format("%s.%s has an ordinal value too large for a %s", r6.getClass().getName(), r6.name(), str);
    }

    private int getMediumInt(byte b7, byte b8, byte b9) {
        int i7 = ((b8 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((b7 << 16) & 16711680) | (b9 & 255);
        return (b7 & UnsignedBytes.MAX_POWER_OF_TWO) == 128 ? i7 | ViewCompat.MEASURED_STATE_MASK : i7;
    }

    private <E> E toEnum(Class<E> cls, int i7) {
        E[] enumConstants = cls.getEnumConstants();
        if (i7 <= enumConstants.length) {
            return enumConstants[i7];
        }
        throw new IndexOutOfBoundsException(String.format("%d is too large of an ordinal to convert to the enum %s", Integer.valueOf(i7), cls.getName()));
    }

    private <E extends Enum<E>> EnumSet<E> toEnumSet(Class<E> cls, long j7) {
        EnumSet<E> enumSetNoneOf = EnumSet.noneOf(cls);
        long j8 = 1;
        for (E e7 : cls.getEnumConstants()) {
            if ((j8 & j7) == j8) {
                enumSetNoneOf.add(e7);
            }
            j8 <<= 1;
        }
        return enumSetNoneOf;
    }

    private <E extends Enum<E>> long toLong(Set<E> set) {
        long jOrdinal = 0;
        for (E e7 : set) {
            if (e7.ordinal() >= 64) {
                throw new IllegalArgumentException("The enum set is too large to fit in a bit vector: " + set);
            }
            jOrdinal |= 1 << e7.ordinal();
        }
        return jOrdinal;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final CharBuffer asCharBuffer() {
        return buf().asCharBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final DoubleBuffer asDoubleBuffer() {
        return buf().asDoubleBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final FloatBuffer asFloatBuffer() {
        return buf().asFloatBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public InputStream asInputStream() {
        return new AnonymousClass1();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IntBuffer asIntBuffer() {
        return buf().asIntBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final LongBuffer asLongBuffer() {
        return buf().asLongBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public OutputStream asOutputStream() {
        return new OutputStream() { // from class: org.apache.mina.core.buffer.AbstractIoBuffer.2
            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i7, int i8) {
                AbstractIoBuffer.this.put(bArr, i7, i8);
            }

            @Override // java.io.OutputStream
            public void write(int i7) {
                AbstractIoBuffer.this.put((byte) i7);
            }
        };
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer asReadOnlyBuffer() {
        this.recapacityAllowed = false;
        return asReadOnlyBuffer0();
    }

    protected abstract IoBuffer asReadOnlyBuffer0();

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final ShortBuffer asShortBuffer() {
        return buf().asShortBuffer();
    }

    protected abstract void buf(ByteBuffer byteBuffer);

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int capacity() {
        return buf().capacity();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer clear() {
        buf().clear();
        this.mark = -1;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer compact() {
        int i7;
        int iRemaining = remaining();
        int iCapacity = capacity();
        if (iCapacity == 0) {
            return this;
        }
        if (!isAutoShrink() || iRemaining > (iCapacity >>> 2) || iCapacity <= (i7 = this.minimumCapacity)) {
            buf().compact();
        } else {
            int iMax = Math.max(i7, iRemaining << 1);
            int i8 = iCapacity;
            while (true) {
                int i9 = i8 >>> 1;
                if (i9 < iMax) {
                    break;
                }
                i8 = i9;
            }
            int iMax2 = Math.max(iMax, i8);
            if (iMax2 == iCapacity) {
                return this;
            }
            ByteOrder byteOrderOrder = order();
            if (iRemaining > iMax2) {
                throw new IllegalStateException("The amount of the remaining bytes is greater than the new capacity.");
            }
            ByteBuffer byteBufferBuf = buf();
            ByteBuffer byteBufferAllocateNioBuffer = IoBuffer.getAllocator().allocateNioBuffer(iMax2, isDirect());
            byteBufferAllocateNioBuffer.put(byteBufferBuf);
            buf(byteBufferAllocateNioBuffer);
            buf().order(byteOrderOrder);
        }
        this.mark = -1;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer duplicate() {
        this.recapacityAllowed = false;
        return duplicate0();
    }

    protected abstract IoBuffer duplicate0();

    public boolean equals(Object obj) {
        if (!(obj instanceof IoBuffer)) {
            return false;
        }
        IoBuffer ioBuffer = (IoBuffer) obj;
        if (remaining() != ioBuffer.remaining()) {
            return false;
        }
        int iPosition = position();
        int iLimit = limit() - 1;
        int iLimit2 = ioBuffer.limit() - 1;
        while (iLimit >= iPosition) {
            if (get(iLimit) != ioBuffer.get(iLimit2)) {
                return false;
            }
            iLimit--;
            iLimit2--;
        }
        return true;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer expand(int i7) {
        return expand(position(), i7, false);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fill(byte b7, int i7) {
        autoExpand(i7);
        int i8 = i7 >>> 3;
        int i9 = i7 & 7;
        if (i8 > 0) {
            long j7 = (b7 & 255) | ((b7 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((b7 << 16) & 16711680) | (b7 << 24);
            long j8 = (j7 << 32) | (INT_MASK & j7);
            while (i8 > 0) {
                putLong(j8);
                i8--;
            }
        }
        int i10 = i9 >>> 2;
        int i11 = i7 & 3;
        if (i10 > 0) {
            putInt((b7 & 255) | (65280 & (b7 << 8)) | (16711680 & (b7 << 16)) | (b7 << 24));
        }
        int i12 = i7 & 1;
        if ((i11 >> 1) > 0) {
            putShort((short) ((b7 & 255) | (b7 << 8)));
        }
        if (i12 > 0) {
            put(b7);
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fillAndReset(byte b7, int i7) {
        autoExpand(i7);
        int iPosition = position();
        try {
            fill(b7, i7);
            return this;
        } finally {
            position(iPosition);
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer flip() {
        buf().flip();
        this.mark = -1;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final byte get() {
        return buf().get();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final char getChar() {
        return buf().getChar();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final double getDouble() {
        return buf().getDouble();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnum(Class<E> cls) {
        return (E) toEnum(cls, getUnsigned());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumInt(Class<E> cls) {
        return (E) toEnum(cls, getInt());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSet(Class<E> cls) {
        return toEnumSet(cls, ((long) get()) & BYTE_MASK);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetInt(Class<E> cls) {
        return toEnumSet(cls, ((long) getInt()) & INT_MASK);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetLong(Class<E> cls) {
        return toEnumSet(cls, getLong());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetShort(Class<E> cls) {
        return toEnumSet(cls, ((long) getShort()) & 65535);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumShort(Class<E> cls) {
        return (E) toEnum(cls, getUnsignedShort());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final float getFloat() {
        return buf().getFloat();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getHexDump() {
        return getHexDump(Integer.MAX_VALUE);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int getInt() {
        return buf().getInt();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final long getLong() {
        return buf().getLong();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public Object getObject() throws ClassNotFoundException {
        return getObject(Thread.currentThread().getContextClassLoader());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getPrefixedString(CharsetDecoder charsetDecoder) throws CharacterCodingException {
        return getPrefixedString(2, charsetDecoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final short getShort() {
        return buf().getShort();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer getSlice(int i7, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("length: " + i8);
        }
        int iPosition = position();
        int iLimit = limit();
        if (i7 > iLimit) {
            throw new IllegalArgumentException("index: " + i7);
        }
        int i9 = i8 + i7;
        if (i9 <= iLimit) {
            clear();
            limit(i9);
            position(i7);
            IoBuffer ioBufferSlice = slice();
            limit(iLimit);
            position(iPosition);
            return ioBufferSlice;
        }
        throw new IndexOutOfBoundsException("index + length (" + i9 + ") is greater than limit (" + iLimit + ").");
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getString(CharsetDecoder charsetDecoder) throws CharacterCodingException {
        int iIndexOf;
        int i7;
        int i8;
        if (!hasRemaining()) {
            return "";
        }
        boolean zStartsWith = charsetDecoder.charset().name().startsWith(C.UTF16_NAME);
        int iPosition = position();
        int iLimit = limit();
        if (zStartsWith) {
            iIndexOf = iPosition;
            while (true) {
                boolean z6 = get(iIndexOf) == 0;
                int i9 = iIndexOf + 1;
                if (i9 < iLimit) {
                    if (get(i9) != 0) {
                        iIndexOf += 2;
                        if (iIndexOf >= iLimit) {
                        }
                    } else {
                        if (z6) {
                            break;
                        }
                        iIndexOf = i9;
                    }
                }
                iIndexOf = -1;
                break;
            }
            if (iIndexOf < 0) {
                iIndexOf = ((iLimit - iPosition) & (-2)) + iPosition;
            } else {
                i7 = iIndexOf + 2;
                if (i7 <= iLimit) {
                    i8 = i7;
                }
            }
            i8 = iIndexOf;
        } else {
            iIndexOf = indexOf((byte) 0);
            if (iIndexOf < 0) {
                iIndexOf = iLimit;
                i8 = iIndexOf;
            } else {
                i7 = iIndexOf + 1;
                i8 = i7;
            }
        }
        if (iPosition == iIndexOf) {
            position(i8);
            return "";
        }
        limit(iIndexOf);
        charsetDecoder.reset();
        int iRemaining = ((int) (remaining() * charsetDecoder.averageCharsPerByte())) + 1;
        CharBuffer charBufferAllocate = CharBuffer.allocate(iRemaining);
        while (true) {
            CoderResult coderResultDecode = hasRemaining() ? charsetDecoder.decode(buf(), charBufferAllocate, true) : charsetDecoder.flush(charBufferAllocate);
            if (coderResultDecode.isUnderflow()) {
                limit(iLimit);
                position(i8);
                return charBufferAllocate.flip().toString();
            }
            if (coderResultDecode.isOverflow()) {
                CharBuffer charBufferAllocate2 = CharBuffer.allocate(charBufferAllocate.capacity() + iRemaining);
                charBufferAllocate.flip();
                charBufferAllocate2.put(charBufferAllocate);
                charBufferAllocate = charBufferAllocate2;
            } else if (coderResultDecode.isError()) {
                limit(iLimit);
                position(iPosition);
                coderResultDecode.throwException();
            }
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final short getUnsigned() {
        return (short) (get() & 255);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public long getUnsignedInt() {
        return ((long) getInt()) & INT_MASK;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedMediumInt() {
        short unsigned = getUnsigned();
        short unsigned2 = getUnsigned();
        short unsigned3 = getUnsigned();
        if (ByteOrder.BIG_ENDIAN.equals(order())) {
            return (unsigned << 16) | (unsigned2 << 8) | unsigned3;
        }
        return unsigned | (unsigned2 << 8) | (unsigned3 << 16);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedShort() {
        return getShort() & 65535;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final boolean hasRemaining() {
        ByteBuffer byteBufferBuf = buf();
        return byteBufferBuf.limit() > byteBufferBuf.position();
    }

    public int hashCode() {
        int iPosition = position();
        int i7 = 1;
        for (int iLimit = limit() - 1; iLimit >= iPosition; iLimit--) {
            i7 = (i7 * 31) + get(iLimit);
        }
        return i7;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int indexOf(byte b7) {
        if (!hasArray()) {
            int iLimit = limit();
            for (int iPosition = position(); iPosition < iLimit; iPosition++) {
                if (get(iPosition) == b7) {
                    return iPosition;
                }
            }
            return -1;
        }
        int iArrayOffset = arrayOffset();
        int iLimit2 = limit() + iArrayOffset;
        byte[] bArrArray = array();
        for (int iPosition2 = position() + iArrayOffset; iPosition2 < iLimit2; iPosition2++) {
            if (bArrArray[iPosition2] == b7) {
                return iPosition2 - iArrayOffset;
            }
        }
        return -1;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final boolean isAutoExpand() {
        return this.autoExpand && this.recapacityAllowed;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final boolean isAutoShrink() {
        return this.autoShrink && this.recapacityAllowed;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final boolean isDerived() {
        return this.derived;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final boolean isDirect() {
        return buf().isDirect();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final boolean isReadOnly() {
        return buf().isReadOnly();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int limit() {
        return buf().limit();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer mark() {
        ByteBuffer byteBufferBuf = buf();
        byteBufferBuf.mark();
        this.mark = byteBufferBuf.position();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int markValue() {
        return this.mark;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int minimumCapacity() {
        return this.minimumCapacity;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final ByteOrder order() {
        return buf().order();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int position() {
        return buf().position();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean prefixedDataAvailable(int i7) {
        return prefixedDataAvailable(i7, Integer.MAX_VALUE);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer put(byte b7) {
        autoExpand(1);
        buf().put(b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putChar(char c7) {
        autoExpand(2);
        buf().putChar(c7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putDouble(double d7) {
        autoExpand(8);
        buf().putDouble(d7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnum(Enum<?> r6) {
        if (r6.ordinal() <= BYTE_MASK) {
            return put((byte) r6.ordinal());
        }
        throw new IllegalArgumentException(enumConversionErrorMessage(r6, "byte"));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumInt(Enum<?> r6) {
        return putInt(r6.ordinal());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSet(Set<E> set) {
        long j7 = toLong(set);
        if (((-256) & j7) == 0) {
            return put((byte) j7);
        }
        throw new IllegalArgumentException("The enum set is too large to fit in a byte: " + set);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetInt(Set<E> set) {
        long j7 = toLong(set);
        if (((-4294967296L) & j7) == 0) {
            return putInt((int) j7);
        }
        throw new IllegalArgumentException("The enum set is too large to fit in an int: " + set);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetLong(Set<E> set) {
        return putLong(toLong(set));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetShort(Set<E> set) {
        long j7 = toLong(set);
        if (((-65536) & j7) == 0) {
            return putShort((short) j7);
        }
        throw new IllegalArgumentException("The enum set is too large to fit in a short: " + set);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumShort(Enum<?> r6) {
        if (r6.ordinal() <= 65535) {
            return putShort((short) r6.ordinal());
        }
        throw new IllegalArgumentException(enumConversionErrorMessage(r6, "short"));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putFloat(float f7) {
        autoExpand(4);
        buf().putFloat(f7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putInt(int i7) {
        autoExpand(4);
        buf().putInt(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putLong(long j7) {
        autoExpand(8);
        buf().putLong(j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putMediumInt(int i7) {
        byte b7 = (byte) (i7 >> 16);
        byte b8 = (byte) (i7 >> 8);
        byte b9 = (byte) i7;
        if (ByteOrder.BIG_ENDIAN.equals(order())) {
            put(b7).put(b8).put(b9);
        } else {
            put(b9).put(b8).put(b7);
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putObject(Object obj) throws Throwable {
        int iPosition = position();
        skip(4);
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(asOutputStream()) { // from class: org.apache.mina.core.buffer.AbstractIoBuffer.4
                    @Override // java.io.ObjectOutputStream
                    protected void writeClassDescriptor(ObjectStreamClass objectStreamClass) throws IOException {
                        Class<?> clsForClass = objectStreamClass.forClass();
                        if (clsForClass.isArray() || clsForClass.isPrimitive() || !Serializable.class.isAssignableFrom(clsForClass)) {
                            write(0);
                            super.writeClassDescriptor(objectStreamClass);
                        } else {
                            write(1);
                            writeUTF(objectStreamClass.getName());
                        }
                    }
                };
                try {
                    objectOutputStream2.writeObject(obj);
                    objectOutputStream2.flush();
                    try {
                        objectOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    int iPosition2 = position();
                    position(iPosition);
                    putInt((iPosition2 - iPosition) - 4);
                    position(iPosition2);
                    return this;
                } catch (IOException e7) {
                    e = e7;
                    throw new BufferDataException(e);
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e = e8;
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        return putPrefixedString(charSequence, 2, 0, charsetEncoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putShort(short s6) {
        autoExpand(2);
        buf().putShort(s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putString(CharSequence charSequence, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        if (charSequence.length() == 0) {
            return this;
        }
        CharBuffer charBufferWrap = CharBuffer.wrap(charSequence);
        charsetEncoder.reset();
        int i7 = 0;
        while (true) {
            CoderResult coderResultEncode = charBufferWrap.hasRemaining() ? charsetEncoder.encode(charBufferWrap, buf(), true) : charsetEncoder.flush(buf());
            if (coderResultEncode.isUnderflow()) {
                return this;
            }
            if (!coderResultEncode.isOverflow()) {
                i7 = 0;
            } else if (isAutoExpand()) {
                if (i7 == 0) {
                    autoExpand((int) Math.ceil(charBufferWrap.remaining() * charsetEncoder.averageBytesPerChar()));
                } else {
                    if (i7 != 1) {
                        throw new RuntimeException("Expanded by " + ((int) Math.ceil(charBufferWrap.remaining() * charsetEncoder.maxBytesPerChar())) + " but that wasn't enough for '" + ((Object) charSequence) + "'");
                    }
                    autoExpand((int) Math.ceil(charBufferWrap.remaining() * charsetEncoder.maxBytesPerChar()));
                }
                i7++;
            }
            coderResultEncode.throwException();
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(byte b7) {
        autoExpand(1);
        buf().put((byte) (b7 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(byte b7) {
        autoExpand(4);
        buf().putInt(b7 & 255);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(byte b7) {
        autoExpand(2);
        buf().putShort((short) (b7 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int remaining() {
        ByteBuffer byteBufferBuf = buf();
        return byteBufferBuf.limit() - byteBufferBuf.position();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer reset() {
        buf().reset();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer rewind() {
        buf().rewind();
        this.mark = -1;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer setAutoExpand(boolean z6) {
        if (!this.recapacityAllowed) {
            throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
        }
        this.autoExpand = z6;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer setAutoShrink(boolean z6) {
        if (!this.recapacityAllowed) {
            throw new IllegalStateException("Derived buffers and their parent can't be shrinked.");
        }
        this.autoShrink = z6;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer shrink() {
        if (!this.recapacityAllowed) {
            throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
        }
        int iPosition = position();
        int iCapacity = capacity();
        int iLimit = limit();
        if (iCapacity == iLimit) {
            return this;
        }
        int iMax = Math.max(this.minimumCapacity, iLimit);
        int i7 = iCapacity;
        do {
            int i8 = i7 >>> 1;
            if (i8 < iMax) {
                break;
            }
            i7 = i8;
        } while (iMax != 0);
        int iMax2 = Math.max(iMax, i7);
        if (iMax2 == iCapacity) {
            return this;
        }
        ByteOrder byteOrderOrder = order();
        ByteBuffer byteBufferBuf = buf();
        ByteBuffer byteBufferAllocateNioBuffer = IoBuffer.getAllocator().allocateNioBuffer(iMax2, isDirect());
        byteBufferBuf.position(0);
        byteBufferBuf.limit(iLimit);
        byteBufferAllocateNioBuffer.put(byteBufferBuf);
        buf(byteBufferAllocateNioBuffer);
        buf().position(iPosition);
        buf().limit(iLimit);
        buf().order(byteOrderOrder);
        this.mark = -1;
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer skip(int i7) {
        autoExpand(i7);
        return position(position() + i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer slice() {
        this.recapacityAllowed = false;
        return slice0();
    }

    protected abstract IoBuffer slice0();

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer sweep() {
        clear();
        return fillAndReset(remaining());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (isDirect()) {
            sb.append("DirectBuffer");
        } else {
            sb.append("HeapBuffer");
        }
        sb.append("[pos=");
        sb.append(position());
        sb.append(" lim=");
        sb.append(limit());
        sb.append(" cap=");
        sb.append(capacity());
        sb.append(": ");
        sb.append(getHexDump(16));
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: org.apache.mina.core.buffer.AbstractIoBuffer$1, reason: invalid class name */
    class AnonymousClass1 extends InputStream implements InputStreamRetargetInterface {
        AnonymousClass1() {
        }

        @Override // java.io.InputStream
        public int available() {
            return AbstractIoBuffer.this.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i7) {
            AbstractIoBuffer.this.mark();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (AbstractIoBuffer.this.hasRemaining()) {
                return AbstractIoBuffer.this.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            AbstractIoBuffer.this.reset();
        }

        @Override // java.io.InputStream
        public long skip(long j7) {
            int iRemaining = j7 > 2147483647L ? AbstractIoBuffer.this.remaining() : Math.min(AbstractIoBuffer.this.remaining(), (int) j7);
            AbstractIoBuffer.this.skip(iRemaining);
            return iRemaining;
        }

        @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i7, int i8) {
            int iRemaining = AbstractIoBuffer.this.remaining();
            if (iRemaining <= 0) {
                return -1;
            }
            int iMin = Math.min(iRemaining, i8);
            AbstractIoBuffer.this.get(bArr, i7, iMin);
            return iMin;
        }
    }

    private IoBuffer expand(int i7, boolean z6) {
        return expand(position(), i7, z6);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer capacity(int i7) {
        if (!this.recapacityAllowed) {
            throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
        }
        if (i7 > capacity()) {
            int iPosition = position();
            int iLimit = limit();
            ByteOrder byteOrderOrder = order();
            ByteBuffer byteBufferBuf = buf();
            ByteBuffer byteBufferAllocateNioBuffer = IoBuffer.getAllocator().allocateNioBuffer(i7, isDirect());
            byteBufferBuf.clear();
            byteBufferAllocateNioBuffer.put(byteBufferBuf);
            buf(byteBufferAllocateNioBuffer);
            buf().limit(iLimit);
            if (this.mark >= 0) {
                buf().position(this.mark);
                buf().mark();
            }
            buf().position(iPosition);
            buf().order(byteOrderOrder);
        }
        return this;
    }

    @Override // java.lang.Comparable
    public int compareTo(IoBuffer ioBuffer) {
        int iPosition = position() + Math.min(remaining(), ioBuffer.remaining());
        int iPosition2 = position();
        int iPosition3 = ioBuffer.position();
        while (iPosition2 < iPosition) {
            byte b7 = get(iPosition2);
            byte b8 = ioBuffer.get(iPosition3);
            if (b7 != b8) {
                return b7 < b8 ? -1 : 1;
            }
            iPosition2++;
            iPosition3++;
        }
        return remaining() - ioBuffer.remaining();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final byte get(int i7) {
        return buf().get(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final char getChar(int i7) {
        return buf().getChar(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final double getDouble(int i7) {
        return buf().getDouble(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnum(int i7, Class<E> cls) {
        return (E) toEnum(cls, getUnsigned(i7));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumInt(int i7, Class<E> cls) {
        return (E) toEnum(cls, getInt(i7));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSet(int i7, Class<E> cls) {
        return toEnumSet(cls, ((long) get(i7)) & BYTE_MASK);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetInt(int i7, Class<E> cls) {
        return toEnumSet(cls, ((long) getInt(i7)) & INT_MASK);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetLong(int i7, Class<E> cls) {
        return toEnumSet(cls, getLong(i7));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetShort(int i7, Class<E> cls) {
        return toEnumSet(cls, ((long) getShort(i7)) & 65535);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumShort(int i7, Class<E> cls) {
        return (E) toEnum(cls, getUnsignedShort(i7));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final float getFloat(int i7) {
        return buf().getFloat(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getHexDump(int i7) {
        return IoBufferHexDumper.getHexdump(this, i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final int getInt(int i7) {
        return buf().getInt(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final long getLong(int i7) {
        return buf().getLong(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getMediumInt() {
        byte b7 = get();
        byte b8 = get();
        byte b9 = get();
        return ByteOrder.BIG_ENDIAN.equals(order()) ? getMediumInt(b7, b8, b9) : getMediumInt(b9, b8, b7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public Object getObject(ClassLoader classLoader) throws Throwable {
        if (!prefixedDataAvailable(4)) {
            throw new BufferUnderflowException();
        }
        int i7 = getInt();
        if (i7 <= 4) {
            throw new BufferDataException("Object length should be greater than 4: " + i7);
        }
        int iLimit = limit();
        limit(position() + i7);
        AnonymousClass3 anonymousClass3 = null;
        try {
            try {
                AnonymousClass3 anonymousClass4 = new AnonymousClass3(asInputStream(), classLoader);
                try {
                    Object object = anonymousClass4.readObject();
                    try {
                        anonymousClass4.close();
                    } catch (IOException unused) {
                    }
                    limit(iLimit);
                    return object;
                } catch (IOException e7) {
                    e = e7;
                    throw new BufferDataException(e);
                } catch (Throwable th) {
                    th = th;
                    anonymousClass3 = anonymousClass4;
                    if (anonymousClass3 != null) {
                        try {
                            anonymousClass3.close();
                        } catch (IOException unused2) {
                        }
                    }
                    limit(iLimit);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e = e8;
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getPrefixedString(int i7, CharsetDecoder charsetDecoder) throws CharacterCodingException {
        int unsigned;
        if (!prefixedDataAvailable(i7)) {
            throw new BufferUnderflowException();
        }
        if (i7 == 1) {
            unsigned = getUnsigned();
        } else if (i7 != 2) {
            unsigned = i7 != 4 ? 0 : getInt();
        } else {
            unsigned = getUnsignedShort();
        }
        if (unsigned == 0) {
            return "";
        }
        if (charsetDecoder.charset().name().startsWith(C.UTF16_NAME) && (unsigned & 1) != 0) {
            throw new BufferDataException("fieldSize is not even for a UTF-16 string.");
        }
        int iLimit = limit();
        int iPosition = position() + unsigned;
        if (iLimit < iPosition) {
            throw new BufferUnderflowException();
        }
        limit(iPosition);
        charsetDecoder.reset();
        int iRemaining = ((int) (remaining() * charsetDecoder.averageCharsPerByte())) + 1;
        CharBuffer charBufferAllocate = CharBuffer.allocate(iRemaining);
        while (true) {
            CoderResult coderResultDecode = hasRemaining() ? charsetDecoder.decode(buf(), charBufferAllocate, true) : charsetDecoder.flush(charBufferAllocate);
            if (coderResultDecode.isUnderflow()) {
                limit(iLimit);
                position(iPosition);
                return charBufferAllocate.flip().toString();
            }
            if (coderResultDecode.isOverflow()) {
                CharBuffer charBufferAllocate2 = CharBuffer.allocate(charBufferAllocate.capacity() + iRemaining);
                charBufferAllocate.flip();
                charBufferAllocate2.put(charBufferAllocate);
                charBufferAllocate = charBufferAllocate2;
            } else {
                coderResultDecode.throwException();
            }
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final short getShort(int i7) {
        return buf().getShort(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final short getUnsigned(int i7) {
        return (short) (get(i7) & 255);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public long getUnsignedInt(int i7) {
        return ((long) getInt(i7)) & INT_MASK;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedShort(int i7) {
        return getShort(i7) & 65535;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer limit(int i7) {
        autoExpand(i7, 0);
        buf().limit(i7);
        if (this.mark > i7) {
            this.mark = -1;
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer minimumCapacity(int i7) {
        if (i7 >= 0) {
            this.minimumCapacity = i7;
            return this;
        }
        throw new IllegalArgumentException("minimumCapacity: " + i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer order(ByteOrder byteOrder) {
        buf().order(byteOrder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer position(int i7) {
        autoExpand(i7, 0);
        buf().position(i7);
        if (this.mark > i7) {
            this.mark = -1;
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean prefixedDataAvailable(int i7, int i8) {
        int unsigned;
        if (remaining() < i7) {
            return false;
        }
        if (i7 == 1) {
            unsigned = getUnsigned(position());
        } else if (i7 == 2) {
            unsigned = getUnsignedShort(position());
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("prefixLength: " + i7);
            }
            unsigned = getInt(position());
        }
        if (unsigned >= 0 && unsigned <= i8) {
            return remaining() - i7 >= unsigned;
        }
        throw new BufferDataException("dataLength: " + unsigned);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumInt(int i7, Enum<?> r6) {
        return putInt(i7, r6.ordinal());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetLong(int i7, Set<E> set) {
        return putLong(i7, toLong(set));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        return putPrefixedString(charSequence, i7, 0, charsetEncoder);
    }

    private IoBuffer autoExpand(int i7, int i8) {
        if (isAutoExpand()) {
            expand(i7, i8, true);
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer expand(int i7, int i8) {
        return expand(i7, i8, false);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer get(byte[] bArr, int i7, int i8) {
        buf().get(bArr, i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer put(int i7, byte b7) {
        autoExpand(i7, 1);
        buf().put(i7, b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putChar(int i7, char c7) {
        autoExpand(i7, 2);
        buf().putChar(i7, c7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putDouble(int i7, double d7) {
        autoExpand(i7, 8);
        buf().putDouble(i7, d7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putFloat(int i7, float f7) {
        autoExpand(i7, 4);
        buf().putFloat(i7, f7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putInt(int i7, int i8) {
        autoExpand(i7, 4);
        buf().putInt(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putLong(int i7, long j7) {
        autoExpand(i7, 8);
        buf().putLong(i7, j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, int i7, int i8, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        return putPrefixedString(charSequence, i7, i8, (byte) 0, charsetEncoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putShort(int i7, short s6) {
        autoExpand(i7, 2);
        buf().putShort(i7, s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, byte b7) {
        autoExpand(i7, 1);
        buf().put(i7, (byte) (b7 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(int i7, byte b7) {
        autoExpand(i7, 4);
        buf().putInt(i7, b7 & 255);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(int i7, byte b7) {
        autoExpand(i7, 2);
        buf().putShort(i7, (short) (b7 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer sweep(byte b7) {
        clear();
        return fillAndReset(b7, remaining());
    }

    private IoBuffer expand(int i7, int i8, boolean z6) {
        if (this.recapacityAllowed) {
            int i9 = i7 + i8;
            int iNormalizeCapacity = z6 ? IoBuffer.normalizeCapacity(i9) : i9;
            if (iNormalizeCapacity > capacity()) {
                capacity(iNormalizeCapacity);
            }
            if (i9 > limit()) {
                buf().limit(i9);
            }
            return this;
        }
        throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer get(byte[] bArr) {
        return get(bArr, 0, bArr.length);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnum(int i7, Enum<?> r6) {
        if (r6.ordinal() <= BYTE_MASK) {
            return put(i7, (byte) r6.ordinal());
        }
        throw new IllegalArgumentException(enumConversionErrorMessage(r6, "byte"));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSet(int i7, Set<E> set) {
        long j7 = toLong(set);
        if (((-256) & j7) == 0) {
            return put(i7, (byte) j7);
        }
        throw new IllegalArgumentException("The enum set is too large to fit in a byte: " + set);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetInt(int i7, Set<E> set) {
        long j7 = toLong(set);
        if (((-4294967296L) & j7) == 0) {
            return putInt(i7, (int) j7);
        }
        throw new IllegalArgumentException("The enum set is too large to fit in an int: " + set);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetShort(int i7, Set<E> set) {
        long j7 = toLong(set);
        if (((-65536) & j7) == 0) {
            return putShort(i7, (short) j7);
        }
        throw new IllegalArgumentException("The enum set is too large to fit in a short: " + set);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumShort(int i7, Enum<?> r6) {
        if (r6.ordinal() <= 65535) {
            return putShort(i7, (short) r6.ordinal());
        }
        throw new IllegalArgumentException(enumConversionErrorMessage(r6, "short"));
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putMediumInt(int i7, int i8) {
        byte b7 = (byte) (i8 >> 16);
        byte b8 = (byte) (i8 >> 8);
        byte b9 = (byte) i8;
        if (ByteOrder.BIG_ENDIAN.equals(order())) {
            put(i7, b7).put(i7 + 1, b8).put(i7 + 2, b9);
        } else {
            put(i7, b9).put(i7 + 1, b8).put(i7 + 2, b7);
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, int i7, int i8, byte b7, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        int i9;
        int i10;
        CoderResult coderResultFlush;
        int i11 = 4;
        int i12 = 2;
        boolean z6 = true;
        if (i7 == 1) {
            i9 = 255;
        } else if (i7 == 2) {
            i9 = 65535;
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("prefixLength: " + i7);
            }
            i9 = Integer.MAX_VALUE;
        }
        if (charSequence.length() <= i9) {
            if (charSequence.length() == 0) {
                if (i7 == 1) {
                    put((byte) 0);
                } else if (i7 == 2) {
                    putShort((short) 0);
                } else if (i7 == 4) {
                    putInt(0);
                }
                return this;
            }
            if (i8 == 0 || i8 == 1) {
                i10 = 0;
            } else if (i8 == 2) {
                i10 = 1;
            } else {
                if (i8 != 4) {
                    throw new IllegalArgumentException("padding: " + i8);
                }
                i10 = 3;
            }
            CharBuffer charBufferWrap = CharBuffer.wrap(charSequence);
            skip(i7);
            int iPosition = position();
            charsetEncoder.reset();
            int i13 = 0;
            while (true) {
                if (charBufferWrap.hasRemaining()) {
                    coderResultFlush = charsetEncoder.encode(charBufferWrap, buf(), z6);
                } else {
                    coderResultFlush = charsetEncoder.flush(buf());
                }
                if (position() - iPosition <= i9) {
                    if (coderResultFlush.isUnderflow()) {
                        fill(b7, i8 - ((position() - iPosition) & i10));
                        int iPosition2 = position() - iPosition;
                        if (i7 == z6) {
                            put(iPosition - (z6 ? 1 : 0), (byte) iPosition2);
                        } else if (i7 == i12) {
                            putShort(iPosition - i12, (short) iPosition2);
                        } else if (i7 == i11) {
                            putInt(iPosition - i11, iPosition2);
                        }
                        return this;
                    }
                    if (!coderResultFlush.isOverflow()) {
                        i13 = 0;
                    } else if (isAutoExpand()) {
                        if (i13 == 0) {
                            i9 = i9;
                            autoExpand((int) Math.ceil(charBufferWrap.remaining() * charsetEncoder.averageBytesPerChar()));
                            i13++;
                            i9 = i9;
                            i11 = 4;
                            i12 = 2;
                            z6 = true;
                        } else if (i13 == z6) {
                            autoExpand((int) Math.ceil(charBufferWrap.remaining() * charsetEncoder.maxBytesPerChar()));
                            i13++;
                            i11 = 4;
                            i12 = 2;
                        } else {
                            throw new RuntimeException("Expanded by " + ((int) Math.ceil(charBufferWrap.remaining() * charsetEncoder.maxBytesPerChar())) + " but that wasn't enough for '" + ((Object) charSequence) + "'");
                        }
                    }
                    coderResultFlush.throwException();
                    i9 = i9;
                    i11 = 4;
                    i12 = 2;
                    z6 = true;
                } else {
                    throw new IllegalArgumentException("The specified string is too long.");
                }
            }
        } else {
            throw new IllegalArgumentException("The specified string is too long.");
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fillAndReset(int i7) {
        autoExpand(i7);
        int iPosition = position();
        try {
            fill(i7);
            return this;
        } finally {
            position(iPosition);
        }
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedMediumInt(int i7) {
        short unsigned = getUnsigned(i7);
        short unsigned2 = getUnsigned(i7 + 1);
        short unsigned3 = getUnsigned(i7 + 2);
        return ByteOrder.BIG_ENDIAN.equals(order()) ? unsigned3 | (unsigned << 16) | (unsigned2 << 8) : (unsigned3 << 16) | (unsigned2 << 8) | unsigned;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer put(ByteBuffer byteBuffer) {
        autoExpand(byteBuffer.remaining());
        buf().put(byteBuffer);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(short s6) {
        autoExpand(1);
        buf().put((byte) (s6 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(short s6) {
        autoExpand(4);
        buf().putInt(s6 & 65535);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(short s6) {
        autoExpand(2);
        buf().putShort(s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fill(int i7) {
        autoExpand(i7);
        int i8 = i7 & 7;
        for (int i9 = i7 >>> 3; i9 > 0; i9--) {
            putLong(0L);
        }
        int i10 = i8 >>> 2;
        int i11 = i7 & 3;
        if (i10 > 0) {
            putInt(0);
        }
        int i12 = i7 & 1;
        if ((i11 >> 1) > 0) {
            putShort((short) 0);
        }
        if (i12 > 0) {
            put((byte) 0);
        }
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer put(byte[] bArr, int i7, int i8) {
        autoExpand(i8);
        buf().put(bArr, i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, short s6) {
        autoExpand(i7, 1);
        buf().put(i7, (byte) (s6 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(int i7, short s6) {
        autoExpand(i7, 4);
        buf().putInt(i7, s6 & 65535);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(int i7, short s6) {
        autoExpand(i7, 2);
        buf().putShort(i7, s6);
        return this;
    }

    protected AbstractIoBuffer(AbstractIoBuffer abstractIoBuffer) {
        this.recapacityAllowed = true;
        IoBuffer.setAllocator(IoBuffer.getAllocator());
        this.recapacityAllowed = false;
        this.derived = true;
        this.minimumCapacity = abstractIoBuffer.minimumCapacity;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getMediumInt(int i7) {
        byte b7 = get(i7);
        byte b8 = get(i7 + 1);
        byte b9 = get(i7 + 2);
        if (ByteOrder.BIG_ENDIAN.equals(order())) {
            return getMediumInt(b7, b8, b9);
        }
        return getMediumInt(b9, b8, b7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(IoBuffer ioBuffer) {
        return put(ioBuffer.buf());
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7) {
        autoExpand(1);
        buf().put((byte) (i7 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(int i7) {
        autoExpand(4);
        buf().putInt(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(int i7) {
        autoExpand(2);
        buf().putShort((short) i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(byte[] bArr) {
        return put(bArr, 0, bArr.length);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, int i8) {
        autoExpand(i7, 1);
        buf().put(i7, (byte) (i8 & 255));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(int i7, int i8) {
        autoExpand(i7, 4);
        buf().putInt(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(int i7, int i8) {
        autoExpand(i7, 2);
        buf().putShort(i7, (short) i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer getSlice(int i7) {
        if (i7 >= 0) {
            int iPosition = position();
            int iLimit = limit();
            int i8 = iPosition + i7;
            if (iLimit >= i8) {
                limit(i8);
                IoBuffer ioBufferSlice = slice();
                position(i8);
                limit(iLimit);
                return ioBufferSlice;
            }
            throw new IndexOutOfBoundsException("position + length (" + i8 + ") is greater than limit (" + iLimit + ").");
        }
        throw new IllegalArgumentException("length: " + i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(long j7) {
        autoExpand(1);
        buf().put((byte) (j7 & BYTE_MASK));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(long j7) {
        autoExpand(4);
        buf().putInt((int) j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(long j7) {
        autoExpand(2);
        buf().putShort((short) j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putString(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        CoderResult coderResultFlush;
        checkFieldSize(i7);
        if (i7 == 0) {
            return this;
        }
        autoExpand(i7);
        boolean zStartsWith = charsetEncoder.charset().name().startsWith(C.UTF16_NAME);
        if (zStartsWith && (i7 & 1) != 0) {
            throw new IllegalArgumentException("fieldSize is not even.");
        }
        int iLimit = limit();
        int iPosition = position() + i7;
        if (iLimit >= iPosition) {
            if (charSequence.length() == 0) {
                if (!zStartsWith) {
                    put((byte) 0);
                } else {
                    put((byte) 0);
                    put((byte) 0);
                }
                position(iPosition);
                return this;
            }
            CharBuffer charBufferWrap = CharBuffer.wrap(charSequence);
            limit(iPosition);
            charsetEncoder.reset();
            while (true) {
                if (charBufferWrap.hasRemaining()) {
                    coderResultFlush = charsetEncoder.encode(charBufferWrap, buf(), true);
                } else {
                    coderResultFlush = charsetEncoder.flush(buf());
                }
                if (coderResultFlush.isUnderflow() || coderResultFlush.isOverflow()) {
                    break;
                }
                coderResultFlush.throwException();
            }
            limit(iLimit);
            if (position() < iPosition) {
                if (!zStartsWith) {
                    put((byte) 0);
                } else {
                    put((byte) 0);
                    put((byte) 0);
                }
            }
            position(iPosition);
            return this;
        }
        throw new BufferOverflowException();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, long j7) {
        autoExpand(i7, 1);
        buf().put(i7, (byte) (j7 & BYTE_MASK));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedInt(int i7, long j7) {
        autoExpand(i7, 4);
        buf().putInt(i7, (int) (j7 & INT_MASK));
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public final IoBuffer putUnsignedShort(int i7, long j7) {
        autoExpand(i7, 2);
        buf().putShort(i7, (short) j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getString(int i7, CharsetDecoder charsetDecoder) throws CharacterCodingException {
        CoderResult coderResultFlush;
        checkFieldSize(i7);
        if (i7 == 0 || !hasRemaining()) {
            return "";
        }
        boolean zStartsWith = charsetDecoder.charset().name().startsWith(C.UTF16_NAME);
        if (zStartsWith && (i7 & 1) != 0) {
            throw new IllegalArgumentException("fieldSize is not even.");
        }
        int iPosition = position();
        int iLimit = limit();
        int i8 = i7 + iPosition;
        if (iLimit >= i8) {
            if (!zStartsWith) {
                int i9 = iPosition;
                while (i9 < i8 && get(i9) != 0) {
                    i9++;
                }
                if (i9 == i8) {
                    limit(i8);
                } else {
                    limit(i9);
                }
            } else {
                int i10 = iPosition;
                while (i10 < i8 && (get(i10) != 0 || get(i10 + 1) != 0)) {
                    i10 += 2;
                }
                if (i10 == i8) {
                    limit(i8);
                } else {
                    limit(i10);
                }
            }
            if (!hasRemaining()) {
                limit(iLimit);
                position(i8);
                return "";
            }
            charsetDecoder.reset();
            int iRemaining = ((int) (remaining() * charsetDecoder.averageCharsPerByte())) + 1;
            CharBuffer charBufferAllocate = CharBuffer.allocate(iRemaining);
            while (true) {
                if (hasRemaining()) {
                    coderResultFlush = charsetDecoder.decode(buf(), charBufferAllocate, true);
                } else {
                    coderResultFlush = charsetDecoder.flush(charBufferAllocate);
                }
                if (coderResultFlush.isUnderflow()) {
                    limit(iLimit);
                    position(i8);
                    return charBufferAllocate.flip().toString();
                }
                if (coderResultFlush.isOverflow()) {
                    CharBuffer charBufferAllocate2 = CharBuffer.allocate(charBufferAllocate.capacity() + iRemaining);
                    charBufferAllocate.flip();
                    charBufferAllocate2.put(charBufferAllocate);
                    charBufferAllocate = charBufferAllocate2;
                } else if (coderResultFlush.isError()) {
                    limit(iLimit);
                    position(iPosition);
                    coderResultFlush.throwException();
                }
            }
        } else {
            throw new BufferUnderflowException();
        }
    }
}
