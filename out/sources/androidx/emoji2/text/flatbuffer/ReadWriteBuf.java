package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
interface ReadWriteBuf extends ReadBuf {
    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    int limit();

    void put(byte b7);

    void put(byte[] bArr, int i7, int i8);

    void putBoolean(boolean z6);

    void putDouble(double d7);

    void putFloat(float f7);

    void putInt(int i7);

    void putLong(long j7);

    void putShort(short s6);

    boolean requestCapacity(int i7);

    void set(int i7, byte b7);

    void set(int i7, byte[] bArr, int i8, int i9);

    void setBoolean(int i7, boolean z6);

    void setDouble(int i7, double d7);

    void setFloat(int i7, float f7);

    void setInt(int i7, int i8);

    void setLong(int i7, long j7);

    void setShort(int i7, short s6);

    int writePosition();
}
