package com.huawei.hms.scankit.aiscan.common;

import com.github.mjdev.libaums.fs.fat32.FatDirectoryEntry;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.huawei.hms.scankit.p.C0646w;
import com.huawei.hms.scankit.p._a;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f43758a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 8, 8, 9, 9, 9, 10, 10, 11, 11, 11, 12, 12, 13, 13, 14, 14, 15, 15, 16, 16, 17, 17, 18, 18, 19, 20, 20, 21, 21, 22, 22, 23, 24, 24, 25, 26, 26, 27, 28, 28, 29, 30, 30, 31, 32, 32, 33, 34, 35, 35, 36, 37, 38, 38, 39, 40, 41, 42, 42, 43, 44, 45, 46, 47, 48, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 81, 82, 83, 84, 85, 86, 87, 89, 90, 91, 92, 93, 95, 96, 97, 98, 100, 101, 102, 103, 105, 106, 107, 109, 110, 111, 113, 114, 115, 117, 118, 119, 121, 122, 123, 125, 126, 128, 129, 131, 132, 133, 135, 136, 138, 139, 141, 142, 144, 145, 147, 148, 150, 151, 153, 154, 156, 158, 159, 161, 162, 164, 166, 167, 169, 170, TsExtractor.TS_STREAM_TYPE_AC4, 174, 175, 177, 179, 180, 182, 184, 185, 187, PsExtractor.PRIVATE_STREAM_1, 191, PsExtractor.AUDIO_STREAM, 194, 196, 198, 199, 201, com.umeng.ccg.c.f46663n, 205, 207, 208, 210, FtpReply.REPLY_212_DIRECTORY_STATUS, FtpReply.REPLY_214_HELP_MESSAGE, 216, 217, 219, FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION, 223, 225, FtpReply.REPLY_227_ENTERING_PASSIVE_MODE, FatDirectoryEntry.ENTRY_DELETED, 231, 233, 234, 236, 238, PsExtractor.VIDEO_STREAM_MASK, 242, 244, 246, 248, 250, 252, 254};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0646w f43759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0646w f43760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0646w f43761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C0646w f43762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0646w f43763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C0646w f43764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C0646w f43765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0646w f43766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0646w f43767j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0646w f43768k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C0646w f43769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0646w f43770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0646w f43771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C0646w f43772o;

    public C0646w a(C0646w c0646w, float f7) {
        if (this.f43759b == null) {
            if (_a.f44290a) {
                this.f43759b = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43759b = k.a(c0646w, f7);
            }
        }
        return this.f43759b;
    }

    public C0646w b(C0646w c0646w, float f7) {
        if (this.f43760c == null) {
            if (_a.f44290a) {
                this.f43760c = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43760c = k.a(c0646w, f7);
            }
        }
        return this.f43760c;
    }

    public C0646w c(C0646w c0646w) throws C0546a {
        if (this.f43762e == null) {
            this.f43762e = a(c0646w);
        }
        return this.f43762e;
    }

    public C0646w d(C0646w c0646w) throws C0546a {
        if (this.f43763f == null) {
            this.f43763f = h(c0646w);
        }
        return this.f43763f;
    }

    public C0646w e(C0646w c0646w, float f7) {
        if (this.f43772o == null) {
            if (_a.f44290a) {
                this.f43772o = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43772o = k.a(c0646w, f7);
            }
        }
        return this.f43772o;
    }

    public C0646w f(C0646w c0646w, float f7) {
        if (this.f43769l == null) {
            if (_a.f44290a) {
                this.f43769l = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43769l = k.a(c0646w, f7);
            }
        }
        return this.f43769l;
    }

    public C0646w g(C0646w c0646w, float f7) {
        if (this.f43767j == null) {
            if (_a.f44290a) {
                this.f43767j = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43767j = k.a(c0646w, f7);
            }
        }
        return this.f43767j;
    }

    public C0646w h(C0646w c0646w, float f7) {
        if (this.f43765h == null) {
            if (_a.f44290a) {
                this.f43765h = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43765h = k.a(c0646w, f7);
            }
        }
        return this.f43765h;
    }

    public C0646w c(C0646w c0646w, float f7) {
        if (this.f43766i == null) {
            if (_a.f44290a) {
                this.f43766i = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43766i = k.a(c0646w, f7);
            }
        }
        return this.f43766i;
    }

    public C0646w d(C0646w c0646w, float f7) {
        if (this.f43764g == null) {
            if (_a.f44290a) {
                this.f43764g = k.a(_a.f44291b, c0646w, f7);
            } else {
                this.f43764g = k.a(c0646w, f7);
            }
        }
        return this.f43764g;
    }

    public static C0646w h(C0646w c0646w) throws C0546a {
        byte[] bArrB = c0646w.a().c().b();
        if (bArrB == null || bArrB.length <= 0) {
            return c0646w;
        }
        int length = bArrB.length;
        float[] fArr = new float[length];
        float f7 = 0.0f;
        float f8 = 255.0f;
        for (int i7 = 0; i7 < bArrB.length; i7++) {
            float f9 = (bArrB[i7] & 255) / 255.0f;
            fArr[i7] = f9;
            if (f9 < 0.5d) {
                fArr[i7] = 2.0f * f9 * f9;
            } else if (f9 > 0.5d) {
                fArr[i7] = ((f9 - 1.0f) * (-2.0f) * (f9 - 1.0f)) + 1.0f;
            }
            float f10 = fArr[i7];
            if (f10 > f7) {
                f7 = f10;
            }
            if (f10 < f8) {
                f8 = f10;
            }
        }
        float f11 = f7 - f8;
        if (Math.abs(f11) >= 0.001d) {
            byte[] bArr = new byte[bArrB.length];
            for (int i8 = 0; i8 < length; i8++) {
                bArr[i8] = (byte) (((int) (((fArr[i8] - f8) / f11) * 255.0f)) & 255);
            }
            return new C0646w(new com.huawei.hms.scankit.p.B(new r(bArr, c0646w.e(), c0646w.c(), 0, 0, c0646w.e(), c0646w.c(), false)));
        }
        throw C0546a.a();
    }

    public void a() {
        this.f43772o = null;
        this.f43765h = null;
        this.f43767j = null;
        this.f43768k = null;
        this.f43769l = null;
        this.f43770m = null;
        this.f43771n = null;
    }

    public C0646w b(C0646w c0646w) throws C0546a {
        if (this.f43761d == null) {
            this.f43761d = a(c0646w);
        }
        return this.f43761d;
    }

    public C0646w e(C0646w c0646w) throws C0546a {
        if (this.f43770m == null) {
            this.f43770m = a(c0646w);
        }
        return this.f43770m;
    }

    public C0646w f(C0646w c0646w) throws C0546a {
        if (this.f43771n == null) {
            this.f43771n = h(c0646w);
        }
        return this.f43771n;
    }

    public C0646w g(C0646w c0646w) throws C0546a {
        if (this.f43768k == null) {
            this.f43768k = h(c0646w);
        }
        return this.f43768k;
    }

    public static C0646w a(C0646w c0646w) throws C0546a {
        byte[] bArrB = c0646w.a().c().b();
        if (bArrB == null || bArrB.length <= 0) {
            return c0646w;
        }
        byte[] bArr = new byte[bArrB.length];
        for (int i7 = 0; i7 < bArrB.length; i7++) {
            bArr[i7] = (byte) (f43758a[bArrB[i7] & 255] & 255);
        }
        return new C0646w(new com.huawei.hms.scankit.p.B(new r(bArr, c0646w.e(), c0646w.c(), 0, 0, c0646w.e(), c0646w.c(), false)));
    }
}
