package com.google.android.libraries.navigation.internal.qg;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f33631a;

    static {
        int[] iArr = new int[DataSource.values().length];
        f33631a = iArr;
        try {
            iArr[DataSource.REMOTE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f33631a[DataSource.MEMORY_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f33631a[DataSource.DATA_DISK_CACHE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f33631a[DataSource.RESOURCE_DISK_CACHE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
