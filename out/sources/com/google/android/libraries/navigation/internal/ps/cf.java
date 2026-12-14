package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f32616a = {"data:", "http:", "https:"};

    public static String a(String str, boolean z6, int i7, com.google.android.libraries.navigation.internal.acf.b bVar) {
        if (!z6 || bVar == null) {
            return str;
        }
        String[] strArr = f32616a;
        for (int i8 = 0; i8 < 3; i8++) {
            if (str.startsWith(strArr[i8])) {
                return str;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (bVar.f12492b.e(0)) {
            if (bVar.f12504n == null) {
                if (bVar.f12492b.e(0)) {
                    bVar.f12504n = new String(bVar.f12531t, bVar.f12492b.b(0), bVar.f12492b.a(0), com.google.android.libraries.navigation.internal.acf.k.f12529r);
                } else {
                    bVar.f12504n = "";
                }
            }
            sb.append(bVar.f12504n);
        }
        com.google.android.libraries.navigation.internal.acf.f fVar = bVar.f12502l;
        if (i7 < fVar.f12524b) {
            synchronized (fVar) {
                try {
                    if (bVar.f12503m == null) {
                        bVar.f12503m = new com.google.android.libraries.navigation.internal.acf.j(bVar.f12531t, bVar.f12502l);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.google.android.libraries.navigation.internal.acf.j jVar = bVar.f12503m;
            String[] strArr2 = jVar.f12526a;
            if (strArr2[i7] == null) {
                strArr2[i7] = new String(jVar.f12527b, jVar.f12528c.b(i7), jVar.f12528c.a(i7), com.google.android.libraries.navigation.internal.acf.k.f12529r);
            }
            sb.append(jVar.f12526a[i7]);
        }
        sb.append(str);
        if (bVar.f12492b.e(1)) {
            if (bVar.f12505o == null) {
                if (bVar.f12492b.e(1)) {
                    bVar.f12505o = new String(bVar.f12531t, bVar.f12492b.b(1), bVar.f12492b.a(1), com.google.android.libraries.navigation.internal.acf.k.f12529r);
                } else {
                    bVar.f12505o = "";
                }
            }
            sb.append(bVar.f12505o);
        }
        return sb.toString();
    }
}
