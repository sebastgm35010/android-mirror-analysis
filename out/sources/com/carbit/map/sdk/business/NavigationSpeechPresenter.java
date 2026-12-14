package com.carbit.map.sdk.business;

import android.app.Application;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.voice.api.MapboxSpeechApi;
import com.mapbox.navigation.ui.voice.api.MapboxVoiceInstructionsPlayer;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.SpeechError;
import com.mapbox.navigation.ui.voice.model.SpeechValue;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002J\u0006\u0010\u001c\u001a\u00020\u0018R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0004R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/carbit/map/sdk/business/NavigationSpeechPresenter;", "", "supportVoiceLanguage", "", "(Z)V", "lastAnnouncementText", "", "speechApi", "Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;", "speechCallback", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/voice/model/SpeechError;", "Lcom/mapbox/navigation/ui/voice/model/SpeechValue;", "getSupportVoiceLanguage", "()Z", "setSupportVoiceLanguage", "voiceInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "voiceInstructionsPlayer", "Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "voiceInstructionsPlayerCallback", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "clearCache", "", "initResources", "play", "speechAnnouncement", "releaseResources", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationSpeechPresenter {

    @NotNull
    private static final String TAG = "NavigationSpeechPresenter";

    @Nullable
    private String lastAnnouncementText;
    private MapboxSpeechApi speechApi;
    private boolean supportVoiceLanguage;
    private MapboxVoiceInstructionsPlayer voiceInstructionsPlayer;

    @NotNull
    private final VoiceInstructionsObserver voiceInstructionsObserver = new VoiceInstructionsObserver() { // from class: com.carbit.map.sdk.business.k
        @Override // com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver
        public final void onNewVoiceInstructions(VoiceInstructions voiceInstructions) {
            NavigationSpeechPresenter.m1374voiceInstructionsObserver$lambda0(this.f1931a, voiceInstructions);
        }
    };

    @NotNull
    private final MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> speechCallback = new MapboxNavigationConsumer() { // from class: com.carbit.map.sdk.business.l
        @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
        public final void accept(Object obj) {
            NavigationSpeechPresenter.m1371speechCallback$lambda3(this.f1932a, (Expected) obj);
        }
    };

    @NotNull
    private final MapboxNavigationConsumer<SpeechAnnouncement> voiceInstructionsPlayerCallback = new MapboxNavigationConsumer() { // from class: com.carbit.map.sdk.business.m
        @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
        public final void accept(Object obj) {
            NavigationSpeechPresenter.m1375voiceInstructionsPlayerCallback$lambda4(this.f1933a, (SpeechAnnouncement) obj);
        }
    };

    public NavigationSpeechPresenter(boolean z6) {
        this.supportVoiceLanguage = z6;
    }

    private final void play(SpeechAnnouncement speechAnnouncement) {
        Unit unit;
        if (speechAnnouncement == null) {
            L.e(TAG, "speechAnnouncement is null");
            return;
        }
        L.d(TAG, Intrinsics.s("play -> ", speechAnnouncement.getAnnouncement()));
        if (TextUtils.equals(speechAnnouncement.getAnnouncement(), this.lastAnnouncementText)) {
            L.w(TAG, "ignore same tts text");
            return;
        }
        this.lastAnnouncementText = speechAnnouncement.getAnnouncement();
        Function1<String, Unit> navigationSpeechCallback = CarbitMapSDK.INSTANCE.getNavigationSpeechCallback();
        MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer = null;
        if (navigationSpeechCallback == null) {
            unit = null;
        } else {
            navigationSpeechCallback.invoke(speechAnnouncement.getAnnouncement());
            unit = Unit.f48771a;
        }
        if (unit == null) {
            MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer2 = this.voiceInstructionsPlayer;
            if (mapboxVoiceInstructionsPlayer2 == null) {
                Intrinsics.B("voiceInstructionsPlayer");
            } else {
                mapboxVoiceInstructionsPlayer = mapboxVoiceInstructionsPlayer2;
            }
            if (!getSupportVoiceLanguage()) {
                speechAnnouncement = new SpeechAnnouncement.Builder(speechAnnouncement.getAnnouncement()).build();
            }
            mapboxVoiceInstructionsPlayer.play(speechAnnouncement, this.voiceInstructionsPlayerCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: speechCallback$lambda-3, reason: not valid java name */
    public static final void m1371speechCallback$lambda3(final NavigationSpeechPresenter this$0, Expected expected) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(expected, "expected");
        if (MapSettingUtil.INSTANCE.getVoiceSwitch()) {
            expected.fold(new Expected.Transformer() { // from class: com.carbit.map.sdk.business.i
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return NavigationSpeechPresenter.m1372speechCallback$lambda3$lambda1(this.f1929a, (SpeechError) obj);
                }
            }, new Expected.Transformer() { // from class: com.carbit.map.sdk.business.j
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return NavigationSpeechPresenter.m1373speechCallback$lambda3$lambda2(this.f1930a, (SpeechValue) obj);
                }
            });
        } else {
            L.d(TAG, "voice switch is off");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: speechCallback$lambda-3$lambda-1, reason: not valid java name */
    public static final Unit m1372speechCallback$lambda3$lambda1(NavigationSpeechPresenter this$0, SpeechError error) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(error, "error");
        L.w(TAG, "speechCallback error");
        this$0.play(error.getFallback());
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: speechCallback$lambda-3$lambda-2, reason: not valid java name */
    public static final Unit m1373speechCallback$lambda3$lambda2(NavigationSpeechPresenter this$0, SpeechValue value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(value, "value");
        L.d(TAG, Intrinsics.s("speechCallback: ", value.getAnnouncement()));
        this$0.play(value.getAnnouncement());
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: voiceInstructionsObserver$lambda-0, reason: not valid java name */
    public static final void m1374voiceInstructionsObserver$lambda0(NavigationSpeechPresenter this$0, VoiceInstructions voiceInstructions) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(voiceInstructions, "voiceInstructions");
        MapboxSpeechApi mapboxSpeechApi = this$0.speechApi;
        if (mapboxSpeechApi == null) {
            Intrinsics.B("speechApi");
            mapboxSpeechApi = null;
        }
        mapboxSpeechApi.generate(voiceInstructions, this$0.speechCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: voiceInstructionsPlayerCallback$lambda-4, reason: not valid java name */
    public static final void m1375voiceInstructionsPlayerCallback$lambda4(NavigationSpeechPresenter this$0, SpeechAnnouncement value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(value, "value");
        MapboxSpeechApi mapboxSpeechApi = this$0.speechApi;
        if (mapboxSpeechApi == null) {
            Intrinsics.B("speechApi");
            mapboxSpeechApi = null;
        }
        mapboxSpeechApi.clean(value);
    }

    public final void clearCache() {
        MapboxSpeechApi mapboxSpeechApi = this.speechApi;
        MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer = null;
        if (mapboxSpeechApi == null) {
            Intrinsics.B("speechApi");
            mapboxSpeechApi = null;
        }
        mapboxSpeechApi.cancel();
        MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer2 = this.voiceInstructionsPlayer;
        if (mapboxVoiceInstructionsPlayer2 == null) {
            Intrinsics.B("voiceInstructionsPlayer");
        } else {
            mapboxVoiceInstructionsPlayer = mapboxVoiceInstructionsPlayer2;
        }
        mapboxVoiceInstructionsPlayer.clear();
    }

    public final boolean getSupportVoiceLanguage() {
        return this.supportVoiceLanguage;
    }

    public final void initResources() {
        Application app = Utils.getApp();
        Intrinsics.i(app, "getApp()");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        String mapboxAccessToken = carbitMapSDK.getMapboxAccessToken();
        String language = Locale.getDefault().getLanguage();
        Intrinsics.i(language, "getDefault().language");
        this.speechApi = new MapboxSpeechApi(app, mapboxAccessToken, language, null, 8, null);
        Application app2 = Utils.getApp();
        Intrinsics.i(app2, "getApp()");
        String mapboxAccessToken2 = carbitMapSDK.getMapboxAccessToken();
        String language2 = Locale.getDefault().getLanguage();
        Intrinsics.i(language2, "getDefault().language");
        this.voiceInstructionsPlayer = new MapboxVoiceInstructionsPlayer(app2, mapboxAccessToken2, language2, null, null, null, 56, null);
        NavigationPresenter.INSTANCE.setVoiceInstructionsObserverCallback(this.voiceInstructionsObserver);
    }

    public final void releaseResources() {
        MapboxSpeechApi mapboxSpeechApi = this.speechApi;
        if (mapboxSpeechApi == null) {
            Intrinsics.B("speechApi");
            mapboxSpeechApi = null;
        }
        mapboxSpeechApi.cancel();
        MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer = this.voiceInstructionsPlayer;
        if (mapboxVoiceInstructionsPlayer == null) {
            Intrinsics.B("voiceInstructionsPlayer");
            mapboxVoiceInstructionsPlayer = null;
        }
        mapboxVoiceInstructionsPlayer.shutdown();
        NavigationPresenter.INSTANCE.setVoiceInstructionsObserverCallback(null);
        this.lastAnnouncementText = null;
    }

    public final void setSupportVoiceLanguage(boolean z6) {
        this.supportVoiceLanguage = z6;
    }
}
