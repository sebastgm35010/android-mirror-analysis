package com.google.android.libraries.navigation.internal.hb;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25736a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.hb.u");

    public static final URL a() {
        try {
            URL url = new URL("https://www.google.com/maps/vt");
            if (!"https".equals(url.getProtocol())) {
                ((com.google.android.libraries.navigation.internal.ye.h) f25736a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(TypedValues.MotionType.TYPE_EASING)).s("Paint server URL should be an https URL: %s", "https://www.google.com/maps/vt");
            }
            return url;
        } catch (MalformedURLException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) f25736a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(TypedValues.MotionType.TYPE_QUANTIZE_MOTION_PHASE)).s("Invalid paint service address: %s", "https://www.google.com/maps/vt");
            throw new IllegalArgumentException(e7);
        }
    }
}
