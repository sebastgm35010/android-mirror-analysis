package org.apache.mina.core.buffer;

import java.io.InputStream;
import java.io.OutputStream;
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
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class IoBuffer implements Comparable<IoBuffer> {
    private static IoBufferAllocator allocator = new SimpleBufferAllocator();
    private static boolean useDirectBuffer = false;

    protected IoBuffer() {
    }

    public static IoBuffer allocate(int i7) {
        return allocate(i7, useDirectBuffer);
    }

    public static IoBufferAllocator getAllocator() {
        return allocator;
    }

    public static boolean isUseDirectBuffer() {
        return useDirectBuffer;
    }

    protected static int normalizeCapacity(int i7) {
        if (i7 < 0) {
            return Integer.MAX_VALUE;
        }
        int iHighestOneBit = Integer.highestOneBit(i7);
        int i8 = iHighestOneBit << (iHighestOneBit < i7 ? 1 : 0);
        if (i8 < 0) {
            return Integer.MAX_VALUE;
        }
        return i8;
    }

    public static void setAllocator(IoBufferAllocator ioBufferAllocator) {
        if (ioBufferAllocator == null) {
            throw new IllegalArgumentException("allocator");
        }
        IoBufferAllocator ioBufferAllocator2 = allocator;
        allocator = ioBufferAllocator;
        if (ioBufferAllocator2 != null) {
            ioBufferAllocator2.dispose();
        }
    }

    public static void setUseDirectBuffer(boolean z6) {
        useDirectBuffer = z6;
    }

    public static IoBuffer wrap(ByteBuffer byteBuffer) {
        return allocator.wrap(byteBuffer);
    }

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract CharBuffer asCharBuffer();

    public abstract DoubleBuffer asDoubleBuffer();

    public abstract FloatBuffer asFloatBuffer();

    public abstract InputStream asInputStream();

    public abstract IntBuffer asIntBuffer();

    public abstract LongBuffer asLongBuffer();

    public abstract OutputStream asOutputStream();

    public abstract IoBuffer asReadOnlyBuffer();

    public abstract ShortBuffer asShortBuffer();

    public abstract ByteBuffer buf();

    public abstract int capacity();

    public abstract IoBuffer capacity(int i7);

    public abstract IoBuffer clear();

    public abstract IoBuffer compact();

    public abstract IoBuffer duplicate();

    public abstract IoBuffer expand(int i7);

    public abstract IoBuffer expand(int i7, int i8);

    public abstract IoBuffer fill(byte b7, int i7);

    public abstract IoBuffer fill(int i7);

    public abstract IoBuffer fillAndReset(byte b7, int i7);

    public abstract IoBuffer fillAndReset(int i7);

    public abstract IoBuffer flip();

    public abstract void free();

    public abstract byte get();

    public abstract byte get(int i7);

    public abstract IoBuffer get(byte[] bArr);

    public abstract IoBuffer get(byte[] bArr, int i7, int i8);

    public abstract char getChar();

    public abstract char getChar(int i7);

    public abstract double getDouble();

    public abstract double getDouble(int i7);

    public abstract <E extends Enum<E>> E getEnum(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> E getEnum(Class<E> cls);

    public abstract <E extends Enum<E>> E getEnumInt(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> E getEnumInt(Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSet(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSet(Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSetInt(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSetInt(Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSetLong(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSetLong(Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSetShort(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> EnumSet<E> getEnumSetShort(Class<E> cls);

    public abstract <E extends Enum<E>> E getEnumShort(int i7, Class<E> cls);

    public abstract <E extends Enum<E>> E getEnumShort(Class<E> cls);

    public abstract float getFloat();

    public abstract float getFloat(int i7);

    public abstract String getHexDump();

    public abstract String getHexDump(int i7);

    public abstract int getInt();

    public abstract int getInt(int i7);

    public abstract long getLong();

    public abstract long getLong(int i7);

    public abstract int getMediumInt();

    public abstract int getMediumInt(int i7);

    public abstract Object getObject() throws ClassNotFoundException;

    public abstract Object getObject(ClassLoader classLoader) throws ClassNotFoundException;

    public abstract String getPrefixedString(int i7, CharsetDecoder charsetDecoder) throws CharacterCodingException;

    public abstract String getPrefixedString(CharsetDecoder charsetDecoder) throws CharacterCodingException;

    public abstract short getShort();

    public abstract short getShort(int i7);

    public abstract IoBuffer getSlice(int i7);

    public abstract IoBuffer getSlice(int i7, int i8);

    public abstract String getString(int i7, CharsetDecoder charsetDecoder) throws CharacterCodingException;

    public abstract String getString(CharsetDecoder charsetDecoder) throws CharacterCodingException;

    public abstract short getUnsigned();

    public abstract short getUnsigned(int i7);

    public abstract long getUnsignedInt();

    public abstract long getUnsignedInt(int i7);

    public abstract int getUnsignedMediumInt();

    public abstract int getUnsignedMediumInt(int i7);

    public abstract int getUnsignedShort();

    public abstract int getUnsignedShort(int i7);

    public abstract boolean hasArray();

    public abstract boolean hasRemaining();

    public abstract int indexOf(byte b7);

    public abstract boolean isAutoExpand();

    public abstract boolean isAutoShrink();

    public abstract boolean isDerived();

    public abstract boolean isDirect();

    public abstract boolean isReadOnly();

    public abstract int limit();

    public abstract IoBuffer limit(int i7);

    public abstract IoBuffer mark();

    public abstract int markValue();

    public abstract int minimumCapacity();

    public abstract IoBuffer minimumCapacity(int i7);

    public abstract ByteOrder order();

    public abstract IoBuffer order(ByteOrder byteOrder);

    public abstract int position();

    public abstract IoBuffer position(int i7);

    public abstract boolean prefixedDataAvailable(int i7);

    public abstract boolean prefixedDataAvailable(int i7, int i8);

    public abstract IoBuffer put(byte b7);

    public abstract IoBuffer put(int i7, byte b7);

    public abstract IoBuffer put(ByteBuffer byteBuffer);

    public abstract IoBuffer put(IoBuffer ioBuffer);

    public abstract IoBuffer put(byte[] bArr);

    public abstract IoBuffer put(byte[] bArr, int i7, int i8);

    public abstract IoBuffer putChar(char c7);

    public abstract IoBuffer putChar(int i7, char c7);

    public abstract IoBuffer putDouble(double d7);

    public abstract IoBuffer putDouble(int i7, double d7);

    public abstract IoBuffer putEnum(int i7, Enum<?> r6);

    public abstract IoBuffer putEnum(Enum<?> r6);

    public abstract IoBuffer putEnumInt(int i7, Enum<?> r6);

    public abstract IoBuffer putEnumInt(Enum<?> r6);

    public abstract <E extends Enum<E>> IoBuffer putEnumSet(int i7, Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSet(Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSetInt(int i7, Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSetInt(Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSetLong(int i7, Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSetLong(Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSetShort(int i7, Set<E> set);

    public abstract <E extends Enum<E>> IoBuffer putEnumSetShort(Set<E> set);

    public abstract IoBuffer putEnumShort(int i7, Enum<?> r6);

    public abstract IoBuffer putEnumShort(Enum<?> r6);

    public abstract IoBuffer putFloat(float f7);

    public abstract IoBuffer putFloat(int i7, float f7);

    public abstract IoBuffer putInt(int i7);

    public abstract IoBuffer putInt(int i7, int i8);

    public abstract IoBuffer putLong(int i7, long j7);

    public abstract IoBuffer putLong(long j7);

    public abstract IoBuffer putMediumInt(int i7);

    public abstract IoBuffer putMediumInt(int i7, int i8);

    public abstract IoBuffer putObject(Object obj);

    public abstract IoBuffer putPrefixedString(CharSequence charSequence, int i7, int i8, byte b7, CharsetEncoder charsetEncoder) throws CharacterCodingException;

    public abstract IoBuffer putPrefixedString(CharSequence charSequence, int i7, int i8, CharsetEncoder charsetEncoder) throws CharacterCodingException;

    public abstract IoBuffer putPrefixedString(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) throws CharacterCodingException;

    public abstract IoBuffer putPrefixedString(CharSequence charSequence, CharsetEncoder charsetEncoder) throws CharacterCodingException;

    public abstract IoBuffer putShort(int i7, short s6);

    public abstract IoBuffer putShort(short s6);

    public abstract IoBuffer putString(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) throws CharacterCodingException;

    public abstract IoBuffer putString(CharSequence charSequence, CharsetEncoder charsetEncoder) throws CharacterCodingException;

    public abstract IoBuffer putUnsigned(byte b7);

    public abstract IoBuffer putUnsigned(int i7);

    public abstract IoBuffer putUnsigned(int i7, byte b7);

    public abstract IoBuffer putUnsigned(int i7, int i8);

    public abstract IoBuffer putUnsigned(int i7, long j7);

    public abstract IoBuffer putUnsigned(int i7, short s6);

    public abstract IoBuffer putUnsigned(long j7);

    public abstract IoBuffer putUnsigned(short s6);

    public abstract IoBuffer putUnsignedInt(byte b7);

    public abstract IoBuffer putUnsignedInt(int i7);

    public abstract IoBuffer putUnsignedInt(int i7, byte b7);

    public abstract IoBuffer putUnsignedInt(int i7, int i8);

    public abstract IoBuffer putUnsignedInt(int i7, long j7);

    public abstract IoBuffer putUnsignedInt(int i7, short s6);

    public abstract IoBuffer putUnsignedInt(long j7);

    public abstract IoBuffer putUnsignedInt(short s6);

    public abstract IoBuffer putUnsignedShort(byte b7);

    public abstract IoBuffer putUnsignedShort(int i7);

    public abstract IoBuffer putUnsignedShort(int i7, byte b7);

    public abstract IoBuffer putUnsignedShort(int i7, int i8);

    public abstract IoBuffer putUnsignedShort(int i7, long j7);

    public abstract IoBuffer putUnsignedShort(int i7, short s6);

    public abstract IoBuffer putUnsignedShort(long j7);

    public abstract IoBuffer putUnsignedShort(short s6);

    public abstract int remaining();

    public abstract IoBuffer reset();

    public abstract IoBuffer rewind();

    public abstract IoBuffer setAutoExpand(boolean z6);

    public abstract IoBuffer setAutoShrink(boolean z6);

    public abstract IoBuffer shrink();

    public abstract IoBuffer skip(int i7);

    public abstract IoBuffer slice();

    public abstract IoBuffer sweep();

    public abstract IoBuffer sweep(byte b7);

    public static IoBuffer allocate(int i7, boolean z6) {
        if (i7 >= 0) {
            return allocator.allocate(i7, z6);
        }
        throw new IllegalArgumentException("capacity: " + i7);
    }

    public static IoBuffer wrap(byte[] bArr) {
        return wrap(ByteBuffer.wrap(bArr));
    }

    public static IoBuffer wrap(byte[] bArr, int i7, int i8) {
        return wrap(ByteBuffer.wrap(bArr, i7, i8));
    }
}
