package com.google.android.libraries.navigation.internal.hw;

import android.content.Context;
import java.text.DateFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTimeFormatter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeFormatter.kt\ncom/google/android/apps/gmm/shared/util/unitformatting/TimeFormatter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f26105a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateFormat f26106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f26107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f26108d;

    public o(Context context) {
        Intrinsics.j(context, "context");
        this.f26107c = n.a(context);
        this.f26108d = android.text.format.DateFormat.is24HourFormat(context);
        this.f26106b = android.text.format.DateFormat.getTimeFormat(context);
    }

    public final boolean a(Context context) {
        Intrinsics.j(context, "context");
        return Intrinsics.e(n.a(context), this.f26107c) && android.text.format.DateFormat.is24HourFormat(context) == this.f26108d;
    }
}
