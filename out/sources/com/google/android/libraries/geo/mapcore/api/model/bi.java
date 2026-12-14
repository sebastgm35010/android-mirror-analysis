package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f3715a = new bh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3716b = ht.f(40);

    public static bi b() {
        return (bi) f3715a.get();
    }

    public final bg a() {
        int size = this.f3716b.size();
        return size == 0 ? new bg() : (bg) this.f3716b.remove(size - 1);
    }

    public final void c(bg bgVar) {
        if (this.f3716b.size() >= 40) {
            return;
        }
        this.f3716b.add(bgVar);
    }
}
