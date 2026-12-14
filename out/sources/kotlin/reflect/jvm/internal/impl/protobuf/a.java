package kotlin.reflect.jvm.internal.impl.protobuf;

import com.mapbox.search.result.SearchAddress;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
class a extends kotlin.reflect.jvm.internal.impl.protobuf.b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f51567h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f51568i0;

    private class b implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f51569b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f51570f0;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51569b < this.f51570f0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            int i7 = this.f51569b;
            if (i7 >= this.f51570f0) {
                throw new NoSuchElementException();
            }
            byte[] bArr = a.this.f51572f0;
            this.f51569b = i7 + 1;
            return bArr[i7];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int iS = a.this.S();
            this.f51569b = iS;
            this.f51570f0 = iS + a.this.size();
        }
    }

    a(byte[] bArr, int i7, int i8) {
        super(bArr);
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(29);
            sb.append("Offset too small: ");
            sb.append(i7);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i8 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Length too small: ");
            sb2.append(i7);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (((long) i7) + ((long) i8) <= bArr.length) {
            this.f51567h0 = i7;
            this.f51568i0 = i8;
            return;
        }
        StringBuilder sb3 = new StringBuilder(48);
        sb3.append("Offset+Length too large: ");
        sb3.append(i7);
        sb3.append("+");
        sb3.append(i8);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.b, kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: B */
    public ByteString.ByteIterator iterator() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.b
    public byte Q(int i7) {
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("Index too small: ");
            sb.append(i7);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        if (i7 < size()) {
            return this.f51572f0[this.f51567h0 + i7];
        }
        int size = size();
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("Index too large: ");
        sb2.append(i7);
        sb2.append(SearchAddress.SEPARATOR);
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.b
    protected int S() {
        return this.f51567h0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.b, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected void k(byte[] bArr, int i7, int i8, int i9) {
        System.arraycopy(this.f51572f0, S() + i7, bArr, i8, i9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.b, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f51568i0;
    }
}
