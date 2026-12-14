package com.mapbox.search.base.utils.extension;

import android.content.pm.PackageInfo;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"versionCodeCompat", "", "Landroid/content/pm/PackageInfo;", "getVersionCodeCompat", "(Landroid/content/pm/PackageInfo;)J", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PackageInfoKt {
    public static final long getVersionCodeCompat(@NotNull PackageInfo packageInfo) {
        Intrinsics.j(packageInfo, "<this>");
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }
}
