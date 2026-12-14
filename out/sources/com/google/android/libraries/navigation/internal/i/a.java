package com.google.android.libraries.navigation.internal.i;

import android.media.audiofx.AudioEffect;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f26146a = j.e("com.google.android.libraries.navigation.internal.i.a");

    public static boolean a() {
        try {
            AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
            if (descriptorArrQueryEffects != null) {
                for (AudioEffect.Descriptor descriptor : descriptorArrQueryEffects) {
                    if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_LOUDNESS_ENHANCER)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            ((h) ((h) f26146a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(th)).F((char) 1)).o();
        }
        return false;
    }
}
