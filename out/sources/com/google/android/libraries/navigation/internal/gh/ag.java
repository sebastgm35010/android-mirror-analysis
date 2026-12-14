package com.google.android.libraries.navigation.internal.gh;

import android.content.Context;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.aj;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24876a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ar f24877b = ar.b();

    public static int a(ByteBuffer byteBuffer) {
        return (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8);
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [com.google.android.libraries.navigation.internal.adh.cy, java.lang.Object] */
    public static cy b(ByteBuffer byteBuffer, dg dgVar) throws IOException {
        byte[] bArrB;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("RequestUtil.readResponse");
        try {
            ar arVar = f24877b;
            int i7 = byteBuffer.getInt();
            if (i7 < 0) {
                int iAbs = Math.abs(i7);
                byte[] bArr = new byte[iAbs];
                byteBuffer.get(bArr);
                int i8 = iAbs < 4 ? 0 : ((bArr[iAbs - 1] & 255) << 24) + ((bArr[iAbs - 2] & 255) << 16) + ((bArr[iAbs - 3] & 255) << 8) + (bArr[iAbs - 4] & 255);
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr, 0, iAbs), Math.min(Math.max(i8, iAbs) + 10, 8192));
                    try {
                        if (i8 <= 10000000) {
                            bArrB = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int i10 = gZIPInputStream.read(bArrB, i9, i8 - i9);
                                if (i10 == -1) {
                                    break;
                                }
                                i9 += i10;
                            }
                            if (i9 < i8) {
                                bArrB = Arrays.copyOf(bArrB, i9);
                            } else {
                                int i11 = gZIPInputStream.read();
                                if (i11 != -1) {
                                    byte[][] bArr2 = {bArrB, new byte[]{(byte) i11}, com.google.android.libraries.navigation.internal.yq.k.b(gZIPInputStream)};
                                    int length = 0;
                                    for (int i12 = 0; i12 < 3; i12++) {
                                        length += bArr2[i12].length;
                                    }
                                    bArrB = new byte[length];
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < 3; i14++) {
                                        byte[] bArr3 = bArr2[i14];
                                        int length2 = bArr3.length;
                                        System.arraycopy(bArr3, 0, bArrB, i13, length2);
                                        i13 += length2;
                                    }
                                }
                            }
                        } else {
                            bArrB = com.google.android.libraries.navigation.internal.yq.k.b(gZIPInputStream);
                        }
                        gZIPInputStream.close();
                    } catch (Throwable th) {
                        try {
                            gZIPInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e7) {
                    throw new RuntimeException(e7);
                }
            } else {
                byte[] bArr4 = new byte[i7];
                byteBuffer.get(bArr4);
                bArrB = bArr4;
            }
            ?? I = dgVar.i(bArrB, arVar);
            if (dVarB != null) {
                Trace.endSection();
            }
            return I;
        } catch (Throwable th3) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public static String c(Context context, com.google.android.libraries.navigation.internal.hy.b bVar) {
        String strB = com.google.android.libraries.navigation.internal.ia.a.b(bVar);
        return context.getPackageName() + ',' + com.google.android.libraries.navigation.internal.ia.a.a(context) + ',' + bVar.a().toString() + ',' + strB + ',' + com.google.android.libraries.navigation.internal.hp.b.b();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:3:0x0011, B:5:0x001f, B:7:0x002c, B:9:0x0035, B:20:0x0053, B:18:0x004c, B:17:0x0049, B:19:0x004d, B:6:0x0029, B:14:0x0044), top: B:31:0x0011, inners: #1, #2 }] */
    public static void d(cy cyVar, final aj ajVar, DataOutputStream dataOutputStream, r rVar) throws IOException {
        rVar.c(dataOutputStream.size());
        com.google.android.libraries.navigation.internal.nk.d dVarA = com.google.android.libraries.navigation.internal.nk.e.a(new com.google.android.libraries.navigation.internal.nk.c() { // from class: com.google.android.libraries.navigation.internal.gh.af
            @Override // com.google.android.libraries.navigation.internal.nk.c
            public final com.google.android.libraries.navigation.internal.wo.b a() {
                return com.google.android.libraries.navigation.internal.wo.b.f("writeRequest ", ajVar);
            }
        });
        try {
            dataOutputStream.writeShort(ajVar.iV);
            byte[] bArrM = cyVar.m();
            int length = bArrM.length;
            if (length > 250) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArrM);
                    gZIPOutputStream.close();
                    if (byteArrayOutputStream.size() < length) {
                        dataOutputStream.writeInt(-byteArrayOutputStream.size());
                        byteArrayOutputStream.writeTo(dataOutputStream);
                    } else {
                        dataOutputStream.writeInt(length);
                        dataOutputStream.write(bArrM);
                    }
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                dataOutputStream.writeInt(length);
                dataOutputStream.write(bArrM);
            }
            k kVar = k.MESSAGELITE_COMPRESSED;
            if (dVarA != null) {
                Trace.endSection();
            }
            rVar.a(dataOutputStream.size(), kVar.f24918f);
        } catch (Throwable th3) {
            if (dVarA != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }
}
