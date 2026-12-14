package com.google.android.libraries.geo.navcore.ui.header.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.ac;
import com.google.android.libraries.navigation.internal.mp.w;

/* JADX INFO: loaded from: classes4.dex */
public final class ManeuverImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bo.d.a f5415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5416b;

    public ManeuverImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5416b = -1;
    }

    public static w a(dd ddVar) {
        return new ac(b.MANEUVER, ddVar, a.f5453a);
    }

    public static w b(dd ddVar) {
        return new ac(b.MANEUVER_COLOR, ddVar, a.f5453a);
    }

    private final void c() {
        com.google.android.libraries.navigation.internal.bo.d.a aVar = this.f5415a;
        if (aVar == null) {
            setImageDrawable(null);
        } else {
            setImageDrawable(com.google.android.libraries.navigation.internal.bo.d.d(aVar, this.f5416b));
        }
    }

    public final void setColor(@ColorInt int i7) {
        this.f5416b = i7;
        c();
    }

    public final void setManeuver(com.google.android.libraries.navigation.internal.bo.d.a aVar) {
        this.f5415a = aVar;
        c();
    }
}
