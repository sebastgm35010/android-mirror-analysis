package com.google.android.libraries.navigation.internal.il;

import com.google.android.libraries.navigation.internal.aef.em;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26497a;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26497a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Object objOf = ((Boolean) this.f26497a.a()).booleanValue() ? com.google.android.libraries.navigation.internal.gk.s.f25040a : EnumSet.of(em.ENABLE_FEATURES, em.EXPERIMENT_ATTRIBUTION_MAP, em.LOGGING, em.MAPS_ACTIVITIES, em.PAINT_PARAMETERS, em.PARTNER_APPS, em.PHENOTYPE_MIGRATION, em.TRIGGER_EXPERIMENT_ID, em.VECTOR_MAPS);
        com.google.android.libraries.navigation.internal.ael.j.d(objOf);
        return objOf;
    }
}
