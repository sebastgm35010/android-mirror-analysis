package com.mapbox.navigation.base.internal.time;

import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"parseISO8601DateToLocalTimeOrNull", "Ljava/util/Date;", "date", "", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TimeParserKt {
    @Nullable
    public static final Date parseISO8601DateToLocalTimeOrNull(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            TypeAdapter adapter = new GsonBuilder().create().getAdapter(Date.class);
            StringBuilder sb = new StringBuilder();
            sb.append('\"');
            sb.append((Object) str);
            sb.append('\"');
            return (Date) adapter.fromJson(sb.toString());
        } catch (Throwable unused) {
            return null;
        }
    }
}
