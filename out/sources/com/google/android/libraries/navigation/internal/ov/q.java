package com.google.android.libraries.navigation.internal.ov;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bg f30282a = new bg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f30283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f30284c;

    public q(MotionEvent motionEvent, VelocityTracker velocityTracker, EnumSet enumSet, boolean z6) {
        float f7;
        velocityTracker.computeCurrentVelocity(1);
        int pointerCount = motionEvent.getPointerCount();
        bg[] bgVarArr = new bg[pointerCount];
        int pointerCount2 = motionEvent.getPointerCount();
        bg[] bgVarArr2 = new bg[pointerCount2];
        for (int i7 = 0; i7 < pointerCount; i7++) {
            int pointerId = motionEvent.getPointerId(i7);
            bgVarArr2[i7] = new bg(motionEvent.getX(i7), motionEvent.getY(i7));
            bg bgVar = new bg(velocityTracker.getXVelocity(pointerId), velocityTracker.getYVelocity(pointerId));
            bgVarArr[i7] = bgVar;
            bg bgVar2 = this.f30282a;
            bg.j(bgVar2, bgVar, bgVar2);
        }
        bg bgVar3 = this.f30282a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bg.k(bgVar3, timeUnit.toMillis(1L), bgVar3);
        bg bgVar4 = this.f30282a;
        float f8 = pointerCount;
        bgVar4.f3713b /= f8;
        bgVar4.f3714c /= f8;
        bg bgVar5 = bgVarArr2[0];
        float f9 = bgVar5.f3713b;
        float f10 = bgVar5.f3714c;
        int i8 = pointerCount2 - 1;
        bg bgVar6 = bgVarArr2[i8];
        float f11 = bgVar6.f3713b;
        float f12 = bgVar6.f3714c;
        bg bgVar7 = bgVarArr[0];
        float f13 = bgVar7.f3713b + f9;
        float f14 = bgVar7.f3714c + f10;
        bg bgVar8 = bgVarArr[i8];
        float f15 = bgVar8.f3713b + f11;
        float f16 = bgVar8.f3714c + f12;
        bg bgVar9 = new bg();
        bg.r(bgVar6, bgVar5, bgVar9);
        bg bgVar10 = new bg();
        bg.r(new bg(f15, f16), new bg(f13, f14), bgVar10);
        float fD = bgVar9.d();
        float fB = com.google.android.libraries.navigation.internal.hp.l.b(fD == 0.0f ? 1.0f : bgVar10.d() / fD);
        this.f30283b = fB;
        this.f30283b = fB * timeUnit.toMillis(1L);
        float degrees = (float) Math.toDegrees(b.a(h.a(f9, f10, f11, f12), h.a(f13, f14, f15, f16)));
        this.f30284c = degrees;
        this.f30284c = degrees * timeUnit.toMillis(1L);
        if (z6) {
            bg bgVar11 = new bg(f13 - f9, f14 - f10);
            bg bgVar12 = new bg(f15 - f11, f16 - f12);
            float fC = bgVar9.c(bgVar12) - bgVar9.c(bgVar11);
            bg bgVar13 = bg.f3712a;
            this.f30284c *= n.d(bg.a(bgVar13, bgVar9, bgVar12) - bg.a(bgVar13, bgVar9, bgVar11), fC);
        }
        if (enumSet.contains(m.PAN)) {
            f7 = 0.0f;
        } else {
            f7 = 0.0f;
            this.f30282a.p(0.0f, 0.0f);
        }
        if (!enumSet.contains(m.ZOOM)) {
            this.f30283b = f7;
        }
        if (enumSet.contains(m.ROTATE)) {
            return;
        }
        this.f30284c = f7;
    }
}
