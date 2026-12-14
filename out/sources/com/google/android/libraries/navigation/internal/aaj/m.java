package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.aaf.ew;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f7181a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f7182b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Point f7183c = null;

    public final ew a(List list, float f7, float f8) {
        int iRound = Math.round(f7);
        int iRound2 = Math.round(f8);
        Point point = this.f7183c;
        if (point == null) {
            this.f7183c = new Point(iRound, iRound2);
        } else {
            int i7 = iRound - point.x;
            int i8 = iRound2 - point.y;
            if ((i7 * i7) + (i8 * i8) > 900) {
                point.x = iRound;
                point.y = iRound2;
            }
        }
        Point point2 = this.f7183c;
        int i9 = point2.x;
        int i10 = point2.y;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar.f7184a.F()) {
                Rect rectC = nVar.c();
                float fExactCenterX = i9 - rectC.exactCenterX();
                float fExactCenterY = i10 - rectC.exactCenterY();
                if ((fExactCenterX * fExactCenterX) + (fExactCenterY * fExactCenterY) < 900.0f) {
                    arrayList.add(nVar);
                }
            }
        }
        List list2 = this.f7181a;
        if (arrayList.size() != list2.size()) {
            this.f7181a = arrayList;
            this.f7182b.clear();
            break;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (!((n) arrayList.get(i11)).equals(list2.get(i11))) {
                this.f7181a = arrayList;
                this.f7182b.clear();
                break;
            }
        }
        n nVar2 = null;
        if (this.f7181a.isEmpty()) {
            return null;
        }
        float fA = -3.4028235E38f;
        for (n nVar3 : this.f7181a) {
            if (!this.f7182b.contains(nVar3) && Float.compare(nVar3.a(), fA) >= 0.0f) {
                fA = nVar3.a();
                nVar2 = nVar3;
            }
        }
        if (nVar2 == null) {
            this.f7182b.clear();
            return a(list, iRound, iRound2);
        }
        this.f7182b.add(nVar2);
        return nVar2.f7184a;
    }
}
