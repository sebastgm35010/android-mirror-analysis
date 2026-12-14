package com.google.android.libraries.navigation.internal.mq;

import com.google.android.libraries.navigation.internal.ya.aa;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Collection f28997a;

    public c(Collection collection) {
        this.f28997a = collection;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean a(Object obj) {
        return Boolean.valueOf(this.f28997a.add(obj));
    }
}
