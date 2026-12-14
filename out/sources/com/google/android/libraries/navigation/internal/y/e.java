package com.google.android.libraries.navigation.internal.y;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.mk.ad;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mp.k;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.mp.w;
import com.google.android.libraries.navigation.internal.mu.bf;
import com.google.android.libraries.navigation.internal.mu.bh;
import com.google.android.libraries.navigation.internal.w.f;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f39425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f39426b;

    static {
        Typeface typeface = ad.f28714e;
        new bf(R.id.BOTTOM_END, typeface);
        Typeface typeface2 = ad.f28713d;
        f39425a = new bf(R.id.BaseQuickAdapter_dragging_support, typeface2);
        f39426b = new bf(R.id.BaseQuickAdapter_viewholder_support, typeface);
        new bf(R.id.CTRL, typeface2);
    }

    public static k a() {
        return new k(new m[]{ah.ah(1), ah.aE(Boolean.TRUE), ah.A(TextUtils.TruncateAt.END)});
    }

    public static w b() {
        return ah.aM(Integer.valueOf(R.string.challenge_response_label));
    }

    public static w c() {
        return ah.aM(Integer.valueOf(R.string.change_app_notify));
    }

    public static w d() {
        return ah.aM(Integer.valueOf(R.string.change_google_map));
    }

    public static w e() {
        return ah.aM(Integer.valueOf(R.string.change_mapbox_map));
    }

    public static w f() {
        return ah.aO(b.g());
    }

    public static w g() {
        return ah.aM(Integer.valueOf(R.string.close));
    }

    public static w h() {
        return ah.aM(Integer.valueOf(R.string.common_google_play_services_enable_text));
    }

    public static w i() {
        return ah.aM(Integer.valueOf(f.mod_text_appearance_headline7));
    }

    public static w j() {
        return ah.aO(new com.google.android.libraries.navigation.internal.aj.a(a.j(), a.i()));
    }

    public static w k() {
        return ah.aO(new com.google.android.libraries.navigation.internal.aj.a(a.n(), a.r()));
    }

    public static w l() {
        return ah.aM(Integer.valueOf(R.string.common_google_play_services_update_button));
    }

    public static w m() {
        return ah.aM(Integer.valueOf(R.string.common_google_play_services_update_text));
    }
}
