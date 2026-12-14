package com.google.android.libraries.navigation.internal.ku;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.libraries.navigation.internal.kz.au;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.security.MessageDigest;
import java.util.concurrent.Callable;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile au f27887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Context f27888f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final q f27883a = new k(o.d("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final q f27884b = new l(o.d("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final q f27885c = new m(o.d("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final q f27886d = new n(o.d("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f27889g = new Object();

    static aa a(String str, o oVar, boolean z6, boolean z7) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return b(str, oVar, z6, z7);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static aa b(final String str, final o oVar, final boolean z6, boolean z7) {
        try {
            d();
            ba.j(f27888f);
            try {
                return f27887e.f(new x(str, oVar, z6, z7), new com.google.android.libraries.navigation.internal.lg.n(f27888f.getPackageManager())) ? aa.f27846a : new z(new Callable() { // from class: com.google.android.libraries.navigation.internal.ku.j
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        au auVar = s.f27887e;
                        String str2 = str;
                        boolean z8 = z6;
                        o oVar2 = oVar;
                        Object[] objArr = new Object[5];
                        objArr[0] = (z8 || !s.b(str2, oVar2, true, false).f27847b) ? "not allowed" : "debug cert rejected";
                        objArr[1] = str2;
                        MessageDigest messageDigestA = com.google.android.libraries.navigation.internal.ld.a.a();
                        ba.j(messageDigestA);
                        byte[] bArrDigest = messageDigestA.digest(oVar2.e());
                        char[] cArr = com.google.android.libraries.navigation.internal.ld.g.f28266a;
                        int length = bArrDigest.length;
                        char[] cArr2 = new char[length + length];
                        int i7 = 0;
                        for (byte b7 : bArrDigest) {
                            int i8 = i7 + 1;
                            char[] cArr3 = com.google.android.libraries.navigation.internal.ld.g.f28266a;
                            cArr2[i7] = cArr3[(b7 & 255) >>> 4];
                            i7 += 2;
                            cArr2[i8] = cArr3[b7 & 15];
                        }
                        objArr[2] = new String(cArr2);
                        objArr[3] = Boolean.valueOf(z8);
                        objArr[4] = 243125000 + FileUtils.FILE_EXTENSION_SEPARATOR + false;
                        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", objArr);
                    }
                });
            } catch (RemoteException e7) {
                return aa.c("module call", e7);
            }
        } catch (com.google.android.libraries.navigation.internal.lh.j e8) {
            return aa.c("module init: ".concat(String.valueOf(e8.getMessage())), e8);
        }
    }

    static synchronized void c(Context context) {
        if (f27888f != null || context == null) {
            return;
        }
        f27888f = context.getApplicationContext();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:87:0x0119
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void d() throws com.google.android.libraries.navigation.internal.lh.j {
        /*
            Method dump skipped, instruction units count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.ku.s.d():void");
    }
}
