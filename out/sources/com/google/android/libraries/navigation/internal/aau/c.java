package com.google.android.libraries.navigation.internal.aau;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8341a = new c();

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(@Nullable Object obj, @Nullable Object obj2) {
        b bVar = (b) obj;
        b bVar2 = (b) obj2;
        if (bVar == null && bVar2 == null) {
            return 0;
        }
        if (bVar != null) {
            if (bVar2 != null) {
                long j7 = bVar2.f8340c;
                long j8 = bVar.f8340c;
                if (j8 >= j7) {
                    if (j8 <= j7) {
                        return bVar.f8339b.compareTo(bVar2.f8339b);
                    }
                }
            }
            return 1;
        }
        return -1;
    }
}
