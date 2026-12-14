package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import com.mapbox.navigation.core.internal.accounts.MapboxNavigationAccounts;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderFactory;
import com.mapbox.navigation.ui.voice.options.MapboxSpeechApiOptions;
import com.umeng.analytics.pro.bc;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceApiProvider;", "", "()V", "MAPBOX_INSTRUCTIONS_CACHE", "", "retrieveMapboxVoiceApi", "Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceApi;", "context", "Landroid/content/Context;", "accessToken", bc.N, "options", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VoiceApiProvider {

    @NotNull
    public static final VoiceApiProvider INSTANCE = new VoiceApiProvider();

    @NotNull
    private static final String MAPBOX_INSTRUCTIONS_CACHE = "mapbox_instructions_cache";

    private VoiceApiProvider() {
    }

    @NotNull
    public final MapboxVoiceApi retrieveMapboxVoiceApi(@NotNull Context context, @NotNull String accessToken, @NotNull String language, @NotNull MapboxSpeechApiOptions options) {
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        return new MapboxVoiceApi(new MapboxSpeechProvider(accessToken, language, MapboxNavigationAccounts.INSTANCE, options, ResourceLoaderFactory.INSTANCE.getInstance()), new MapboxSpeechFileProvider(new File(context.getApplicationContext().getCacheDir(), MAPBOX_INSTRUCTIONS_CACHE)));
    }
}
