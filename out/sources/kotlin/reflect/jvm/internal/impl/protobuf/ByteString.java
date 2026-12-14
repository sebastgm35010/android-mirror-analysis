package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ByteString implements Iterable<Byte> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f51489b = new b(new byte[0]);

    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    ByteString() {
    }

    public static Output D() {
        return new Output(128);
    }

    private static ByteString b(Iterator it, int i7) {
        if (i7 == 1) {
            return (ByteString) it.next();
        }
        int i8 = i7 >>> 1;
        return b(it, i8).c(b(it, i7 - i8));
    }

    public static ByteString d(Iterable iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add((ByteString) it.next());
            }
        }
        return arrayList.isEmpty() ? f51489b : b(arrayList.iterator(), arrayList.size());
    }

    public static ByteString e(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static ByteString g(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        return new b(bArr2);
    }

    public static ByteString h(String str) {
        try {
            return new b(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("UTF-8 not supported?", e7);
        }
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: B */
    public abstract ByteIterator iterator();

    public abstract CodedInputStream C();

    protected abstract int E(int i7, int i8, int i9);

    protected abstract int F(int i7, int i8, int i9);

    protected abstract int G();

    public byte[] L() {
        int size = size();
        if (size == 0) {
            return Internal.f51544a;
        }
        byte[] bArr = new byte[size];
        k(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String M(String str);

    public String N() {
        try {
            return M("UTF-8");
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("UTF-8 not supported?", e7);
        }
    }

    void O(OutputStream outputStream, int i7, int i8) {
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i7);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i8 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i8);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i9 = i7 + i8;
        if (i9 <= size()) {
            if (i8 > 0) {
                P(outputStream, i7, i8);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i9);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    abstract void P(OutputStream outputStream, int i7, int i8);

    public ByteString c(ByteString byteString) {
        int size = size();
        int size2 = byteString.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return c.T(this, byteString);
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("ByteString would be too long: ");
        sb.append(size);
        sb.append("+");
        sb.append(size2);
        throw new IllegalArgumentException(sb.toString());
    }

    public void i(byte[] bArr, int i7, int i8, int i9) {
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i7);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i8 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Target offset < 0: ");
            sb2.append(i8);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i9 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i9);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i10 = i7 + i9;
        if (i10 > size()) {
            StringBuilder sb4 = new StringBuilder(34);
            sb4.append("Source end offset < 0: ");
            sb4.append(i10);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i11 = i8 + i9;
        if (i11 <= bArr.length) {
            if (i9 > 0) {
                k(bArr, i7, i8, i9);
            }
        } else {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Target end offset < 0: ");
            sb5.append(i11);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    protected abstract void k(byte[] bArr, int i7, int i8, int i9);

    protected abstract int n();

    protected abstract boolean o();

    public abstract boolean p();

    public abstract int size();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public static final class Output extends OutputStream {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private static final byte[] f51490j0 = new byte[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f51491b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ArrayList f51492f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51493g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private byte[] f51494h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51495i0;

        Output(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f51491b = i7;
            this.f51492f0 = new ArrayList();
            this.f51494h0 = new byte[i7];
        }

        private byte[] a(byte[] bArr, int i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i7));
            return bArr2;
        }

        private void c(int i7) {
            this.f51492f0.add(new b(this.f51494h0));
            int length = this.f51493g0 + this.f51494h0.length;
            this.f51493g0 = length;
            this.f51494h0 = new byte[Math.max(this.f51491b, Math.max(i7, length >>> 1))];
            this.f51495i0 = 0;
        }

        private void d() {
            int i7 = this.f51495i0;
            byte[] bArr = this.f51494h0;
            if (i7 >= bArr.length) {
                this.f51492f0.add(new b(this.f51494h0));
                this.f51494h0 = f51490j0;
            } else if (i7 > 0) {
                this.f51492f0.add(new b(a(bArr, i7)));
            }
            this.f51493g0 += this.f51495i0;
            this.f51495i0 = 0;
        }

        public synchronized int k() {
            return this.f51493g0 + this.f51495i0;
        }

        public synchronized ByteString l() {
            d();
            return ByteString.d(this.f51492f0);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(k()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i7) {
            try {
                if (this.f51495i0 == this.f51494h0.length) {
                    c(1);
                }
                byte[] bArr = this.f51494h0;
                int i8 = this.f51495i0;
                this.f51495i0 = i8 + 1;
                bArr[i8] = (byte) i7;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i7, int i8) {
            try {
                byte[] bArr2 = this.f51494h0;
                int length = bArr2.length;
                int i9 = this.f51495i0;
                if (i8 <= length - i9) {
                    System.arraycopy(bArr, i7, bArr2, i9, i8);
                    this.f51495i0 += i8;
                } else {
                    int length2 = bArr2.length - i9;
                    System.arraycopy(bArr, i7, bArr2, i9, length2);
                    int i10 = i8 - length2;
                    c(i10);
                    System.arraycopy(bArr, i7 + length2, this.f51494h0, 0, i10);
                    this.f51495i0 = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
