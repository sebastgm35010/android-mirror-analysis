package com.google.android.libraries.navigation.internal.sy;

import android.speech.tts.TextToSpeech;
import com.google.android.libraries.navigation.internal.ro.el;
import com.google.android.libraries.navigation.internal.ro.ep;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.ya.ao;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.sz.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f36253d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sy.d");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rp.n f36254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sz.b f36255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36256c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.rp.o f36257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ab f36258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f36259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sl.c f36260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.a f36261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f36262j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f36263k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ep f36264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final eu f36265m;

    public d(x xVar, ep epVar, com.google.android.libraries.navigation.internal.rp.n nVar, ab abVar, com.google.android.libraries.navigation.internal.sl.c cVar, com.google.android.libraries.navigation.internal.dd.a aVar, eu euVar) {
        this.f36259g = xVar;
        this.f36264l = epVar;
        this.f36258f = abVar;
        this.f36254a = nVar;
        this.f36260h = cVar;
        this.f36261i = aVar;
        this.f36265m = euVar;
    }

    static String b(r rVar) {
        return String.valueOf(rVar.hashCode());
    }

    @Override // com.google.android.libraries.navigation.internal.sz.d
    public final synchronized File a(r rVar) {
        Map map = this.f36262j;
        String strB = b(rVar);
        if (!map.containsKey(strB) || this.f36262j.get(strB) == null || !((Boolean) ((ao) this.f36262j.get(strB)).f39445b).booleanValue()) {
            return null;
        }
        return (File) ((ao) this.f36262j.get(strB)).f39444a;
    }

    @Override // com.google.android.libraries.navigation.internal.sz.d
    public final void c() {
        com.google.android.libraries.navigation.internal.sz.b bVar;
        TextToSpeech textToSpeech;
        synchronized (this) {
            bVar = this.f36255b;
            if (bVar == null) {
                bVar = null;
            }
            this.f36255b = null;
        }
        if (bVar != null) {
            f(bVar.f36365a);
        }
        com.google.android.libraries.navigation.internal.rp.o oVar = this.f36257e;
        if (oVar != null && (textToSpeech = ((el) oVar).f34552g) != null) {
            textToSpeech.stop();
        }
        synchronized (this) {
            this.f36262j.clear();
            this.f36263k.clear();
        }
    }

    final void d(String str) {
        File file;
        r rVar;
        synchronized (this) {
            try {
                file = null;
                if (this.f36262j.containsKey(str) && this.f36262j.get(str) != null) {
                    file = (File) ((ao) this.f36262j.get(str)).f39444a;
                }
                rVar = (r) this.f36263k.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (file != null) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[44];
                    if (fileInputStream.read(bArr) == 44) {
                        if (bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70 && bArr[8] == 87 && bArr[9] == 65 && bArr[10] == 86 && bArr[11] == 69) {
                            int i7 = ((bArr[41] & 255) << 8) | (bArr[40] & 255) | ((bArr[42] & 255) << 16) | ((bArr[43] & 255) << 24);
                            if (i7 > 0 && i7 + 44 == file.length()) {
                                byte[] bArr2 = new byte[65536];
                                if (fileInputStream.read(bArr2) == Math.min(i7, 65536) && !Arrays.equals(bArr2, x.f36331a)) {
                                }
                            }
                            fileInputStream.close();
                        }
                        fileInputStream.close();
                        if (rVar != null) {
                            synchronized (this) {
                                this.f36262j.put(str, new ao(file, Boolean.TRUE));
                                this.f36260h.l(rVar.b());
                            }
                            ep epVar = this.f36264l;
                            if (epVar != null) {
                                epVar.a(rVar, true);
                                return;
                            }
                            return;
                        }
                    } else {
                        fileInputStream.close();
                    }
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException unused) {
            }
        }
        e(str);
    }

    final void e(String str) {
        r rVar;
        synchronized (this) {
            this.f36262j.remove(str);
            rVar = (r) this.f36263k.remove(str);
        }
        ep epVar = this.f36264l;
        if (epVar == null || rVar == null) {
            return;
        }
        epVar.a(rVar, false);
    }

    public final void f(r rVar) {
        ep epVar = this.f36264l;
        if (epVar != null) {
            epVar.a(rVar, false);
        }
    }

    final void g(int i7) {
        com.google.android.libraries.navigation.internal.sz.b bVar;
        if (i7 == 0) {
            synchronized (this) {
                try {
                    if (this.f36257e == null) {
                        com.google.android.libraries.navigation.internal.rp.o oVarA = this.f36254a.a();
                        this.f36257e = oVarA;
                        if (oVarA != null) {
                            c cVar = new c(this);
                            TextToSpeech textToSpeech = ((el) oVarA).f34552g;
                            if (textToSpeech != null) {
                                if (textToSpeech.setOnUtteranceProgressListener(cVar) != 0) {
                                }
                            }
                        }
                        return;
                    }
                    synchronized (this) {
                        try {
                            this.f36256c = true;
                            bVar = this.f36255b;
                            if (bVar != null) {
                                this.f36255b = null;
                            } else {
                                bVar = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (bVar != null) {
                        h(bVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0371  */
    /* JADX WARN: Code duplicated, block: B:124:0x0396 A[LOOP:2: B:122:0x0390->B:124:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:129:0x03b3 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fd, code lost:
    
        if (r2 == false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(com.google.android.libraries.navigation.internal.sz.b r13) {
        /*
            Method dump skipped, instruction units count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.sy.d.h(com.google.android.libraries.navigation.internal.sz.b):void");
    }
}
