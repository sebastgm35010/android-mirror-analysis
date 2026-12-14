package com.google.android.libraries.navigation.internal.pm;

import android.view.MotionEvent;
import com.google.android.libraries.geo.mapcore.renderer.be;
import com.google.android.libraries.geo.mapcore.renderer.bf;
import com.google.android.libraries.navigation.internal.ov.n;

/* JADX INFO: loaded from: classes4.dex */
final class f implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f32156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f32157b;

    public f(j jVar, n nVar) {
        this.f32156a = nVar;
        this.f32157b = jVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bf
    public final boolean a(MotionEvent motionEvent, be beVar) {
        boolean zC;
        if (!this.f32157b.f32162a.isEnabled() || !this.f32157b.f32162a.isClickable()) {
            return false;
        }
        n nVar = this.f32156a;
        int action = motionEvent.getAction();
        com.google.android.libraries.navigation.internal.ov.f fVar = nVar.f30265s;
        if (action != 9) {
            if (motionEvent.getAction() == 7) {
                zC = fVar.f30220k.c(motionEvent);
            }
            return beVar.a(motionEvent);
        }
        zC = fVar.f30220k.b(motionEvent);
        if (zC) {
            return true;
        }
        return beVar.a(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:191:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:70:0x016b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0170  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b4  */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01aa, code lost:
    
        if (r4 != 6) goto L92;
     */
    @Override // com.google.android.libraries.geo.mapcore.renderer.bf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instruction units count: 1069
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.pm.f.b(android.view.MotionEvent):boolean");
    }
}
