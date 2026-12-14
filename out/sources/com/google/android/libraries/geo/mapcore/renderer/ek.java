package com.google.android.libraries.geo.mapcore.renderer;

import com.google.android.libraries.navigation.internal.afc.jn;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class ek {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f4978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4980d;

    public ek(boolean z6) {
        ArrayList arrayList = new ArrayList();
        this.f4977a = arrayList;
        this.f4978b = true;
        this.f4979c = 0;
        this.f4980d = 0;
        arrayList.add(new jn());
        if (z6) {
            arrayList.add(new jn());
        }
    }

    public final void a(eo eoVar) {
        for (int i7 = 0; i7 < this.f4977a.size(); i7++) {
            ((jn) this.f4977a.get(i7)).remove(eoVar);
        }
    }
}
