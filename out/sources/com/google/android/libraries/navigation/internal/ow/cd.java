package com.google.android.libraries.navigation.internal.ow;

import android.view.KeyEvent;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cd implements View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f30497a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ov.u f30498b;

    public cd(com.google.android.libraries.navigation.internal.ov.u uVar) {
        this.f30498b = uVar;
        a(cc.PAN_UP, 19);
        a(cc.PAN_DOWN, 20);
        a(cc.PAN_RIGHT, 22);
        a(cc.PAN_LEFT, 21);
        a(cc.ZOOM_IN, 157, 70, 81);
        a(cc.ZOOM_OUT, 156, 69);
    }

    private final void a(cc ccVar, int... iArr) {
        for (int i7 : iArr) {
            this.f30497a.put(Integer.valueOf(i7), ccVar);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        this.f30498b.b();
        return false;
    }
}
