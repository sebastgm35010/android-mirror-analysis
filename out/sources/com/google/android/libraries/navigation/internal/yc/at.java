package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class at extends ae implements md {
    private static final long serialVersionUID = 7431625294878419160L;

    protected at(Map map) {
        super(map);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.md
    public final Set D(Object obj) {
        return (Set) super.d(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae
    public /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae
    public final /* synthetic */ Collection b() {
        return Collections.emptySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae, com.google.android.libraries.navigation.internal.yc.jz
    public final /* bridge */ /* synthetic */ Collection d(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae
    public Collection e(Collection collection) {
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae
    public Collection f(Object obj, Collection collection) {
        return new ac(this, obj, (Set) collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Set u() {
        return (Set) super.u();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Set c(Object obj) {
        return (Set) super.c(obj);
    }
}
