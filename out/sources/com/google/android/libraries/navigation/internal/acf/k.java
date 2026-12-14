package com.google.android.libraries.navigation.internal.acf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Charset f12529r = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected static final byte[] f12530s = new byte[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte[] f12531t = f12530s;

    public static int j(byte[] bArr, i iVar) {
        int i7 = iVar.f12525a;
        iVar.f12525a = i7 + 1;
        return bArr[i7] & 255;
    }

    public static int k(byte[] bArr, i iVar) {
        int i7 = iVar.f12525a;
        iVar.f12525a = i7 + 4;
        return (bArr[i7] & 255) | ((bArr[i7 + 3] & 255) << 24) | ((bArr[i7 + 2] & 255) << 16) | ((bArr[i7 + 1] & 255) << 8);
    }

    public static int l(byte[] bArr, i iVar) {
        int iJ = j(bArr, iVar);
        if (iJ < 128) {
            return iJ;
        }
        int iJ2 = j(bArr, iVar);
        int i7 = (iJ & 127) | ((iJ2 & 127) << 7);
        if (iJ2 < 128) {
            return i7;
        }
        int iJ3 = j(bArr, iVar);
        int i8 = i7 | ((iJ3 & 127) << 14);
        if (iJ3 < 128) {
            return i8;
        }
        int iJ4 = j(bArr, iVar);
        int i9 = i8 | ((iJ4 & 127) << 21);
        if (iJ4 < 128) {
            return i9;
        }
        int iJ5 = j(bArr, iVar);
        int i10 = i9 | ((iJ5 & 127) << 28);
        if (iJ5 >= 128) {
            while (iJ5 >= 128) {
                iJ5 = j(bArr, iVar);
            }
        }
        return i10;
    }

    public static long m(byte[] bArr, i iVar) {
        int i7 = iVar.f12525a;
        iVar.f12525a = i7 + 8;
        return (((long) bArr[i7]) & 255) | ((bArr[i7 + 7] & 255) << 56) | ((bArr[i7 + 6] & 255) << 48) | ((bArr[i7 + 5] & 255) << 40) | ((bArr[i7 + 4] & 255) << 32) | ((bArr[i7 + 3] & 255) << 24) | ((bArr[i7 + 2] & 255) << 16) | ((bArr[i7 + 1] & 255) << 8);
    }

    public static long n(byte[] bArr, i iVar) {
        long j7 = j(bArr, iVar);
        if (j7 < 128) {
            return j7;
        }
        long j8 = j7 & 127;
        int i7 = 7;
        while (true) {
            long j9 = j(bArr, iVar);
            j8 |= (j9 & 127) << i7;
            if (j9 < 128) {
                return j8;
            }
            i7 += 7;
        }
    }

    public void b() {
        this.f12531t = f12530s;
    }

    protected void c(int i7, int i8, int i9) {
        throw null;
    }

    protected boolean h(int i7) {
        return false;
    }

    protected boolean i(int i7) {
        return false;
    }

    public final void o(byte[] bArr, int i7) throws IndexOutOfBoundsException {
        int i8;
        if (this.f12531t == bArr) {
            return;
        }
        b();
        this.f12531t = bArr;
        i iVar = new i(0);
        int i9 = 0;
        int i10 = 0;
        int iL = 0;
        while (true) {
            i8 = iVar.f12525a;
            if (i8 >= i7) {
                break;
            }
            int iL2 = l(bArr, iVar);
            i10 = iL2 & 7;
            i9 = iL2 >> 3;
            if (i10 == 0) {
                if (h(i9)) {
                    n(bArr, iVar);
                    i(i9);
                } else {
                    l(bArr, iVar);
                    q(i9);
                }
                iL = 0;
            } else if (i10 == 1) {
                m(bArr, iVar);
                i(i9);
                iL = 8;
            } else if (i10 == 2) {
                iL = l(bArr, iVar);
                c(i9, iVar.f12525a, iL);
                iVar.f12525a += iL;
            } else if (i10 == 5) {
                k(bArr, iVar);
                iL = 4;
            }
        }
        if (i8 <= i7) {
            return;
        }
        throw new IndexOutOfBoundsException("Proto parsing overran buffer (ended at " + i8 + ", past " + i7 + ", last tag was " + i9 + " of type " + i10 + " with length " + iL + ")");
    }

    public final long p(int i7, int i8) {
        i iVar = new i(i7);
        while (iVar.f12525a < i7 + i8) {
            int iL = l(this.f12531t, iVar);
            int i9 = iL & 7;
            int i10 = iL >> 3;
            if (i9 == 0) {
                long jN = n(this.f12531t, iVar);
                if (i10 == 1) {
                    return jN;
                }
            } else if (i9 != 1) {
                if (i9 == 2) {
                    iVar.f12525a += l(this.f12531t, iVar);
                } else if (i9 != 5) {
                    continue;
                } else {
                    if (i10 == 1) {
                        return k(this.f12531t, iVar);
                    }
                    iVar.f12525a += 4;
                }
            } else {
                if (i10 == 1) {
                    return m(this.f12531t, iVar);
                }
                iVar.f12525a += 8;
            }
        }
        return -1L;
    }

    protected boolean q(int i7) {
        return false;
    }
}
