package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.VisibleForTesting;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class cy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final Comparator f7435a = new Comparator() { // from class: com.google.android.libraries.navigation.internal.aak.cx
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            cy cyVar = (cy) obj;
            cy cyVar2 = (cy) obj2;
            float f7 = cyVar.f7437c;
            float f8 = cyVar2.f7437c;
            if (f7 != f8) {
                return Float.compare(f8, f7);
            }
            int i7 = cyVar.f7438d;
            int i8 = cyVar2.f7438d;
            return i7 != i8 ? i8 - i7 : cyVar2.f7439e - cyVar.f7439e;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7439e;

    @VisibleForTesting
    public cy(String str, float f7, int i7, int i8) {
        this.f7436b = str;
        this.f7437c = f7;
        this.f7438d = i7;
        this.f7439e = i8;
    }
}
