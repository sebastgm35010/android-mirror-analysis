package com.mapbox.search.base;

import com.mapbox.search.common.Language;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"defaultLocaleLanguage", "Lcom/mapbox/search/common/IsoLanguageCode;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class IsoLanguageKt {
    @NotNull
    public static final Language defaultLocaleLanguage() {
        String language = Locale.getDefault().getLanguage();
        Intrinsics.i(language, "getDefault().language");
        return new Language(language);
    }
}
