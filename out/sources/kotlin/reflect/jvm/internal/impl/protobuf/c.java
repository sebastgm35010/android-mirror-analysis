package kotlin.reflect.jvm.internal.impl.protobuf;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: loaded from: classes7.dex */
class c extends ByteString {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int[] f51577l0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f51578f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ByteString f51579g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ByteString f51580h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f51581i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f51582j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f51583k0;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack f51584a;

        private b() {
            this.f51584a = new Stack();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ByteString b(ByteString byteString, ByteString byteString2) {
            c(byteString);
            c(byteString2);
            ByteString cVar = (ByteString) this.f51584a.pop();
            while (!this.f51584a.isEmpty()) {
                cVar = new c((ByteString) this.f51584a.pop(), cVar);
            }
            return cVar;
        }

        private void c(ByteString byteString) {
            if (byteString.o()) {
                e(byteString);
                return;
            }
            if (byteString instanceof c) {
                c cVar = (c) byteString;
                c(cVar.f51579g0);
                c(cVar.f51580h0);
            } else {
                String strValueOf = String.valueOf(byteString.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }

        private int d(int i7) {
            int iBinarySearch = Arrays.binarySearch(c.f51577l0, i7);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(ByteString byteString) {
            int iD = d(byteString.size());
            int i7 = c.f51577l0[iD + 1];
            if (this.f51584a.isEmpty() || ((ByteString) this.f51584a.peek()).size() >= i7) {
                this.f51584a.push(byteString);
                return;
            }
            int i8 = c.f51577l0[iD];
            ByteString cVar = (ByteString) this.f51584a.pop();
            while (true) {
                if (this.f51584a.isEmpty() || ((ByteString) this.f51584a.peek()).size() >= i8) {
                    break;
                } else {
                    cVar = new c((ByteString) this.f51584a.pop(), cVar);
                }
            }
            c cVar2 = new c(cVar, byteString);
            while (!this.f51584a.isEmpty()) {
                if (((ByteString) this.f51584a.peek()).size() >= c.f51577l0[d(cVar2.size()) + 1]) {
                    break;
                } else {
                    cVar2 = new c((ByteString) this.f51584a.pop(), cVar2);
                }
            }
            this.f51584a.push(cVar2);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c$c, reason: collision with other inner class name */
    private static class C0237c implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Stack f51585b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private kotlin.reflect.jvm.internal.impl.protobuf.b f51586f0;

        private kotlin.reflect.jvm.internal.impl.protobuf.b a(ByteString byteString) {
            while (byteString instanceof c) {
                c cVar = (c) byteString;
                this.f51585b.push(cVar);
                byteString = cVar.f51579g0;
            }
            return (kotlin.reflect.jvm.internal.impl.protobuf.b) byteString;
        }

        private kotlin.reflect.jvm.internal.impl.protobuf.b f() {
            while (!this.f51585b.isEmpty()) {
                kotlin.reflect.jvm.internal.impl.protobuf.b bVarA = a(((c) this.f51585b.pop()).f51580h0);
                if (!bVarA.isEmpty()) {
                    return bVarA;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public kotlin.reflect.jvm.internal.impl.protobuf.b next() {
            kotlin.reflect.jvm.internal.impl.protobuf.b bVar = this.f51586f0;
            if (bVar == null) {
                throw new NoSuchElementException();
            }
            this.f51586f0 = f();
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51586f0 != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private C0237c(ByteString byteString) {
            this.f51585b = new Stack();
            this.f51586f0 = a(byteString);
        }
    }

    private class d implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0237c f51587b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private ByteString.ByteIterator f51588f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f51589g0;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51589g0 > 0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            if (!this.f51588f0.hasNext()) {
                this.f51588f0 = this.f51587b.next().iterator();
            }
            this.f51589g0--;
            return this.f51588f0.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            C0237c c0237c = new C0237c(c.this);
            this.f51587b = c0237c;
            this.f51588f0 = c0237c.next().iterator();
            this.f51589g0 = c.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        int i8 = 1;
        while (i7 > 0) {
            arrayList.add(Integer.valueOf(i7));
            int i9 = i8 + i7;
            i8 = i7;
            i7 = i9;
        }
        arrayList.add(Integer.MAX_VALUE);
        f51577l0 = new int[arrayList.size()];
        int i10 = 0;
        while (true) {
            int[] iArr = f51577l0;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = ((Integer) arrayList.get(i10)).intValue();
            i10++;
        }
    }

    static ByteString T(ByteString byteString, ByteString byteString2) {
        c cVar = byteString instanceof c ? (c) byteString : null;
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() != 0) {
            int size = byteString.size() + byteString2.size();
            if (size < 128) {
                return U(byteString, byteString2);
            }
            if (cVar != null && cVar.f51580h0.size() + byteString2.size() < 128) {
                byteString2 = new c(cVar.f51579g0, U(cVar.f51580h0, byteString2));
            } else {
                if (cVar == null || cVar.f51579g0.n() <= cVar.f51580h0.n() || cVar.n() <= byteString2.n()) {
                    return size >= f51577l0[Math.max(byteString.n(), byteString2.n()) + 1] ? new c(byteString, byteString2) : new b().b(byteString, byteString2);
                }
                byteString2 = new c(cVar.f51579g0, new c(cVar.f51580h0, byteString2));
            }
        }
        return byteString2;
    }

    private static kotlin.reflect.jvm.internal.impl.protobuf.b U(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.i(bArr, 0, 0, size);
        byteString2.i(bArr, 0, size, size2);
        return new kotlin.reflect.jvm.internal.impl.protobuf.b(bArr);
    }

    private boolean V(ByteString byteString) {
        C0237c c0237c = new C0237c(this);
        kotlin.reflect.jvm.internal.impl.protobuf.b bVar = (kotlin.reflect.jvm.internal.impl.protobuf.b) c0237c.next();
        C0237c c0237c2 = new C0237c(byteString);
        kotlin.reflect.jvm.internal.impl.protobuf.b bVar2 = (kotlin.reflect.jvm.internal.impl.protobuf.b) c0237c2.next();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int size = bVar.size() - i7;
            int size2 = bVar2.size() - i8;
            int iMin = Math.min(size, size2);
            if (!(i7 == 0 ? bVar.R(bVar2, i8, iMin) : bVar2.R(bVar, i7, iMin))) {
                return false;
            }
            i9 += iMin;
            int i10 = this.f51578f0;
            if (i9 >= i10) {
                if (i9 == i10) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                bVar = (kotlin.reflect.jvm.internal.impl.protobuf.b) c0237c.next();
                i7 = 0;
            } else {
                i7 += iMin;
            }
            if (iMin == size2) {
                bVar2 = (kotlin.reflect.jvm.internal.impl.protobuf.b) c0237c2.next();
                i8 = 0;
            } else {
                i8 += iMin;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: B */
    public ByteString.ByteIterator iterator() {
        return new d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public CodedInputStream C() {
        return CodedInputStream.g(new e());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int E(int i7, int i8, int i9) {
        int i10 = i8 + i9;
        int i11 = this.f51581i0;
        if (i10 <= i11) {
            return this.f51579g0.E(i7, i8, i9);
        }
        if (i8 >= i11) {
            return this.f51580h0.E(i7, i8 - i11, i9);
        }
        int i12 = i11 - i8;
        return this.f51580h0.E(this.f51579g0.E(i7, i8, i12), 0, i9 - i12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int F(int i7, int i8, int i9) {
        int i10 = i8 + i9;
        int i11 = this.f51581i0;
        if (i10 <= i11) {
            return this.f51579g0.F(i7, i8, i9);
        }
        if (i8 >= i11) {
            return this.f51580h0.F(i7, i8 - i11, i9);
        }
        int i12 = i11 - i8;
        return this.f51580h0.F(this.f51579g0.F(i7, i8, i12), 0, i9 - i12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int G() {
        return this.f51583k0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public String M(String str) {
        return new String(L(), str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    void P(OutputStream outputStream, int i7, int i8) {
        int i9 = i7 + i8;
        int i10 = this.f51581i0;
        if (i9 <= i10) {
            this.f51579g0.P(outputStream, i7, i8);
        } else {
            if (i7 >= i10) {
                this.f51580h0.P(outputStream, i7 - i10, i8);
                return;
            }
            int i11 = i10 - i7;
            this.f51579g0.P(outputStream, i7, i11);
            this.f51580h0.P(outputStream, 0, i8 - i11);
        }
    }

    public boolean equals(Object obj) {
        int iG;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.f51578f0 != byteString.size()) {
            return false;
        }
        if (this.f51578f0 == 0) {
            return true;
        }
        if (this.f51583k0 == 0 || (iG = byteString.G()) == 0 || this.f51583k0 == iG) {
            return V(byteString);
        }
        return false;
    }

    public int hashCode() {
        int iE = this.f51583k0;
        if (iE == 0) {
            int i7 = this.f51578f0;
            iE = E(i7, 0, i7);
            if (iE == 0) {
                iE = 1;
            }
            this.f51583k0 = iE;
        }
        return iE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected void k(byte[] bArr, int i7, int i8, int i9) {
        int i10 = i7 + i9;
        int i11 = this.f51581i0;
        if (i10 <= i11) {
            this.f51579g0.k(bArr, i7, i8, i9);
        } else {
            if (i7 >= i11) {
                this.f51580h0.k(bArr, i7 - i11, i8, i9);
                return;
            }
            int i12 = i11 - i7;
            this.f51579g0.k(bArr, i7, i8, i12);
            this.f51580h0.k(bArr, 0, i8 + i12, i9 - i12);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int n() {
        return this.f51582j0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected boolean o() {
        return this.f51578f0 >= f51577l0[this.f51582j0];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public boolean p() {
        int iF = this.f51579g0.F(0, 0, this.f51581i0);
        ByteString byteString = this.f51580h0;
        return byteString.F(iF, 0, byteString.size()) == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f51578f0;
    }

    private c(ByteString byteString, ByteString byteString2) {
        this.f51583k0 = 0;
        this.f51579g0 = byteString;
        this.f51580h0 = byteString2;
        int size = byteString.size();
        this.f51581i0 = size;
        this.f51578f0 = size + byteString2.size();
        this.f51582j0 = Math.max(byteString.n(), byteString2.n()) + 1;
    }

    private class e extends InputStream implements InputStreamRetargetInterface {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C0237c f51591b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private kotlin.reflect.jvm.internal.impl.protobuf.b f51592f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51593g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51594h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51595i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f51596j0;

        public e() {
            k();
        }

        private void d() {
            if (this.f51592f0 != null) {
                int i7 = this.f51594h0;
                int i8 = this.f51593g0;
                if (i7 == i8) {
                    this.f51595i0 += i8;
                    this.f51594h0 = 0;
                    if (!this.f51591b.hasNext()) {
                        this.f51592f0 = null;
                        this.f51593g0 = 0;
                    } else {
                        kotlin.reflect.jvm.internal.impl.protobuf.b next = this.f51591b.next();
                        this.f51592f0 = next;
                        this.f51593g0 = next.size();
                    }
                }
            }
        }

        private void k() {
            C0237c c0237c = new C0237c(c.this);
            this.f51591b = c0237c;
            kotlin.reflect.jvm.internal.impl.protobuf.b next = c0237c.next();
            this.f51592f0 = next;
            this.f51593g0 = next.size();
            this.f51594h0 = 0;
            this.f51595i0 = 0;
        }

        private int l(byte[] bArr, int i7, int i8) {
            int i9 = i8;
            while (i9 > 0) {
                d();
                if (this.f51592f0 == null) {
                    if (i9 != i8) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.f51593g0 - this.f51594h0, i9);
                if (bArr != null) {
                    this.f51592f0.i(bArr, this.f51594h0, i7, iMin);
                    i7 += iMin;
                }
                this.f51594h0 += iMin;
                i9 -= iMin;
            }
            return i8 - i9;
        }

        @Override // java.io.InputStream
        public int available() {
            return c.this.size() - (this.f51595i0 + this.f51594h0);
        }

        @Override // java.io.InputStream
        public void mark(int i7) {
            this.f51596j0 = this.f51595i0 + this.f51594h0;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i7, int i8) {
            bArr.getClass();
            if (i7 < 0 || i8 < 0 || i8 > bArr.length - i7) {
                throw new IndexOutOfBoundsException();
            }
            return l(bArr, i7, i8);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            k();
            l(null, 0, this.f51596j0);
        }

        @Override // java.io.InputStream
        public long skip(long j7) {
            if (j7 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j7 > 2147483647L) {
                j7 = 2147483647L;
            }
            return l(null, 0, (int) j7);
        }

        @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        @Override // java.io.InputStream
        public int read() {
            d();
            kotlin.reflect.jvm.internal.impl.protobuf.b bVar = this.f51592f0;
            if (bVar == null) {
                return -1;
            }
            int i7 = this.f51594h0;
            this.f51594h0 = i7 + 1;
            return bVar.Q(i7) & 255;
        }
    }
}
