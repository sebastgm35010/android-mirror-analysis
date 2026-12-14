package com.google.android.libraries.navigation.internal.s;

import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import com.google.android.libraries.navigation.internal.nu.av;
import com.google.android.libraries.navigation.internal.nu.ba;
import com.google.android.libraries.navigation.internal.nu.t;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f34859a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OvershootInterpolator f34860b = new OvershootInterpolator();

    public final ba a(t tVar) {
        if (this.f34859a == -1) {
            this.f34859a = AnimationUtils.currentAnimationTimeMillis();
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.f34859a;
        av avVar = (av) ba.f29482a.q();
        float f7 = jCurrentAnimationTimeMillis / 300.0f;
        if (f7 > 1.0f) {
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            ba baVar = (ba) avVar.f15117b;
            baVar.f29484b |= 2;
            baVar.f29486d = 1.0f;
            tVar.d((ba) avVar.v());
            tVar.c();
        } else {
            float interpolation = this.f34860b.getInterpolation(f7) + 0.0f;
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            ba baVar2 = (ba) avVar.f15117b;
            baVar2.f29484b |= 2;
            baVar2.f29486d = interpolation;
        }
        return (ba) avVar.v();
    }
}
