package net.easyconn.carman.utils;

import android.content.Context;
import android.media.AudioManager;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes8.dex */
public class VoiceBridgeUtils {
    private static final String TAG = "VoiceBridgeUtils";
    private static VoiceBridgeUtils sInstance;
    private AudioManager mAudioManager;

    public static VoiceBridgeUtils getImpl() {
        if (sInstance == null) {
            synchronized (VoiceBridgeUtils.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new VoiceBridgeUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public void addListener(Context context) {
        this.mAudioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public boolean isCalling() {
        StringBuilder sb = new StringBuilder();
        sb.append("isCalling: ");
        AudioManager audioManager = this.mAudioManager;
        sb.append(audioManager != null ? Integer.valueOf(audioManager.getMode()) : com.google.maps.android.BuildConfig.TRAVIS);
        L.d(TAG, sb.toString());
        AudioManager audioManager2 = this.mAudioManager;
        return audioManager2 != null && audioManager2.getMode() == 2;
    }
}
