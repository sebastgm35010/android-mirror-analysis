package com.google.android.libraries.navigation.internal.ij;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import com.google.android.libraries.navigation.internal.acg.aa;
import com.google.android.libraries.navigation.internal.acg.ab;
import com.google.android.libraries.navigation.internal.acg.af;
import com.google.android.libraries.navigation.internal.acg.bg;
import com.google.android.libraries.navigation.internal.acg.bh;
import com.google.android.libraries.navigation.internal.acg.bl;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.hi.z;
import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements com.google.android.libraries.navigation.internal.ik.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayMetrics f26473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f26477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f26478f;

    public x(Context context, DisplayMetrics displayMetrics, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, z zVar) {
        this.f26473a = displayMetrics;
        this.f26474b = aVar;
        this.f26475c = aVar2;
        this.f26476d = aVar3;
        this.f26477e = zVar;
        this.f26478f = com.google.android.libraries.navigation.internal.gc.n.b(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ik.b
    public final ab a(af afVar, Locale locale) {
        boolean z6;
        boolean z7;
        Bundle bundle;
        com.google.android.libraries.navigation.internal.acg.c cVar = com.google.android.libraries.navigation.internal.acg.c.COMPACT_MULTIZOOM_STYLE_TABLE;
        aa aaVar = (aa) ab.f12532a.q();
        String string = ((com.google.android.libraries.navigation.internal.hy.b) this.f26476d.a()).a().toString();
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        ab abVar = (ab) aaVar.f15117b;
        string.getClass();
        abVar.f12534b |= 64;
        abVar.f12540h = string;
        String strB = com.google.android.libraries.navigation.internal.hp.b.b();
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        bi biVar = aaVar.f15117b;
        ab abVar2 = (ab) biVar;
        abVar2.f12534b |= 2;
        abVar2.f12536d = strB;
        float f7 = this.f26473a.density;
        if (!biVar.G()) {
            aaVar.x();
        }
        bi biVar2 = aaVar.f15117b;
        ab abVar3 = (ab) biVar2;
        abVar3.f12534b |= 1024;
        abVar3.f12543k = f7;
        if (!biVar2.G()) {
            aaVar.x();
        }
        ab abVar4 = (ab) aaVar.f15117b;
        abVar4.f12534b |= 4;
        abVar4.f12537e = "prod";
        String language = locale.getLanguage();
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        ab abVar5 = (ab) aaVar.f15117b;
        language.getClass();
        abVar5.f12534b |= 1;
        abVar5.f12535c = language;
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        ab abVar6 = (ab) aaVar.f15117b;
        strValueOf.getClass();
        abVar6.f12534b |= 8;
        abVar6.f12538f = strValueOf;
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        bi biVar3 = aaVar.f15117b;
        ab abVar7 = (ab) biVar3;
        abVar7.f12547o = cVar.f12802d;
        abVar7.f12534b |= 8192;
        if (!biVar3.G()) {
            aaVar.x();
        }
        ab.d((ab) aaVar.f15117b);
        int i7 = this.f26478f;
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        bi biVar4 = aaVar.f15117b;
        ab abVar8 = (ab) biVar4;
        abVar8.f12534b |= 1048576;
        abVar8.f12550r = i8;
        if (!biVar4.G()) {
            aaVar.x();
        }
        ab abVar9 = (ab) aaVar.f15117b;
        abVar9.f12534b |= 16;
        abVar9.f12539g = "GMM";
        String string2 = ((com.google.android.libraries.navigation.internal.hz.b) ((com.google.android.libraries.navigation.internal.hy.b) this.f26476d.a()).b().c()).toString();
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        ab abVar10 = (ab) aaVar.f15117b;
        string2.getClass();
        abVar10.f12534b |= 128;
        abVar10.f12541i = string2;
        String strB2 = com.google.android.libraries.navigation.internal.ia.a.b((com.google.android.libraries.navigation.internal.hy.b) this.f26476d.a());
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        ab abVar11 = (ab) aaVar.f15117b;
        abVar11.f12534b |= 65536;
        abVar11.f12549q = strB2;
        String strA = ((com.google.android.libraries.navigation.internal.gf.a) this.f26475c.a()).a();
        if (!strA.isEmpty()) {
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            ab abVar12 = (ab) aaVar.f15117b;
            abVar12.f12534b |= 512;
            abVar12.f12542j = strA;
        }
        bg bgVar = (bg) bh.f12703a.q();
        if (!bgVar.f15117b.G()) {
            bgVar.x();
        }
        bi biVar5 = bgVar.f15117b;
        bh bhVar = (bh) biVar5;
        bhVar.f12705b |= 1;
        bhVar.f12706c = 18;
        if (!biVar5.G()) {
            bgVar.x();
        }
        bi biVar6 = bgVar.f15117b;
        bh bhVar2 = (bh) biVar6;
        bhVar2.f12705b |= 2;
        bhVar2.f12707d = 1;
        bl blVar = afVar.f12564f;
        if (blVar == null) {
            blVar = bl.f12714a;
        }
        int i9 = blVar.f12716b;
        if (!biVar6.G()) {
            bgVar.x();
        }
        bh bhVar3 = (bh) bgVar.f15117b;
        bhVar3.f12705b |= 4;
        bhVar3.f12708e = i9;
        bh bhVar4 = (bh) bgVar.v();
        if (!aaVar.f15117b.G()) {
            aaVar.x();
        }
        ab abVar13 = (ab) aaVar.f15117b;
        bhVar4.getClass();
        abVar13.f12546n = bhVar4;
        abVar13.f12534b |= 4096;
        Context context = this.f26477e.f25905a.f25854a;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            String string3 = (applicationInfo == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("com.google.android.libraries.navigation.STYLING_OPTIONS")) ? null : applicationInfo.metaData.getString("com.google.android.libraries.navigation.STYLING_OPTIONS");
            if (string3 != null) {
                z6 = false;
                z7 = false;
                for (String str : bj.b(',').f().g(string3)) {
                    if (str.equals("B3MWHUG2MR0DQW")) {
                        z6 = true;
                    } else if (str.equals("B3H9HE845CFHYG")) {
                        z7 = true;
                    } else {
                        com.google.android.libraries.navigation.internal.hp.m.a(5, com.google.android.libraries.navigation.internal.b.b.g(str, "Warning: the AndroidManifest.xml meta-data com.google.android.libraries.navigation.STYLING_OPTIONS contains an unrecognized value '", "'. Ignoring."));
                    }
                }
            } else {
                z6 = false;
                z7 = false;
            }
            if (z6 && z7) {
                com.google.android.libraries.navigation.internal.hp.m.a(5, "Warning: the AndroidManifest.xml meta-data com.google.android.libraries.navigation.STYLING_OPTIONS contains two conflicting values. Ignoring.");
                z6 = false;
                z7 = false;
            }
            aaVar.c(er.q(((z6 || z7) && true == z6) ? "B3MWHUG2MR0DQW" : "B3H9HE845CFHYG"));
            er erVar = com.google.android.libraries.navigation.internal.hi.c.f25856a;
            ArrayList arrayList = new ArrayList();
            for (String str2 : "".split(",")) {
                String strTrim = str2.trim();
                if (strTrim.length() > 0) {
                    try {
                        er erVar2 = com.google.android.libraries.navigation.internal.hi.c.f25856a;
                        if (((lr) erVar2).f40144c > 0) {
                            String str3 = ((com.google.android.libraries.navigation.internal.hi.b) erVar2.get(0)).f25855a;
                            throw null;
                        }
                        arrayList.add(Integer.valueOf(Integer.parseInt(strTrim)));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aaVar.d(((Integer) it.next()).intValue());
            }
            return (ab) aaVar.v();
        } catch (PackageManager.NameNotFoundException e7) {
            throw new AssertionError(e7);
        }
    }
}
