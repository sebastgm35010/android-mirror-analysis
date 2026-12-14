package kotlin.reflect.jvm.internal.impl.protobuf;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
class b extends ByteString {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected final byte[] f51572f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f51573g0 = 0;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.b$b, reason: collision with other inner class name */
    private class C0236b implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f51574b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f51575f0;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51574b < this.f51575f0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            try {
                byte[] bArr = b.this.f51572f0;
                int i7 = this.f51574b;
                this.f51574b = i7 + 1;
                return bArr[i7];
            } catch (ArrayIndexOutOfBoundsException e7) {
                throw new NoSuchElementException(e7.getMessage());
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private C0236b() {
            this.f51574b = 0;
            this.f51575f0 = b.this.size();
        }
    }

    b(byte[] bArr) {
        this.f51572f0 = bArr;
    }

    static int T(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            i7 = (i7 * 31) + bArr[i10];
        }
        return i7;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public ByteString.ByteIterator iterator() {
        return new C0236b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public CodedInputStream C() {
        return CodedInputStream.h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int E(int i7, int i8, int i9) {
        return T(i7, this.f51572f0, S() + i8, i9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int F(int i7, int i8, int i9) {
        int iS = S() + i8;
        return e.g(i7, this.f51572f0, iS, i9 + iS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int G() {
        return this.f51573g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public String M(String str) {
        return new String(this.f51572f0, S(), size(), str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    void P(OutputStream outputStream, int i7, int i8) throws IOException {
        outputStream.write(this.f51572f0, S() + i7, i8);
    }

    public byte Q(int i7) {
        return this.f51572f0[i7];
    }

    boolean R(b bVar, int i7, int i8) {
        if (i8 > bVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i8);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i7 + i8 > bVar.size()) {
            int size2 = bVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i7);
            sb2.append(SearchAddress.SEPARATOR);
            sb2.append(i8);
            sb2.append(SearchAddress.SEPARATOR);
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f51572f0;
        byte[] bArr2 = bVar.f51572f0;
        int iS = S() + i8;
        int iS2 = S();
        int iS3 = bVar.S() + i7;
        while (iS2 < iS) {
            if (bArr[iS2] != bArr2[iS3]) {
                return false;
            }
            iS2++;
            iS3++;
        }
        return true;
    }

    protected int S() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof b) {
            return R((b) obj, 0, size());
        }
        if (obj instanceof c) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
        sb.append("Has a new type of ByteString been created? Found ");
        sb.append(strValueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public int hashCode() {
        int iE = this.f51573g0;
        if (iE == 0) {
            int size = size();
            iE = E(size, 0, size);
            if (iE == 0) {
                iE = 1;
            }
            this.f51573g0 = iE;
        }
        return iE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected void k(byte[] bArr, int i7, int i8, int i9) {
        System.arraycopy(this.f51572f0, i7, bArr, i8, i9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int n() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected boolean o() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public boolean p() {
        int iS = S();
        return e.f(this.f51572f0, iS, size() + iS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f51572f0.length;
    }
}
