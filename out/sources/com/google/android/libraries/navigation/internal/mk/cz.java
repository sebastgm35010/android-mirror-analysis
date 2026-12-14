package com.google.android.libraries.navigation.internal.mk;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cz implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f28842a = new LinkedHashMap();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        er erVarO = er.o(this.f28842a.values());
        boolean zOnTouch = false;
        for (int i7 = 0; i7 < erVarO.size(); i7++) {
            zOnTouch |= ((View.OnTouchListener) erVarO.get(i7)).onTouch(view, motionEvent);
        }
        return zOnTouch;
    }
}
