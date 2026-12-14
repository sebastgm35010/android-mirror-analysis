package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.acg.av;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.ps.ax;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final av f32963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f32966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32967e;

    public ab(av avVar, int i7, String str, String str2, er erVar) {
        this.f32963a = avVar;
        this.f32967e = i7;
        this.f32964b = str;
        this.f32965c = str2;
        this.f32966d = erVar;
    }

    public final byte[] a(an anVar) {
        av avVar = this.f32963a;
        if (avVar.f12670j.startsWith("image/")) {
            com.google.android.libraries.navigation.internal.adw.b bVar = avVar.f12669i;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.adw.b.f15776a;
            }
            bh bhVar = com.google.android.libraries.navigation.internal.acg.z.f12894b;
            bh bhVarS = bi.s(bhVar);
            bVar.h(bhVarS);
            if (bVar.A.n(bhVarS.f15126d)) {
                com.google.android.libraries.navigation.internal.adw.b bVar2 = this.f32963a.f12669i;
                if (bVar2 == null) {
                    bVar2 = com.google.android.libraries.navigation.internal.adw.b.f15776a;
                }
                bh bhVarS2 = bi.s(bhVar);
                bVar2.h(bhVarS2);
                Object objK = bVar2.A.k(bhVarS2.f15126d);
                bz bzVar = ((com.google.android.libraries.navigation.internal.acg.z) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f12896c;
                int size = bzVar.size();
                fs fsVar = new fs();
                for (int i7 = 0; i7 < size; i7++) {
                    fsVar.k(((com.google.android.libraries.navigation.internal.acg.r) bzVar.get(i7)).f12865b);
                }
                int i8 = Calendar.getInstance().get(1);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (anVar == an.GMM_SATELLITE) {
                        int i9 = er.f39868d;
                        ax.b(lr.f40142a, fsVar.i(), i8, new DataOutputStream(byteArrayOutputStream));
                    } else {
                        fu fuVarI = fsVar.i();
                        int i10 = er.f39868d;
                        ax.b(fuVarI, lr.f40142a, i8, new DataOutputStream(byteArrayOutputStream));
                    }
                    byte[] bArr = new byte[byteArrayOutputStream.size() + this.f32963a.f12664d.d()];
                    System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr, 0, byteArrayOutputStream.size());
                    System.arraycopy(this.f32963a.f12664d.B(), 0, bArr, byteArrayOutputStream.size(), this.f32963a.f12664d.d());
                    return bArr;
                } catch (IOException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1071)).p("Unable to write copyright header");
                    return this.f32963a.f12664d.B();
                }
            }
        }
        return this.f32963a.f12664d.B();
    }
}
