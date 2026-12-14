package net.easyconn.carman.bridge;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface RotationBridgeInterface {

    public interface OnPhoneRotationChangedCallback {
        void onRotationChanged(int i7);
    }

    void addPhoneRotationChangedCallback(@NonNull Context context, @NonNull OnPhoneRotationChangedCallback onPhoneRotationChangedCallback);

    void removePhoneRotationChangedCallback(@NonNull OnPhoneRotationChangedCallback onPhoneRotationChangedCallback);
}
