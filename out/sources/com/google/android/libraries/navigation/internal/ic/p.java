package com.google.android.libraries.navigation.internal.ic;

import android.content.Context;
import androidx.core.util.AtomicFile;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f26178b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f26179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f26180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f26181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f26182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private File f26183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dg f26184h;

    public p(dg dgVar, Context context, m mVar, String str) {
        this.f26179c = context;
        this.f26180d = mVar;
        this.f26177a = str;
        this.f26184h = dgVar;
    }

    public static File b(Context context, m mVar) {
        return mVar == m.CACHE_FILE ? context.getCacheDir() : context.getFilesDir();
    }

    private static long d(byte[] bArr) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ProtoFileHelper.bytesToChecksum");
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.put(bArr, 0, 8);
            byteBufferAllocate.flip();
            long j7 = byteBufferAllocate.getLong();
            if (dVarB != null) {
                Trace.endSection();
            }
            return j7;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private final File e() {
        if (this.f26183g == null) {
            ar.q(this.f26179c);
            ar.q(this.f26180d);
            this.f26183g = new File(b(this.f26179c, this.f26180d), String.valueOf(this.f26177a).concat(".adler32"));
        }
        return this.f26183g;
    }

    private final File f() {
        if (this.f26182f == null) {
            ar.q(this.f26179c);
            ar.q(this.f26180d);
            Context context = this.f26179c;
            m mVar = this.f26180d;
            this.f26182f = new File(b(context, mVar), this.f26177a);
        }
        return this.f26182f;
    }

    private final File g() {
        if (this.f26181e == null) {
            ar.q(this.f26179c);
            ar.q(this.f26180d);
            this.f26181e = new File(b(this.f26179c, this.f26180d), String.valueOf(this.f26177a).concat(".cs"));
        }
        return this.f26181e;
    }

    private final synchronized boolean h(cy cyVar, int i7) throws IOException {
        FileOutputStream fileOutputStream;
        if (i7 != this.f26178b.get()) {
            return false;
        }
        AtomicFile atomicFile = null;
        FileOutputStream fileOutputStreamStartWrite = null;
        try {
            byte[] bArrM = cyVar.m();
            Adler32 adler32 = new Adler32();
            adler32.update(bArrM, 0, bArrM.length);
            AtomicFile atomicFile2 = new AtomicFile(g());
            try {
                fileOutputStreamStartWrite = atomicFile2.startWrite();
                long value = adler32.getValue();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.putLong(0, value);
                byteBufferAllocate.flip();
                fileOutputStreamStartWrite.write(byteBufferAllocate.array());
                fileOutputStreamStartWrite.write(bArrM);
                atomicFile2.finishWrite(fileOutputStreamStartWrite);
                j(f());
                j(e());
                return true;
            } catch (IOException | SecurityException e7) {
                e = e7;
                fileOutputStream = fileOutputStreamStartWrite;
                atomicFile = atomicFile2;
                if (atomicFile != null && fileOutputStream != null) {
                    atomicFile.failWrite(fileOutputStream);
                }
                throw e;
            }
        } catch (IOException | SecurityException e8) {
            e = e8;
            fileOutputStream = null;
        }
    }

    private static byte[] i(File file) throws IOException {
        return new AtomicFile(file).readFully();
    }

    private static void j(File file) {
        if (file.exists()) {
            new AtomicFile(file).delete();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[Catch: all -> 0x007d, PHI: r2
  0x0078: PHI (r2v28 com.google.android.libraries.navigation.internal.ic.o) = 
  (r2v6 com.google.android.libraries.navigation.internal.ic.o)
  (r2v11 com.google.android.libraries.navigation.internal.ic.o)
  (r2v33 com.google.android.libraries.navigation.internal.ic.o)
 binds: [B:88:0x0123, B:79:0x010a, B:32:0x0076] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x007d, blocks: (B:4:0x0007, B:33:0x0078, B:90:0x0127, B:92:0x012d, B:93:0x0134, B:94:0x0145, B:97:0x015b, B:110:0x0185, B:109:0x0182, B:106:0x017d, B:5:0x000d, B:7:0x001e, B:13:0x0035, B:26:0x0069, B:42:0x008a, B:41:0x0087, B:43:0x008b, B:45:0x0095, B:55:0x00bb, B:66:0x00ec, B:86:0x0118, B:85:0x0115, B:87:0x0119, B:38:0x0082, B:82:0x0110, B:8:0x0028, B:9:0x002c, B:11:0x002f, B:19:0x003e, B:21:0x0054, B:24:0x005e, B:29:0x006f, B:46:0x00a3, B:47:0x00a7, B:50:0x00ae, B:51:0x00b2, B:53:0x00b5, B:59:0x00c1, B:61:0x00d7, B:64:0x00e1, B:69:0x00f2, B:72:0x00f9, B:76:0x0103), top: B:138:0x0007, outer: #7, inners: #0, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x012d A[Catch: all -> 0x007d, TryCatch #11 {all -> 0x007d, blocks: (B:4:0x0007, B:33:0x0078, B:90:0x0127, B:92:0x012d, B:93:0x0134, B:94:0x0145, B:97:0x015b, B:110:0x0185, B:109:0x0182, B:106:0x017d, B:5:0x000d, B:7:0x001e, B:13:0x0035, B:26:0x0069, B:42:0x008a, B:41:0x0087, B:43:0x008b, B:45:0x0095, B:55:0x00bb, B:66:0x00ec, B:86:0x0118, B:85:0x0115, B:87:0x0119, B:38:0x0082, B:82:0x0110, B:8:0x0028, B:9:0x002c, B:11:0x002f, B:19:0x003e, B:21:0x0054, B:24:0x005e, B:29:0x006f, B:46:0x00a3, B:47:0x00a7, B:50:0x00ae, B:51:0x00b2, B:53:0x00b5, B:59:0x00c1, B:61:0x00d7, B:64:0x00e1, B:69:0x00f2, B:72:0x00f9, B:76:0x0103), top: B:138:0x0007, outer: #7, inners: #0, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0134 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #11 {all -> 0x007d, blocks: (B:4:0x0007, B:33:0x0078, B:90:0x0127, B:92:0x012d, B:93:0x0134, B:94:0x0145, B:97:0x015b, B:110:0x0185, B:109:0x0182, B:106:0x017d, B:5:0x000d, B:7:0x001e, B:13:0x0035, B:26:0x0069, B:42:0x008a, B:41:0x0087, B:43:0x008b, B:45:0x0095, B:55:0x00bb, B:66:0x00ec, B:86:0x0118, B:85:0x0115, B:87:0x0119, B:38:0x0082, B:82:0x0110, B:8:0x0028, B:9:0x002c, B:11:0x002f, B:19:0x003e, B:21:0x0054, B:24:0x005e, B:29:0x006f, B:46:0x00a3, B:47:0x00a7, B:50:0x00ae, B:51:0x00b2, B:53:0x00b5, B:59:0x00c1, B:61:0x00d7, B:64:0x00e1, B:69:0x00f2, B:72:0x00f9, B:76:0x0103), top: B:138:0x0007, outer: #7, inners: #0, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0173 A[Catch: all -> 0x0177, TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:99:0x0173, B:116:0x0190, B:115:0x018d, B:112:0x0188, B:4:0x0007, B:33:0x0078, B:90:0x0127, B:92:0x012d, B:93:0x0134, B:94:0x0145, B:97:0x015b, B:110:0x0185, B:109:0x0182), top: B:133:0x0001, inners: #3, #11 }] */
    public final synchronized o a() {
        o oVarB;
        ByteBuffer byteBuffer;
        o oVarB2;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ProtoFileHelper.loadSavedProtoFromFileInternal");
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("ProtoFileHelper.readBytesFromFile");
            try {
                if (g().exists()) {
                    File fileG = g();
                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("ProtoFileHelper.readBytesFromFileV2");
                    try {
                        try {
                            byte[] bArrI = i(fileG);
                            int length = bArrI.length;
                            if (length < 8) {
                                oVarB = o.b(4, null);
                                if (dVarB3 != null) {
                                    Trace.endSection();
                                }
                            } else {
                                long jD = d(bArrI);
                                Adler32 adler32 = new Adler32();
                                int i7 = length - 8;
                                adler32.update(bArrI, 8, i7);
                                if (adler32.getValue() != jD) {
                                    adler32.getValue();
                                    oVarB = o.b(4, null);
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                } else {
                                    o oVar = new o(ByteBuffer.wrap(bArrI, 8, i7), true, 1);
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                    oVarB = oVar;
                                }
                            }
                        } catch (IOException e7) {
                            oVarB = o.b(9, e7);
                            if (dVarB3 != null) {
                            }
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                            byteBuffer = (ByteBuffer) oVarB.f26174a;
                            if (byteBuffer == null) {
                                oVarB2 = o.b(oVarB.f26176c, null);
                            } else {
                                try {
                                    oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                                } catch (cc e8) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(639)).s("readProtoLiteFromFile failed: %s", this.f26177a);
                                    oVarB2 = o.b(6, e8);
                                }
                            }
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            return oVarB2;
                        }
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        byteBuffer = (ByteBuffer) oVarB.f26174a;
                        if (byteBuffer == null) {
                            oVarB2 = o.b(oVarB.f26176c, null);
                        } else {
                            oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                        }
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        if (dVarB3 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } else if (f().exists()) {
                    File fileF = f();
                    File fileE = e();
                    com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("ProtoFileHelper.readBytesFromFileV1");
                    try {
                        try {
                            byte[] bArrI2 = i(fileF);
                            if (fileE.exists()) {
                                try {
                                    byte[] bArrI3 = i(fileE);
                                    if (bArrI3.length != 8) {
                                        oVarB = o.b(5, null);
                                        if (dVarB4 != null) {
                                            Trace.endSection();
                                        }
                                    } else {
                                        long jD2 = d(bArrI3);
                                        Adler32 adler33 = new Adler32();
                                        adler33.update(bArrI2, 0, bArrI2.length);
                                        if (adler33.getValue() != jD2) {
                                            adler33.getValue();
                                            oVarB = o.b(4, null);
                                            if (dVarB4 != null) {
                                                Trace.endSection();
                                            }
                                        } else {
                                            o oVar2 = new o(ByteBuffer.wrap(bArrI2), true, 8);
                                            if (dVarB4 != null) {
                                                Trace.endSection();
                                            }
                                            oVarB = oVar2;
                                        }
                                    }
                                } catch (IOException e9) {
                                    oVarB = o.b(5, e9);
                                    if (dVarB4 != null) {
                                    }
                                    if (dVarB2 != null) {
                                        Trace.endSection();
                                    }
                                    byteBuffer = (ByteBuffer) oVarB.f26174a;
                                    if (byteBuffer == null) {
                                        oVarB2 = o.b(oVarB.f26176c, null);
                                    } else {
                                        oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                                    }
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    return oVarB2;
                                }
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                                byteBuffer = (ByteBuffer) oVarB.f26174a;
                                if (byteBuffer == null) {
                                    oVarB2 = o.b(oVarB.f26176c, null);
                                } else {
                                    oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                                }
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                            } else {
                                oVarB = o.b(10, null);
                                if (dVarB4 != null) {
                                    Trace.endSection();
                                }
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                                byteBuffer = (ByteBuffer) oVarB.f26174a;
                                if (byteBuffer == null) {
                                    oVarB2 = o.b(oVarB.f26176c, null);
                                } else {
                                    oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                                }
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                            }
                        } catch (IOException e10) {
                            oVarB = o.b(9, e10);
                            if (dVarB4 != null) {
                            }
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                            byteBuffer = (ByteBuffer) oVarB.f26174a;
                            if (byteBuffer == null) {
                                oVarB2 = o.b(oVarB.f26176c, null);
                            } else {
                                oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                            }
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            return oVarB2;
                        }
                    } catch (Throwable th3) {
                        if (dVarB4 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } else {
                    oVarB = o.b(7, new FileNotFoundException());
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    byteBuffer = (ByteBuffer) oVarB.f26174a;
                    if (byteBuffer == null) {
                        oVarB2 = o.b(oVarB.f26176c, null);
                    } else {
                        oVarB2 = new o(this.f26184h.j(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), com.google.android.libraries.navigation.internal.adh.ar.b()), oVarB.f26175b, oVarB.f26176c);
                    }
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                }
            } catch (Throwable th5) {
                if (dVarB2 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (Throwable th7) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                }
            }
            throw th7;
        }
        throw th;
        return oVarB2;
    }

    public final synchronized boolean c(cy cyVar, int i7) {
        if (i7 != this.f26178b.get()) {
            return false;
        }
        try {
            return h(cyVar, i7);
        } catch (IOException | SecurityException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 644)).p("writeProtoLiteToFile failed to write proto:");
            return false;
        }
    }
}
