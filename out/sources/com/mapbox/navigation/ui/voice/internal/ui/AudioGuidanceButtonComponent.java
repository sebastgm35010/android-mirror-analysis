package com.mapbox.navigation.ui.voice.internal.ui;

import android.view.View;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.utils.internal.Provider;
import com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance;
import com.mapbox.navigation.ui.voice.view.MapboxAudioGuidanceButton;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/ui/AudioGuidanceButtonComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "audioGuidanceButton", "Lcom/mapbox/navigation/ui/voice/view/MapboxAudioGuidanceButton;", "contractProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/voice/internal/ui/AudioComponentContract;", "(Lcom/mapbox/navigation/ui/voice/view/MapboxAudioGuidanceButton;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AudioGuidanceButtonComponent extends UIComponent {

    @NotNull
    private final MapboxAudioGuidanceButton audioGuidanceButton;

    @NotNull
    private final Provider<AudioComponentContract> contractProvider;

    public /* synthetic */ AudioGuidanceButtonComponent(MapboxAudioGuidanceButton mapboxAudioGuidanceButton, Provider provider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxAudioGuidanceButton, (i7 & 2) != 0 ? null : provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final AudioComponentContract m2299_init_$lambda0(AudioGuidanceButtonComponent this$0) {
        Intrinsics.j(this$0, "this$0");
        return new MapboxAudioComponentContract(this$0.getCoroutineScope(), MapboxAudioGuidance.INSTANCE.getRegisteredInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onAttached$lambda-3, reason: not valid java name */
    public static final void m2300onAttached$lambda3(AudioComponentContract contract, View view) {
        Intrinsics.j(contract, "$contract");
        if (((Boolean) contract.getIsMuted().getValue()).booleanValue()) {
            contract.unMute();
        } else {
            contract.mute();
        }
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        final AudioComponentContract audioComponentContract = this.contractProvider.get();
        i0 isMuted = audioComponentContract.getIsMuted();
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f48964b;
        l.d(getCoroutineScope(), emptyCoroutineContext, null, new AudioGuidanceButtonComponent$onAttached$$inlined$observe$default$1(isMuted, null, this), 2, null);
        l.d(getCoroutineScope(), emptyCoroutineContext, null, new AudioGuidanceButtonComponent$onAttached$$inlined$observe$default$2(audioComponentContract.isVisible(), null, this), 2, null);
        this.audioGuidanceButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.navigation.ui.voice.internal.ui.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioGuidanceButtonComponent.m2300onAttached$lambda3(audioComponentContract, view);
            }
        });
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        this.audioGuidanceButton.setOnClickListener(null);
    }

    public AudioGuidanceButtonComponent(@NotNull MapboxAudioGuidanceButton audioGuidanceButton, @Nullable Provider<AudioComponentContract> provider) {
        Intrinsics.j(audioGuidanceButton, "audioGuidanceButton");
        this.audioGuidanceButton = audioGuidanceButton;
        this.contractProvider = provider == null ? new Provider() { // from class: com.mapbox.navigation.ui.voice.internal.ui.b
            @Override // com.mapbox.navigation.ui.utils.internal.Provider
            public final Object get() {
                return AudioGuidanceButtonComponent.m2299_init_$lambda0(this.f45518a);
            }
        } : provider;
    }
}
