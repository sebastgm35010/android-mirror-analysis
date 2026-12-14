package com.google.android.libraries.navigation.internal.xt;

import java.util.UUID;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
abstract class a implements af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final af f39323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f39324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39325c;

    public a(String str, af afVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(str);
        this.f39325c = str;
        this.f39323a = afVar;
        this.f39324b = afVar.c();
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final af a() {
        return this.f39323a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final String b() {
        return this.f39325c;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final UUID c() {
        return this.f39324b;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.ah, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ae aeVarA = j.a();
        af afVar = aeVarA.f39344b;
        if (afVar == null) {
            throw new k("Tried to end [" + b() + "], but no trace was active. This is caused by mismatched or missing calls to beginSpan.");
        }
        if (this == afVar) {
            j.e(aeVarA, afVar.a());
            return;
        }
        throw new l("Tried to end span " + b() + ", but that span is not the current span. The current span is " + afVar.b() + FileUtils.FILE_EXTENSION_SEPARATOR);
    }

    public final String toString() {
        int i7 = j.f39375a;
        af afVarA = this;
        int i8 = 0;
        int length = 0;
        while (afVarA != null) {
            i8++;
            length += afVarA.b().length();
            afVarA = afVarA.a();
            if (afVarA != null) {
                length += 4;
            }
        }
        if (i8 > 250) {
            String[] strArr = new String[i8];
            af afVarA2 = this;
            for (int i9 = i8 - 1; i9 >= 0; i9--) {
                strArr[i9] = afVarA2.b();
                afVarA2 = afVarA2.a();
            }
            String strF = j.f(strArr);
            if (!strF.isEmpty()) {
                return strF;
            }
        }
        char[] cArr = new char[length];
        af afVarA3 = this;
        while (afVarA3 != null) {
            String strB = afVarA3.b();
            length -= strB.length();
            strB.getChars(0, strB.length(), cArr, length);
            afVarA3 = afVarA3.a();
            if (afVarA3 != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }

    public a(String str, UUID uuid) {
        com.google.android.libraries.navigation.internal.ya.ar.q(str);
        this.f39325c = str;
        this.f39323a = null;
        this.f39324b = uuid;
    }
}
