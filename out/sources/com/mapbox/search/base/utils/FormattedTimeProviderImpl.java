package com.mapbox.search.base.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/search/base/utils/FormattedTimeProviderImpl;", "Lcom/mapbox/search/base/utils/FormattedTimeProvider;", "timeProvider", "Lcom/mapbox/search/base/utils/TimeProvider;", "(Lcom/mapbox/search/base/utils/TimeProvider;)V", "currentTimeIso8601Formatted", "", "Companion", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FormattedTimeProviderImpl implements FormattedTimeProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final SimpleDateFormat ISO_8601_DATE_FORMATTER = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH);

    @NotNull
    private final TimeProvider timeProvider;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/utils/FormattedTimeProviderImpl$Companion;", "", "()V", "ISO_8601_DATE_FORMATTER", "Ljava/text/SimpleDateFormat;", "getISO_8601_DATE_FORMATTER", "()Ljava/text/SimpleDateFormat;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SimpleDateFormat getISO_8601_DATE_FORMATTER() {
            return FormattedTimeProviderImpl.ISO_8601_DATE_FORMATTER;
        }

        private Companion() {
        }
    }

    public FormattedTimeProviderImpl(@NotNull TimeProvider timeProvider) {
        Intrinsics.j(timeProvider, "timeProvider");
        this.timeProvider = timeProvider;
    }

    @Override // com.mapbox.search.base.utils.FormattedTimeProvider
    @NotNull
    public String currentTimeIso8601Formatted() {
        String str = ISO_8601_DATE_FORMATTER.format(new Date(this.timeProvider.currentTimeMillis()));
        Intrinsics.i(str, "ISO_8601_DATE_FORMATTER.format(Date(currentTime))");
        return str;
    }
}
