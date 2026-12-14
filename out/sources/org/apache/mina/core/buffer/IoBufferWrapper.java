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
public class IoBufferWrapper extends IoBuffer {
    private final IoBuffer buf;

    protected IoBufferWrapper(IoBuffer ioBuffer) {
        if (ioBuffer == null) {
            throw new IllegalArgumentException("buf");
        }
        this.buf = ioBuffer;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public byte[] array() {
        return this.buf.array();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int arrayOffset() {
        return this.buf.arrayOffset();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public CharBuffer asCharBuffer() {
        return this.buf.asCharBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public DoubleBuffer asDoubleBuffer() {
        return this.buf.asDoubleBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public FloatBuffer asFloatBuffer() {
        return this.buf.asFloatBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public InputStream asInputStream() {
        return this.buf.asInputStream();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IntBuffer asIntBuffer() {
        return this.buf.asIntBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public LongBuffer asLongBuffer() {
        return this.buf.asLongBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public OutputStream asOutputStream() {
        return this.buf.asOutputStream();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer asReadOnlyBuffer() {
        return this.buf.asReadOnlyBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public ShortBuffer asShortBuffer() {
        return this.buf.asShortBuffer();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public ByteBuffer buf() {
        return this.buf.buf();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int capacity() {
        return this.buf.capacity();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer clear() {
        this.buf.clear();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer compact() {
        this.buf.compact();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer duplicate() {
        return this.buf.duplicate();
    }

    public boolean equals(Object obj) {
        return this.buf.equals(obj);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer expand(int i7, int i8) {
        this.buf.expand(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fill(byte b7, int i7) {
        this.buf.fill(b7, i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fillAndReset(byte b7, int i7) {
        this.buf.fillAndReset(b7, i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer flip() {
        this.buf.flip();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public void free() {
        this.buf.free();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public byte get() {
        return this.buf.get();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public char getChar() {
        return this.buf.getChar();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public double getDouble() {
        return this.buf.getDouble();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnum(Class<E> cls) {
        return (E) this.buf.getEnum(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumInt(Class<E> cls) {
        return (E) this.buf.getEnumInt(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSet(Class<E> cls) {
        return this.buf.getEnumSet(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetInt(Class<E> cls) {
        return this.buf.getEnumSetInt(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetLong(Class<E> cls) {
        return this.buf.getEnumSetLong(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetShort(Class<E> cls) {
        return this.buf.getEnumSetShort(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumShort(Class<E> cls) {
        return (E) this.buf.getEnumShort(cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public float getFloat() {
        return this.buf.getFloat();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getHexDump() {
        return this.buf.getHexDump();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getInt() {
        return this.buf.getInt();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public long getLong() {
        return this.buf.getLong();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getMediumInt() {
        return this.buf.getMediumInt();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public Object getObject() throws ClassNotFoundException {
        return this.buf.getObject();
    }

    public IoBuffer getParentBuffer() {
        return this.buf;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getPrefixedString(CharsetDecoder charsetDecoder) throws CharacterCodingException {
        return this.buf.getPrefixedString(charsetDecoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public short getShort() {
        return this.buf.getShort();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer getSlice(int i7, int i8) {
        return this.buf.getSlice(i7, i8);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getString(int i7, CharsetDecoder charsetDecoder) throws CharacterCodingException {
        return this.buf.getString(i7, charsetDecoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public short getUnsigned() {
        return this.buf.getUnsigned();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public long getUnsignedInt() {
        return this.buf.getUnsignedInt();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedMediumInt() {
        return this.buf.getUnsignedMediumInt();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedShort() {
        return this.buf.getUnsignedShort();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean hasArray() {
        return this.buf.hasArray();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean hasRemaining() {
        return this.buf.hasRemaining();
    }

    public int hashCode() {
        return this.buf.hashCode();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int indexOf(byte b7) {
        return this.buf.indexOf(b7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean isAutoExpand() {
        return this.buf.isAutoExpand();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean isAutoShrink() {
        return this.buf.isAutoShrink();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean isDerived() {
        return this.buf.isDerived();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean isDirect() {
        return this.buf.isDirect();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean isReadOnly() {
        return this.buf.isReadOnly();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int limit() {
        return this.buf.limit();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer mark() {
        this.buf.mark();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int markValue() {
        return this.buf.markValue();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int minimumCapacity() {
        return this.buf.minimumCapacity();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public ByteOrder order() {
        return this.buf.order();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int position() {
        return this.buf.position();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean prefixedDataAvailable(int i7) {
        return this.buf.prefixedDataAvailable(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(byte b7) {
        this.buf.put(b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putChar(char c7) {
        this.buf.putChar(c7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putDouble(double d7) {
        this.buf.putDouble(d7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnum(Enum<?> r6) {
        this.buf.putEnum(r6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumInt(Enum<?> r6) {
        this.buf.putEnumInt(r6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSet(Set<E> set) {
        this.buf.putEnumSet(set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetInt(Set<E> set) {
        this.buf.putEnumSetInt(set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetLong(Set<E> set) {
        this.buf.putEnumSetLong(set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetShort(Set<E> set) {
        this.buf.putEnumSetShort(set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumShort(Enum<?> r6) {
        this.buf.putEnumShort(r6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putFloat(float f7) {
        this.buf.putFloat(f7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putInt(int i7) {
        this.buf.putInt(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putLong(long j7) {
        this.buf.putLong(j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putMediumInt(int i7) {
        this.buf.putMediumInt(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putObject(Object obj) {
        this.buf.putObject(obj);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        this.buf.putPrefixedString(charSequence, charsetEncoder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putShort(short s6) {
        this.buf.putShort(s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putString(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        this.buf.putString(charSequence, i7, charsetEncoder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(byte b7) {
        this.buf.putUnsigned(b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(byte b7) {
        this.buf.putUnsignedInt(b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(byte b7) {
        this.buf.putUnsignedShort(b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int remaining() {
        return this.buf.remaining();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer reset() {
        this.buf.reset();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer rewind() {
        this.buf.rewind();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer setAutoExpand(boolean z6) {
        this.buf.setAutoExpand(z6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer setAutoShrink(boolean z6) {
        this.buf.setAutoShrink(z6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer shrink() {
        this.buf.shrink();
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer skip(int i7) {
        this.buf.skip(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer slice() {
        return this.buf.slice();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer sweep() {
        this.buf.sweep();
        return this;
    }

    public String toString() {
        return this.buf.toString();
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer capacity(int i7) {
        this.buf.capacity(i7);
        return this;
    }

    @Override // java.lang.Comparable
    public int compareTo(IoBuffer ioBuffer) {
        return this.buf.compareTo(ioBuffer);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer expand(int i7) {
        this.buf.expand(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fill(int i7) {
        this.buf.fill(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer fillAndReset(int i7) {
        this.buf.fillAndReset(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public byte get(int i7) {
        return this.buf.get(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public char getChar(int i7) {
        return this.buf.getChar(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public double getDouble(int i7) {
        return this.buf.getDouble(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnum(int i7, Class<E> cls) {
        return (E) this.buf.getEnum(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumInt(int i7, Class<E> cls) {
        return (E) this.buf.getEnumInt(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSet(int i7, Class<E> cls) {
        return this.buf.getEnumSet(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetInt(int i7, Class<E> cls) {
        return this.buf.getEnumSetInt(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetLong(int i7, Class<E> cls) {
        return this.buf.getEnumSetLong(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> EnumSet<E> getEnumSetShort(int i7, Class<E> cls) {
        return this.buf.getEnumSetShort(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> E getEnumShort(int i7, Class<E> cls) {
        return (E) this.buf.getEnumShort(i7, cls);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public float getFloat(int i7) {
        return this.buf.getFloat(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getHexDump(int i7) {
        return this.buf.getHexDump(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getInt(int i7) {
        return this.buf.getInt(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public long getLong(int i7) {
        return this.buf.getLong(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getMediumInt(int i7) {
        return this.buf.getMediumInt(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public Object getObject(ClassLoader classLoader) throws ClassNotFoundException {
        return this.buf.getObject(classLoader);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getPrefixedString(int i7, CharsetDecoder charsetDecoder) throws CharacterCodingException {
        return this.buf.getPrefixedString(i7, charsetDecoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public short getShort(int i7) {
        return this.buf.getShort(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer getSlice(int i7) {
        return this.buf.getSlice(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public String getString(CharsetDecoder charsetDecoder) throws CharacterCodingException {
        return this.buf.getString(charsetDecoder);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public short getUnsigned(int i7) {
        return this.buf.getUnsigned(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public long getUnsignedInt(int i7) {
        return this.buf.getUnsignedInt(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedMediumInt(int i7) {
        return this.buf.getUnsignedMediumInt(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public int getUnsignedShort(int i7) {
        return this.buf.getUnsignedShort(i7);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer limit(int i7) {
        this.buf.limit(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer minimumCapacity(int i7) {
        this.buf.minimumCapacity(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer order(ByteOrder byteOrder) {
        this.buf.order(byteOrder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer position(int i7) {
        this.buf.position(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public boolean prefixedDataAvailable(int i7, int i8) {
        return this.buf.prefixedDataAvailable(i7, i8);
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(int i7, byte b7) {
        this.buf.put(i7, b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putChar(int i7, char c7) {
        this.buf.putChar(i7, c7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putDouble(int i7, double d7) {
        this.buf.putDouble(i7, d7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnum(int i7, Enum<?> r6) {
        this.buf.putEnum(i7, r6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumInt(int i7, Enum<?> r6) {
        this.buf.putEnumInt(i7, r6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSet(int i7, Set<E> set) {
        this.buf.putEnumSet(i7, set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetInt(int i7, Set<E> set) {
        this.buf.putEnumSetInt(i7, set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetLong(int i7, Set<E> set) {
        this.buf.putEnumSetLong(i7, set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public <E extends Enum<E>> IoBuffer putEnumSetShort(int i7, Set<E> set) {
        this.buf.putEnumSetShort(i7, set);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putEnumShort(int i7, Enum<?> r6) {
        this.buf.putEnumShort(i7, r6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putFloat(int i7, float f7) {
        this.buf.putFloat(i7, f7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putInt(int i7, int i8) {
        this.buf.putInt(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putLong(int i7, long j7) {
        this.buf.putLong(i7, j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putMediumInt(int i7, int i8) {
        this.buf.putMediumInt(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        this.buf.putPrefixedString(charSequence, i7, charsetEncoder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putShort(int i7, short s6) {
        this.buf.putShort(i7, s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putString(CharSequence charSequence, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        this.buf.putString(charSequence, charsetEncoder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, byte b7) {
        this.buf.putUnsigned(i7, b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(int i7, byte b7) {
        this.buf.putUnsignedInt(i7, b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(int i7, byte b7) {
        this.buf.putUnsignedShort(i7, b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer sweep(byte b7) {
        this.buf.sweep(b7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer get(byte[] bArr, int i7, int i8) {
        this.buf.get(bArr, i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(IoBuffer ioBuffer) {
        this.buf.put(ioBuffer);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, int i7, int i8, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        this.buf.putPrefixedString(charSequence, i7, i8, charsetEncoder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(short s6) {
        this.buf.putUnsigned(s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(short s6) {
        this.buf.putUnsignedInt(s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(short s6) {
        this.buf.putUnsignedShort(s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer get(byte[] bArr) {
        this.buf.get(bArr);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(ByteBuffer byteBuffer) {
        this.buf.put(byteBuffer);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putPrefixedString(CharSequence charSequence, int i7, int i8, byte b7, CharsetEncoder charsetEncoder) throws CharacterCodingException {
        this.buf.putPrefixedString(charSequence, i7, i8, b7, charsetEncoder);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, short s6) {
        this.buf.putUnsigned(i7, s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(int i7, short s6) {
        this.buf.putUnsignedInt(i7, s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(int i7, short s6) {
        this.buf.putUnsignedShort(i7, s6);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(byte[] bArr, int i7, int i8) {
        this.buf.put(bArr, i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7) {
        this.buf.putUnsigned(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(int i7) {
        this.buf.putUnsignedInt(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(int i7) {
        this.buf.putUnsignedShort(i7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer put(byte[] bArr) {
        this.buf.put(bArr);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, int i8) {
        this.buf.putUnsigned(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(int i7, int i8) {
        this.buf.putUnsignedInt(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(int i7, int i8) {
        this.buf.putUnsignedShort(i7, i8);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(long j7) {
        this.buf.putUnsigned(j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(long j7) {
        this.buf.putUnsignedInt(j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(long j7) {
        this.buf.putUnsignedShort(j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsigned(int i7, long j7) {
        this.buf.putUnsigned(i7, j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedInt(int i7, long j7) {
        this.buf.putUnsignedInt(i7, j7);
        return this;
    }

    @Override // org.apache.mina.core.buffer.IoBuffer
    public IoBuffer putUnsignedShort(int i7, long j7) {
        this.buf.putUnsignedShort(i7, j7);
        return this;
    }
}
