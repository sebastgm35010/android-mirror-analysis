package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
public final class dk implements cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cy f15219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f15221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15222d;

    public dk(cy cyVar, String str, Object[] objArr) {
        this.f15219a = cyVar;
        this.f15220b = str;
        this.f15221c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f15222d = cCharAt;
            return;
        }
        int i7 = cCharAt & 8191;
        int i8 = 1;
        int i9 = 13;
        while (true) {
            int i10 = i8 + 1;
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 < 55296) {
                this.f15222d = i7 | (cCharAt2 << i9);
                return;
            } else {
                i7 |= (cCharAt2 & 8191) << i9;
                i9 += 13;
                i8 = i10;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cv
    public final cy a() {
        return this.f15219a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cv
    public final boolean b() {
        return (this.f15222d & 2) == 2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cv
    public final int c() {
        int i7 = this.f15222d;
        if ((i7 & 1) != 0) {
            return 1;
        }
        return (i7 & 4) == 4 ? 3 : 2;
    }
}
