package com.mapbox.navigation.ui.tripprogress.model;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import com.mapbox.navigation.base.internal.time.TimeFormatter;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/TimeRemainingFormatter;", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "", "Landroid/text/SpannableString;", "context", "Landroid/content/Context;", "locale", "Ljava/util/Locale;", "(Landroid/content/Context;Ljava/util/Locale;)V", "appContext", "getLocale", "()Ljava/util/Locale;", "setLocale", "(Ljava/util/Locale;)V", "format", "update", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TimeRemainingFormatter implements ValueFormatter<Double, SpannableString> {

    @NotNull
    private final Context appContext;

    @Nullable
    private Locale locale;

    public TimeRemainingFormatter(@NotNull Context context, @Nullable Locale locale) {
        Intrinsics.j(context, "context");
        this.locale = locale;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.i(applicationContext, "context.applicationContext");
        this.appContext = applicationContext;
    }

    @Override // com.mapbox.navigation.ui.base.formatter.ValueFormatter
    public /* bridge */ /* synthetic */ SpannableString format(Double d7) {
        return format(d7.doubleValue());
    }

    @Nullable
    public final Locale getLocale() {
        return this.locale;
    }

    public final void setLocale(@Nullable Locale locale) {
        this.locale = locale;
    }

    @NotNull
    public SpannableString format(double update) {
        SpannableStringBuilder timeRemaining = TimeFormatter.formatTimeRemaining(this.appContext, update, this.locale);
        int iZ = -1;
        if (StringsKt__StringsKt.J0(timeRemaining, "<", false, 2, null)) {
            int length = timeRemaining.length();
            for (int i7 = 0; i7 < length; i7++) {
                if (timeRemaining.charAt(i7) == ' ') {
                    iZ = i7;
                    break;
                }
            }
            iZ = StringsKt__StringsKt.Z(timeRemaining, ' ', iZ + 1, false, 4, null);
        } else {
            int length2 = timeRemaining.length();
            for (int i8 = 0; i8 < length2; i8++) {
                if (timeRemaining.charAt(i8) == ' ') {
                    iZ = i8;
                    break;
                }
            }
        }
        int iZ2 = StringsKt__StringsKt.Z(StringsKt__StringsKt.Y0(timeRemaining), ' ', iZ + 1, false, 4, null);
        int i9 = iZ2 + 1;
        int iZ3 = StringsKt__StringsKt.Z(StringsKt__StringsKt.Y0(timeRemaining), ' ', i9, false, 4, null);
        timeRemaining.setSpan(new RelativeSizeSpan(2.0f), 0, iZ, 33);
        if (iZ2 > 0 && iZ3 > 0) {
            timeRemaining.setSpan(new RelativeSizeSpan(2.0f), i9, iZ3, 33);
        }
        return new SpannableString(StringsKt__StringsKt.Y0(timeRemaining));
    }

    public /* synthetic */ TimeRemainingFormatter(Context context, Locale locale, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : locale);
    }
}
