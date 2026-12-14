package com.mapbox.maps.extension.localization;

import com.mapbox.maps.extension.style.StyleInterface;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¨\u0006\b"}, d2 = {"localizeLabels", "", "Lcom/mapbox/maps/extension/style/StyleInterface;", "locale", "Ljava/util/Locale;", "layerIds", "", "", "extension-localization_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class StyleInterfaceExtensionKt {
    @JvmOverloads
    public static final void localizeLabels(@NotNull StyleInterface styleInterface, @NotNull Locale locale) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(locale, "locale");
        localizeLabels$default(styleInterface, locale, null, 2, null);
    }

    public static /* synthetic */ void localizeLabels$default(StyleInterface styleInterface, Locale locale, List list, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            list = null;
        }
        localizeLabels(styleInterface, locale, list);
    }

    @JvmOverloads
    public static final void localizeLabels(@NotNull StyleInterface styleInterface, @NotNull Locale locale, @Nullable List<String> list) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(locale, "locale");
        LocalizationKt.setMapLanguage(locale, styleInterface, list);
    }
}
