package net.easyconn.carman.bridge;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface OpenMirrorAppBridgeInterface {
    public static final String KEY_FLOATING_MIRROR = "key_floating_mirror";

    public interface OnAppStatusCallback {
        void onMirrorAppLaunch(@NonNull String str);

        void onMirrorStatusChange(@NonNull int i7);

        void onTwinSpaceAppLaunch(@NonNull String str);
    }

    public interface OnFailCallback {
        void onFail();
    }

    void callbackMirrorStatusChange(int i7);

    void callbackTwinSpaceAppLaunch(@NonNull String str);

    void checkShowMirrorControlToast();

    boolean isFloatMirror();

    boolean isMoveToBackWhenMirrorMode();

    void openFloatMirror(Context context);

    void openMirror(Context context);

    void openMirror(Context context, OnFailCallback onFailCallback);

    void openMirrorApp(Context context, String str, @Nullable String str2, @Nullable Uri uri);

    void removeMirrorReqeustRunnable(boolean z6);

    void saveAndSyncFloatMirrorState(Context context, boolean z6);

    void setAppStatusCallback(@Nullable OnAppStatusCallback onAppStatusCallback);

    void setFloatMirror(boolean z6);

    void setMoveToBackWhenMirrorMode(boolean z6);

    void setShowMirrorControlToast(boolean z6);

    void status(String str);

    void toPhoneLauncher();
}
