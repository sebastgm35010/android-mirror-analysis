package com.mapbox.search.base.utils.extension;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isLandscape", "", "Landroid/content/Context;", "(Landroid/content/Context;)Z", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ContextKt {
    public static final boolean isLandscape(@NotNull Context context) {
        Intrinsics.j(context, "<this>");
        return context.getResources().getConfiguration().orientation == 2;
    }
}
