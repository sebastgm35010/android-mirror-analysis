package com.mapbox.core.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.core.constants.Constants;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class ApiCallHelper {
    private static final String ONLY_PRINTABLE_CHARS = "[^\\p{ASCII}]";

    private ApiCallHelper() {
    }

    public static String getHeaderUserAgent(@Nullable String str) {
        String property = System.getProperty("os.name");
        String property2 = System.getProperty("os.version");
        String property3 = System.getProperty("os.arch");
        return (TextUtils.isEmpty(property) || TextUtils.isEmpty(property2) || TextUtils.isEmpty(property3)) ? Constants.HEADER_USER_AGENT : getHeaderUserAgent(str, property, property2, property3);
    }

    public static String getHeaderUserAgent(@Nullable String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        String strReplaceAll = str2.replaceAll(ONLY_PRINTABLE_CHARS, "");
        String strReplaceAll2 = str3.replaceAll(ONLY_PRINTABLE_CHARS, "");
        String strReplaceAll3 = str4.replaceAll(ONLY_PRINTABLE_CHARS, "");
        Locale locale = Locale.US;
        String str5 = String.format(locale, "%s %s/%s (%s)", Constants.HEADER_USER_AGENT, strReplaceAll, strReplaceAll2, strReplaceAll3);
        return TextUtils.isEmpty(str) ? str5 : String.format(locale, "%s %s", str, str5);
    }
}
