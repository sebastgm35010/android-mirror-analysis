package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class Ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f44231a = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pa f44232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte f44233c;

    private Ua(int i7) {
        this.f44232b = Pa.a((i7 >> 3) & 3);
        this.f44233c = (byte) (i7 & 7);
    }

    static Ua a(int i7, int i8) {
        Ua uaC = c(i7, i8);
        return uaC != null ? uaC : c(i7 ^ 21522, i8 ^ 21522);
    }

    static int b(int i7, int i8) {
        return Integer.bitCount(i7 ^ i8);
    }

    private static Ua c(int i7, int i8) {
        int iB;
        int i9 = Integer.MAX_VALUE;
        int i10 = 0;
        for (int[] iArr : f44231a) {
            int i11 = iArr[0];
            if (i11 == i7 || i11 == i8) {
                return new Ua(iArr[1]);
            }
            int iB2 = b(i7, i11);
            if (iB2 < i9) {
                i10 = iArr[1];
                i9 = iB2;
            }
            if (i7 != i8 && (iB = b(i8, i11)) < i9) {
                i10 = iArr[1];
                i9 = iB;
            }
        }
        if (i9 <= 3) {
            return new Ua(i10);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Ua)) {
            return false;
        }
        Ua ua = (Ua) obj;
        return this.f44232b == ua.f44232b && this.f44233c == ua.f44233c;
    }

    public int hashCode() {
        return (this.f44232b.ordinal() << 3) | this.f44233c;
    }

    Pa b() {
        return this.f44232b;
    }

    byte a() {
        return this.f44233c;
    }
}
