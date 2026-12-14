package com.mapbox.search.ui.utils.extenstion;

import android.text.TextUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\"\u0014\u0010\u0000\u001a\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0002¨\u0006\u0003"}, d2 = {"isLayoutDirectionLtr", "", "()Z", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocaleKt {
    public static final boolean isLayoutDirectionLtr() {
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault()");
        return TextUtils.getLayoutDirectionFromLocale(locale) == 0;
    }
}
