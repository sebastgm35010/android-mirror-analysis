package com.mapbox.navigation.base.internal.extensions;

import android.content.Context;
import android.os.LocaleList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, d2 = {"inferDeviceLanguage", "", "Landroid/content/Context;", "inferDeviceLocale", "Ljava/util/Locale;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "ContextEx")
public final class ContextEx {
    @NotNull
    public static final String inferDeviceLanguage(@NotNull Context context) {
        Intrinsics.j(context, "<this>");
        String language = inferDeviceLocale(context).getLanguage();
        Intrinsics.i(language, "inferDeviceLocale().language");
        return language;
    }

    @NotNull
    public static final Locale inferDeviceLocale(@NotNull Context context) {
        Intrinsics.j(context, "<this>");
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        Intrinsics.i(locales, "this.resources.configuration.locales");
        Locale locale = (locales.isEmpty() || locales.get(0) == null) ? Locale.getDefault() : locales.get(0);
        Intrinsics.i(locale, "{\n        val locales = …Default()\n        }\n    }");
        return locale;
    }
}
