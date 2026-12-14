package com.google.android.libraries.navigation.internal.dx;

import android.animation.TypeEvaluator;
import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
final class c implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public final /* synthetic */ Object evaluate(float f7, Object obj, Object obj2) {
        return ((z) obj).B((z) obj2, f7);
    }
}
