package com.google.android.libraries.navigation.internal.oj;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes4.dex */
final class u implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public final /* bridge */ /* synthetic */ Object evaluate(float f7, Object obj, Object obj2) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) obj2;
        return f7 == 1.0f ? zVar : ((com.google.android.libraries.geo.mapcore.api.model.z) obj).B(zVar, f7);
    }
}
