package com.google.android.libraries.navigation.internal.bo;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.aco.el;
import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.hm.o;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.zp.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a[] f20564a;

    public class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f20565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final hq f20566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f20567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f20568d;

        public a() {
            this.f20565a = null;
            this.f20566b = null;
            this.f20567c = false;
            this.f20568d = 0;
        }

        public boolean a(l lVar, hq hqVar, hs hsVar, int i7) {
            if (this.f20565a != lVar) {
                return false;
            }
            hq hqVar2 = this.f20566b;
            return hqVar2 == hq.SIDE_UNSPECIFIED || hqVar2 == hqVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            l lVar = this.f20565a;
            parcel.writeInt(lVar == null ? -1 : lVar.F);
            hq hqVar = this.f20566b;
            parcel.writeInt(hqVar != null ? hqVar.f14070d : -1);
            parcel.writeInt(this.f20567c ? 1 : 0);
            parcel.writeInt(this.f20568d);
        }

        public a(l lVar, hq hqVar, boolean z6, int i7) {
            this.f20565a = lVar;
            this.f20566b = hqVar;
            this.f20567c = z6;
            this.f20568d = i7;
        }

        public a(Parcel parcel) {
            this.f20565a = l.b(parcel.readInt());
            this.f20566b = hq.b(parcel.readInt());
            this.f20567c = parcel.readInt() != 0;
            this.f20568d = parcel.readInt();
        }
    }

    static {
        l lVar = l.MANEUVER_UNKNOWN;
        hq hqVar = hq.SIDE_UNSPECIFIED;
        a aVar = new a(lVar, hqVar, false, com.google.android.libraries.navigation.internal.ca.f.f21510b);
        a aVar2 = new a(l.DEPART, hqVar, false, com.google.android.libraries.navigation.internal.w.e.f38158b);
        l lVar2 = l.DESTINATION;
        hq hqVar2 = hq.SIDE_RIGHT;
        int i7 = com.google.android.libraries.navigation.internal.w.e.f38157a;
        a aVar3 = new a(lVar2, hqVar2, false, i7);
        hq hqVar3 = hq.SIDE_LEFT;
        a aVar4 = new a(lVar2, hqVar3, true, i7);
        a aVar5 = new a(lVar2, hqVar, false, com.google.android.libraries.navigation.internal.ca.f.f21511c);
        l lVar3 = l.NAME_CHANGE;
        int i8 = com.google.android.libraries.navigation.internal.w.e.f38172p;
        a aVar6 = new a(lVar3, hqVar, false, i8);
        hs hsVar = hs.TURN_NORMAL;
        int i9 = com.google.android.libraries.navigation.internal.w.e.f38173q;
        h hVar = new h(hqVar3, hsVar, true, i9);
        h hVar2 = new h(hqVar2, hsVar, false, i9);
        hs hsVar2 = hs.TURN_SLIGHT;
        int i10 = com.google.android.libraries.navigation.internal.w.e.f38175s;
        h hVar3 = new h(hqVar3, hsVar2, true, i10);
        h hVar4 = new h(hqVar2, hsVar2, false, i10);
        hs hsVar3 = hs.TURN_KEEP;
        int i11 = com.google.android.libraries.navigation.internal.w.e.f38161e;
        h hVar5 = new h(hqVar3, hsVar3, true, i11);
        h hVar6 = new h(hqVar2, hsVar3, false, i11);
        h hVar7 = new h(hqVar, hsVar3, false, i8);
        hs hsVar4 = hs.TURN_SHARP;
        int i12 = com.google.android.libraries.navigation.internal.w.e.f38174r;
        h hVar8 = new h(hqVar3, hsVar4, true, i12);
        h hVar9 = new h(hqVar2, hsVar4, false, i12);
        hs hsVar5 = hs.TURN_UTURN;
        int i13 = com.google.android.libraries.navigation.internal.w.e.f38176t;
        h hVar10 = new h(hqVar2, hsVar5, true, i13);
        h hVar11 = new h(hqVar, hsVar5, false, i13);
        hs hsVar6 = hs.TURN_STRAIGHT;
        h hVar12 = new h(hqVar, hsVar6, false, i8);
        l lVar4 = l.TURN;
        a aVar7 = new a(lVar4, hqVar3, true, i9);
        a aVar8 = new a(lVar4, hqVar2, false, i9);
        f fVar = new f(hqVar3, hsVar, true, i9);
        f fVar2 = new f(hqVar2, hsVar, false, i9);
        f fVar3 = new f(hqVar3, hsVar2, true, i10);
        f fVar4 = new f(hqVar2, hsVar2, false, i10);
        f fVar5 = new f(hqVar3, hsVar3, true, i11);
        f fVar6 = new f(hqVar2, hsVar3, false, i11);
        f fVar7 = new f(hqVar3, hsVar4, true, i12);
        f fVar8 = new f(hqVar2, hsVar4, false, i12);
        a aVar9 = new a(l.ON_RAMP, hqVar, false, i8);
        int i14 = com.google.android.libraries.navigation.internal.w.e.f38160d;
        e eVar = new e(hqVar3, hsVar, true, i14);
        e eVar2 = new e(hqVar2, hsVar, false, i14);
        e eVar3 = new e(hqVar3, hsVar2, true, i10);
        e eVar4 = new e(hqVar2, hsVar2, false, i10);
        e eVar5 = new e(hqVar3, hsVar3, true, i11);
        e eVar6 = new e(hqVar2, hsVar3, false, i11);
        e eVar7 = new e(hqVar3, hsVar4, true, i12);
        e eVar8 = new e(hqVar2, hsVar4, false, i12);
        a aVar10 = new a(l.OFF_RAMP, hqVar, false, i8);
        l lVar5 = l.UTURN;
        a aVar11 = new a(lVar5, hqVar2, true, i13);
        a aVar12 = new a(lVar5, hqVar, false, i13);
        l lVar6 = l.FORK;
        a aVar13 = new a(lVar6, hqVar3, true, i11);
        a aVar14 = new a(lVar6, hqVar2, false, i11);
        a aVar15 = new a(l.MERGE, hqVar, false, com.google.android.libraries.navigation.internal.w.e.f38159c);
        a aVar16 = new a(l.STRAIGHT, hqVar, false, i8);
        a aVar17 = new a(l.FERRY, hqVar, false, com.google.android.libraries.navigation.internal.ca.f.f21509a);
        int i15 = com.google.android.libraries.navigation.internal.w.e.f38167k;
        g gVar = new g(hqVar2, hsVar4, false, i15);
        int i16 = com.google.android.libraries.navigation.internal.w.e.f38165i;
        g gVar2 = new g(hqVar2, hsVar, false, i16);
        int i17 = com.google.android.libraries.navigation.internal.w.e.f38169m;
        g gVar3 = new g(hqVar2, hsVar2, false, i17);
        int i18 = com.google.android.libraries.navigation.internal.w.e.f38170n;
        g gVar4 = new g(hqVar, hsVar6, false, i18);
        int i19 = com.google.android.libraries.navigation.internal.w.e.f38168l;
        g gVar5 = new g(hqVar3, hsVar2, false, i19);
        int i20 = com.google.android.libraries.navigation.internal.w.e.f38164h;
        g gVar6 = new g(hqVar3, hsVar, false, i20);
        int i21 = com.google.android.libraries.navigation.internal.w.e.f38166j;
        g gVar7 = new g(hqVar3, hsVar4, false, i21);
        int i22 = com.google.android.libraries.navigation.internal.w.e.f38171o;
        g gVar8 = new g(hqVar, hsVar5, false, i22);
        g gVar9 = new g(hqVar3, hsVar4, true, i15);
        g gVar10 = new g(hqVar3, hsVar, true, i16);
        g gVar11 = new g(hqVar3, hsVar2, true, i17);
        g gVar12 = new g(hqVar, hsVar6, true, i18);
        g gVar13 = new g(hqVar2, hsVar2, true, i19);
        g gVar14 = new g(hqVar2, hsVar, true, i20);
        g gVar15 = new g(hqVar2, hsVar4, true, i21);
        g gVar16 = new g(hqVar, hsVar5, true, i22);
        hs hsVar7 = hs.TURN_UNKNOWN;
        int i23 = com.google.android.libraries.navigation.internal.w.e.f38162f;
        g gVar17 = new g(hqVar, hsVar7, true, i23);
        g gVar18 = new g(hqVar, hsVar7, false, i23);
        l lVar7 = l.ROUNDABOUT_ENTER;
        g gVar19 = new g(lVar7, hqVar, hsVar7, true, i23);
        g gVar20 = new g(lVar7, hqVar, hsVar7, false, i23);
        l lVar8 = l.ROUNDABOUT_EXIT;
        int i24 = com.google.android.libraries.navigation.internal.w.e.f38163g;
        f20564a = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12, aVar7, aVar8, fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, aVar9, eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14, gVar15, gVar16, gVar17, gVar18, gVar19, gVar20, new g(lVar8, hqVar, hsVar7, true, i24), new g(lVar8, hqVar, hsVar7, false, i24)};
    }

    public static Drawable a(a aVar) {
        o oVarC = o.c();
        Drawable drawableA = oVarC.a(oVarC.f26005a, aVar.f20568d, x.f26014d);
        return aVar.f20567c ? new com.google.android.libraries.navigation.internal.mm.g(drawableA) : drawableA;
    }

    public static Drawable b(a aVar, int i7) {
        Drawable drawableA = a(aVar);
        drawableA.mutate();
        drawableA.setColorFilter(new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN));
        return drawableA;
    }

    public static Drawable c(bn bnVar, int i7) {
        return b(f(bnVar), i7);
    }

    public static Drawable d(a aVar, int i7) {
        if (aVar == null || aVar.equals(f20564a[0])) {
            return null;
        }
        return b(aVar, i7);
    }

    public static a e(bn bnVar) {
        a[] aVarArr = f20564a;
        int i7 = 0;
        while (true) {
            int length = aVarArr.length;
            if (i7 >= 67) {
                return null;
            }
            a aVar = aVarArr[i7];
            boolean z6 = aVar instanceof g;
            l lVar = bnVar.f21036d;
            hq hqVar = bnVar.f21037e;
            hs hsVar = bnVar.f21038f;
            if (z6) {
                g gVar = (g) aVar;
                boolean z7 = gVar.f20565a == lVar && gVar.f20567c == (bnVar.E == el.LEFT);
                if (lVar == l.ROUNDABOUT_EXIT) {
                    if (z7) {
                        return aVar;
                    }
                } else if (z7 && gVar.f20569e == hsVar && gVar.f20566b == hqVar) {
                    return aVar;
                }
            } else if (aVar.a(lVar, hqVar, hsVar, bnVar.f21039g)) {
                return aVarArr[i7];
            }
            i7++;
        }
    }

    public static a f(bn bnVar) {
        a aVarE = e(bnVar);
        return aVarE == null ? f20564a[0] : aVarE;
    }

    public static boolean g(bn bnVar) {
        a aVarE = e(bnVar);
        return (aVarE == null || aVarE.equals(f20564a[0])) ? false : true;
    }
}
