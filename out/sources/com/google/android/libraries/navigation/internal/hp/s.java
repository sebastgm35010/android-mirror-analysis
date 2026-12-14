package com.google.android.libraries.navigation.internal.hp;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@JvmName(name = "RtlUtil")
@SourceDebugExtension({"SMAP\nrtlExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 rtlExtensions.kt\ncom/google/android/apps/gmm/shared/util/RtlUtil\n+ 2 Locale.kt\nandroidx/core/text/LocaleKt\n*L\n1#1,83:1\n62#1:85\n62#1:86\n28#2:84\n*S KotlinDebug\n*F\n+ 1 rtlExtensions.kt\ncom/google/android/apps/gmm/shared/util/RtlUtil\n*L\n57#1:85\n59#1:86\n21#1:84\n*E\n"})
public final class s {
    public static final boolean a(Context context) {
        Intrinsics.j(context, "<this>");
        Resources resources = context.getResources();
        Intrinsics.i(resources, "getResources(...)");
        return c(resources);
    }

    public static final boolean b(Configuration configuration) {
        Intrinsics.j(configuration, "<this>");
        return (configuration.screenLayout & PsExtractor.AUDIO_STREAM) == 128;
    }

    public static final boolean c(Resources resources) {
        Intrinsics.j(resources, "<this>");
        Configuration configuration = resources.getConfiguration();
        Intrinsics.i(configuration, "getConfiguration(...)");
        return b(configuration);
    }

    public static final boolean d(View view) {
        Intrinsics.j(view, "<this>");
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        return a(context);
    }
}
