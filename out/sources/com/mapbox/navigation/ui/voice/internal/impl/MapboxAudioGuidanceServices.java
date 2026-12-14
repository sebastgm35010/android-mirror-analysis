package com.mapbox.navigation.ui.voice.internal.impl;

import android.content.Context;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.utils.internal.Provider;
import com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner;
import com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner;
import com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate;
import com.mapbox.navigation.ui.voice.api.MapboxSpeechApi;
import com.mapbox.navigation.ui.voice.api.MapboxVoiceInstructionsPlayer;
import com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice;
import com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions;
import com.mapbox.navigation.ui.voice.options.MapboxSpeechApiOptions;
import com.mapbox.navigation.ui.voice.options.VoiceInstructionsPlayerOptions;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/impl/MapboxAudioGuidanceServices;", "", "()V", "<set-?>", "Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "voiceInstructionsPlayer", "getVoiceInstructionsPlayer", "()Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "configOwner", "Lcom/mapbox/navigation/ui/utils/internal/configuration/NavigationConfigOwner;", "context", "Landroid/content/Context;", "dataStoreOwner", "Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreOwner;", "getOrUpdateMapboxVoiceInstructionsPlayer", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", bc.N, "", "mapboxAudioGuidanceVoice", "Lcom/mapbox/navigation/ui/voice/internal/MapboxAudioGuidanceVoice;", "options", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "mapboxSpeechApi", "Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;", "mapboxVoiceInstructions", "Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxAudioGuidanceServices {

    @Nullable
    private MapboxVoiceInstructionsPlayer voiceInstructionsPlayer;

    @NotNull
    public final NavigationConfigOwner configOwner(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return new NavigationConfigOwner(context);
    }

    @NotNull
    public final NavigationDataStoreOwner dataStoreOwner(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return new NavigationDataStoreOwner(context);
    }

    @NotNull
    public final MapboxVoiceInstructionsPlayer getOrUpdateMapboxVoiceInstructionsPlayer(@NotNull MapboxNavigation mapboxNavigation, @NotNull String language) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(language, "language");
        MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer = this.voiceInstructionsPlayer;
        if (mapboxVoiceInstructionsPlayer == null) {
            mapboxVoiceInstructionsPlayer = null;
        } else {
            mapboxVoiceInstructionsPlayer.updateLanguage(language);
        }
        if (mapboxVoiceInstructionsPlayer != null) {
            return mapboxVoiceInstructionsPlayer;
        }
        MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer2 = new MapboxVoiceInstructionsPlayer(mapboxNavigation.getNavigationOptions().getApplicationContext(), language, (VoiceInstructionsPlayerOptions) null, (AsyncAudioFocusDelegate) null, (Provider) null, 28, (DefaultConstructorMarker) null);
        this.voiceInstructionsPlayer = mapboxVoiceInstructionsPlayer2;
        return mapboxVoiceInstructionsPlayer2;
    }

    @Nullable
    public final MapboxVoiceInstructionsPlayer getVoiceInstructionsPlayer() {
        return this.voiceInstructionsPlayer;
    }

    @NotNull
    public final MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice(@NotNull MapboxNavigation mapboxNavigation, @NotNull String language, @NotNull MapboxSpeechApiOptions options) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        return new MapboxAudioGuidanceVoice(mapboxSpeechApi(mapboxNavigation, language, options), getOrUpdateMapboxVoiceInstructionsPlayer(mapboxNavigation, language));
    }

    @NotNull
    public final MapboxSpeechApi mapboxSpeechApi(@NotNull MapboxNavigation mapboxNavigation, @NotNull String language, @NotNull MapboxSpeechApiOptions options) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        Context applicationContext = mapboxNavigation.getNavigationOptions().getApplicationContext();
        String accessToken = mapboxNavigation.getNavigationOptions().getAccessToken();
        Intrinsics.g(accessToken);
        return new MapboxSpeechApi(applicationContext, accessToken, language, options);
    }

    @NotNull
    public final MapboxVoiceInstructions mapboxVoiceInstructions() {
        return new MapboxVoiceInstructions();
    }
}
