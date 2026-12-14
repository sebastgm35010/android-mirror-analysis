package com.google.android.libraries.navigation.internal.ug;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import com.google.android.libraries.navigation.internal.aco.gh;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.y;
import com.google.android.libraries.navigation.internal.aco.z;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.hw.l;
import com.google.android.libraries.navigation.internal.hw.m;
import com.google.android.libraries.navigation.internal.hw.r;
import com.google.android.libraries.navigation.internal.hw.t;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.rc.k;
import com.google.android.libraries.navigation.internal.sn.h;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class g implements cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f37457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Resources f37458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.mb.b f37459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final m f37460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final m.a f37461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected CharSequence f37462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected cg[] f37463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected er f37464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ur.c.a f37465i = new f();

    public g(Context context, com.google.android.libraries.navigation.internal.mb.b bVar, Resources resources, m mVar, m.a aVar, k kVar) {
        this.f37457a = context;
        this.f37458b = resources;
        this.f37459c = bVar;
        this.f37460d = mVar;
        this.f37461e = aVar;
        ig.a aVar2 = ig.a.DELAY_NODATA;
        int i7 = er.f39868d;
        this.f37464h = lr.f40142a;
    }

    public Spanned a() {
        if (this.f37464h.size() >= 2) {
            return ((com.google.android.libraries.navigation.internal.ur.c) this.f37464h.get(1)).a();
        }
        return null;
    }

    public Spanned b() {
        if (this.f37464h.size() >= 2) {
            return ((com.google.android.libraries.navigation.internal.ur.c) this.f37464h.get(1)).b();
        }
        return null;
    }

    public CharSequence c() {
        return this.f37462f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(h hVar, boolean z6) {
        boolean z7;
        int[] iArr;
        boolean z8;
        int i7;
        int i8;
        com.google.android.libraries.navigation.internal.rg.b bVarC = hVar.c();
        bd bdVarF = hVar.b().f();
        em emVar = new em();
        er erVarF = bdVarF.F();
        if (this.f37463g == null || erVarF.size() != this.f37463g.length) {
            z7 = true;
            break;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= erVarF.size()) {
                z7 = false;
                break;
            } else {
                if (!this.f37463g[i9].equals(erVarF.get(i9))) {
                    z7 = true;
                    break;
                }
                i9++;
            }
        }
        if (z7 && bdVarF.F() != null) {
            this.f37463g = (cg[]) bdVarF.F().toArray(new cg[0]);
        }
        boolean z9 = (bVarC.c() == -1 || bVarC.f34061i == -1) ? false : true;
        int[] iArrX = bdVarF.X(bVarC.a());
        double dA = bVarC.a();
        bn[] bnVarArrY = bdVarF.Y();
        int length = bnVarArrY.length;
        int[] iArr2 = new int[length];
        int i10 = 0;
        for (int i11 = 0; i11 < bnVarArrY.length; i11++) {
            double dA2 = bdVarF.a(bnVarArrY[i11].f21043k);
            iArr2[i11] = bdVarF.s(dA, dA2) + i10;
            z zVar = bdVarF.f20977e.c(i11).f20931d;
            if (dA2 > dA && zVar != null) {
                int iA = y.a(zVar.f14547c);
                if (iA == 0) {
                    iA = y.f14539a;
                }
                if (iA != y.f14541c) {
                    i10 += zVar.f14546b;
                }
            }
        }
        int i12 = 0;
        while (i12 < bdVarF.n()) {
            cg cgVar = (cg) bdVarF.F().get(i12);
            SpannableString spannableString = new SpannableString("");
            Spannable spannable = null;
            if (i12 <= 0 || (i7 = i12 - 1) >= iArrX.length || !z9) {
                iArr = iArrX;
                length = length;
                iArr2 = iArr2;
                z8 = true;
            } else {
                SpannableString spannableString2 = spannableString;
                Spanned spannedD = t.d(this.f37457a.getResources(), Math.max(i12 > 1 ? iArrX[i7] - iArrX[i12 - 2] : iArrX[i7], 60), 2, this.f37461e);
                bd bdVar = bVarC.f34054b;
                ar.p(i7, ((lr) bdVar.G).f40144c);
                ig.a aVar = (ig.a) bdVar.G.get(i7);
                Resources resources = this.f37458b;
                if (aVar == null) {
                    aVar = ig.a.DELAY_NODATA;
                }
                if (z6) {
                    int iOrdinal = aVar.ordinal();
                    if (iOrdinal == 1) {
                        i8 = com.google.android.libraries.navigation.internal.f.b.f24201c;
                    } else if (iOrdinal != 2) {
                        i8 = iOrdinal != 3 ? com.google.android.libraries.navigation.internal.f.b.f24203e : com.google.android.libraries.navigation.internal.f.b.f24199a;
                    } else {
                        i8 = com.google.android.libraries.navigation.internal.ca.b.f21490a;
                    }
                } else {
                    int iOrdinal2 = aVar.ordinal();
                    if (iOrdinal2 == 1) {
                        i8 = com.google.android.libraries.navigation.internal.f.b.f24202d;
                    } else if (iOrdinal2 != 2) {
                        i8 = iOrdinal2 != 3 ? com.google.android.libraries.navigation.internal.f.b.f24204f : com.google.android.libraries.navigation.internal.f.b.f24200b;
                    } else {
                        i8 = com.google.android.libraries.navigation.internal.ca.b.f21491b;
                    }
                }
                int color = resources.getColor(i8);
                l lVar = new l(spannedD);
                lVar.i(color);
                Spannable spannableB = lVar.b();
                if (i7 < length) {
                    iArr = iArrX;
                    long seconds = ((long) iArr2[i7]) + TimeUnit.MILLISECONDS.toSeconds(this.f37459c.g().toEpochMilli());
                    com.google.android.libraries.navigation.internal.aco.ar arVar = ((gh) bdVarF.f20977e.f21096a.f14347h.get(i7)).f13944f;
                    if (arVar == null) {
                        arVar = com.google.android.libraries.navigation.internal.aco.ar.f13380a;
                    }
                    spannableString2 = new SpannableString(r.a(this.f37457a, seconds, (DateTimeZone.getAvailableIDs().contains(arVar.f13383c) ? DateTimeZone.forID(arVar.f13383c) : DateTimeZone.getDefault()).toTimeZone(), arVar.f13384d).f26116a);
                } else {
                    iArr = iArrX;
                }
                z8 = true;
                if (i12 == 1) {
                    this.f37462f = spannedD;
                }
                spannableString = spannableString2;
                spannable = spannableB;
            }
            if (z7) {
                emVar.h(new com.google.android.libraries.navigation.internal.us.e(i12, this.f37457a, i12 == bdVarF.n() + (-1) ? z8 : false, cgVar.X(), (i12 <= 0 || bdVarF.F().size() <= 2) ? false : z8, cgVar.T(), spannable, spannableString, this.f37465i, null));
            } else {
                ((com.google.android.libraries.navigation.internal.ur.c) this.f37464h.get(i12)).d(spannable);
                ((com.google.android.libraries.navigation.internal.ur.c) this.f37464h.get(i12)).c(spannableString);
            }
            i12++;
            length = length;
            iArr2 = iArr2;
            iArrX = iArr;
        }
        if (z7) {
            this.f37464h = (er) emVar.g().stream().map(new Function() { // from class: com.google.android.libraries.navigation.internal.ug.e
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return (com.google.android.libraries.navigation.internal.ur.c) obj;
                }
            }).collect(com.google.android.libraries.navigation.internal.yc.bn.f39750a);
        }
        if (z9) {
            bVarC.e();
        } else {
            ig.a aVar2 = ig.a.DELAY_NODATA;
        }
        cy.a(this);
    }
}
