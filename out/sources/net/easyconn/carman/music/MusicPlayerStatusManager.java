package net.easyconn.carman.music;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.bridge.TRTCRoomBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.m;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MusicPlayerStatusManager {
    public static final String AUDIO_FOCUS_ASR = "ASR";
    public static final String AUDIO_FOCUS_IM_PLAY = "IMPlay";
    public static final String AUDIO_FOCUS_IM_RECORD = "IMRecord";
    public static final String AUDIO_FOCUS_TTS_PLAY = "TTSPlay";
    public static final String BC_PAUSE_MUSIC_WHEN_CAR_AUDIO_FOCUS_LOSS = "bc_pause_music_when_car_audio_focus_loss";
    public static final String BC_PAUSE_MUSIC_WHEN_CAR_CONTROL_CMD = "bc_pause_music_when_car_control_cmd";
    public static final String BC_PAUSE_MUSIC_WHEN_USB_MUSIC_SWITCH_BT = "bc_pause_music_when_usb_music_switch_bt";
    public static final String BC_WHEN_AUDIO_FOCUS_CHANGE = "bc_when_audio_focus_change";
    public static final String BC_WHEN_MUSIC_FOCUS_GAIN = "bc_when_music_focus_gain";
    public static final String BC_WHEN_SPEECH_CREATE = "bc_when_speech_create";
    public static final String BC_WHEN_SPEECH_DESTROY = "bc_when_speech_destroy";
    public static final String BC_WHEN_TTS_END = "bc_when_tts_destroy";
    public static final String BC_WHEN_TTS_START = "bc_when_tts_create";
    public static final String STATUS_CHANGE_AIDL = "QQAIDL";
    public static final String STATUS_CHANGE_ASR = "ASR";
    public static final String STATUS_CHANGE_AUDIOFOCUS = "AUDIOFOCUS_LOSS";
    public static final String STATUS_CHANGE_AUDIOFOCUS_GAIN = "AUDIOFOCUS_GAIN";
    public static final String STATUS_CHANGE_AUTO_PLAYING = "AUTO_PLAYING";
    public static final String STATUS_CHANGE_BT = "BT_MESG";
    public static final String STATUS_CHANGE_BTN_CLICK = "BTN_CLICK";
    public static final String STATUS_CHANGE_DELETE_NEXT_CLICK = "DELETE_NEXT_CLICK";
    public static final String STATUS_CHANGE_DELETE_NEXT_PAUSE_CLICK = "DELETE_NEXT_PAUSE_CLICK";
    public static final String STATUS_CHANGE_DELETE_STOP_CLICK = "DELETE_STOP_CLICK";
    public static final String STATUS_CHANGE_ECP_EVENT = "ECP_EVENT";
    public static final String STATUS_CHANGE_HTTP_ERROR = "HTTP_ERROR";
    public static final String STATUS_CHANGE_IM_MUSIC = "IM_MUSIC";
    public static final String STATUS_CHANGE_LOGOUT = "LOGOUT";
    public static final String STATUS_CHANGE_MOBILE_CANCEL = "MOBILE_CANCEL";
    public static final String STATUS_CHANGE_MUSIC_GAME = "GAME";
    public static final String STATUS_CHANGE_MUSIC_SEEK = "MUSIC_SEEK";
    public static final String STATUS_CHANGE_PXC_DISCONNECT = "PXC_DISCONNECT";
    public static final String STATUS_CHANGE_QPLAY = "QPLAY";
    public static final String STATUS_CHANGE_WRC_CLICK = "WRC_CLICK";
    public static final String TAG = "MusicPlayerStatusManager";

    @Nullable
    private static MusicPlayerStatusManager mInstance;
    private static String mLastChangeStatFrom;
    private static long mLastChangeStateTime;
    private static boolean mOriginalPlaying;
    private static boolean mQQMusicOriginalPlaying;

    @Nullable
    private AudioManager mAudioManager;
    private BroadcastReceiver mBroadcastReceiver;

    @Nullable
    private Context mContext;

    @RequiresApi(api = 26)
    private AudioFocusRequest mMusicAudioFocusRequest;
    private final b0 mPxcForCar;

    @RequiresApi(api = 26)
    private AudioFocusRequest mTTSAudioFocusRequest;

    @RequiresApi(api = 26)
    private AudioFocusRequest mVRAudioFocusRequest;
    private static final List<String> mFadeList = Collections.synchronizedList(new ArrayList());
    private static final List<String> mPauseList = Collections.synchronizedList(new ArrayList());
    private static final List<String> mMusicLockListForASR = Collections.synchronizedList(new ArrayList());
    private static final List<OnMusicFocusLossListener> onAudioFocusLossListeners = new ArrayList();
    private static final List<String> mMusicLockList = Collections.synchronizedList(new ArrayList());
    private final List<String> mAudioFocusList = Collections.synchronizedList(new ArrayList());
    private int mVRAudioFocusRequestHint = Integer.MAX_VALUE;
    private int mTTSAudioFocusRequestHint = Integer.MAX_VALUE;
    private int mMusicAudioFocusRequestHint = Integer.MAX_VALUE;
    private boolean isHoldTTSTransientMayDuckFocus = false;
    private final Intent mIntentSpeechCreate = new Intent(BC_WHEN_SPEECH_CREATE);

    @NonNull
    private final Intent mIntentSpeechDestroy = new Intent(BC_WHEN_SPEECH_DESTROY).putExtra("music_action", 0);
    private final Intent mIntentTTSStart = new Intent(BC_WHEN_TTS_START);

    @NonNull
    private Intent mIntentTTSEnd = new Intent(BC_WHEN_TTS_END).putExtra("music_action", 0);
    private final Intent mIntentAudioFocusChange = new Intent(BC_WHEN_AUDIO_FOCUS_CHANGE);

    @NonNull
    private final AudioManager.OnAudioFocusChangeListener mMusicFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: net.easyconn.carman.music.MusicPlayerStatusManager.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i7) {
            L.d(MusicPlayerStatusManager.TAG, "mMusicFocusListener onAudioFocusChange:" + i7 + ",mMusicAudioFocusRequestHint:" + MusicPlayerStatusManager.this.mMusicAudioFocusRequestHint);
            if (i7 == -1) {
                MusicPlayerStatusManager.this.mMusicAudioFocusRequestHint = Integer.MAX_VALUE;
                MusicPlayerStatusManager.this.onMusicFocusLoss();
            }
            MusicPlayerStatusManager.this.mIntentAudioFocusChange.putExtra("focusChange", i7);
            if (MusicPlayerStatusManager.this.mContext == null || MusicPlayerStatusManager.this.mBroadcastReceiver == null) {
                return;
            }
            MusicPlayerStatusManager.this.mBroadcastReceiver.onReceive(MusicPlayerStatusManager.this.mContext, MusicPlayerStatusManager.this.mIntentAudioFocusChange);
        }
    };

    @NonNull
    private final AudioManager.OnAudioFocusChangeListener mVRFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: net.easyconn.carman.music.MusicPlayerStatusManager.2
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i7) {
            L.d(MusicPlayerStatusManager.TAG, "mVRFocusListener onAudioFocusChange:" + i7 + ",mVRAudioFocusRequestHint:" + MusicPlayerStatusManager.this.mVRAudioFocusRequestHint);
        }
    };

    @NonNull
    private final AudioManager.OnAudioFocusChangeListener mTTSFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: net.easyconn.carman.music.b
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i7) {
            this.f56256b.lambda$new$1(i7);
        }
    };
    private final Intent mIntentMusicAudioFocus = new Intent(BC_WHEN_MUSIC_FOCUS_GAIN);

    public interface OnMusicFocusLossListener {
        boolean onMusicAudioFocusLoss();
    }

    private MusicPlayerStatusManager(@NonNull Context context) {
        this.mContext = context.getApplicationContext();
        this.mPxcForCar = h0.k(context).m();
    }

    @NonNull
    public static String dump() {
        StringBuilder sb = new StringBuilder();
        List<String> list = mMusicLockList;
        synchronized (list) {
            try {
                if (!list.isEmpty()) {
                    sb.append("Lock by [");
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(',');
                    }
                    sb.setLength(sb.length() - 1);
                    sb.append("]\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List<String> list2 = mPauseList;
        synchronized (list2) {
            try {
                if (!list2.isEmpty()) {
                    sb.append("Pause by [");
                    Iterator<String> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        sb.append(it2.next());
                        sb.append(',');
                    }
                    sb.setLength(sb.length() - 1);
                    sb.append("]\n");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        List<String> list3 = mFadeList;
        synchronized (list3) {
            try {
                if (!list3.isEmpty()) {
                    sb.append("Fadedown by [");
                    Iterator<String> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        sb.append(it3.next());
                        sb.append(',');
                    }
                    sb.setLength(sb.length() - 1);
                    sb.append("]\n");
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        sb.append("LastChangeState from:");
        sb.append(mLastChangeStatFrom);
        sb.append(" ,Playing: ");
        sb.append(mOriginalPlaying);
        sb.append("\n");
        return sb.toString();
    }

    @NonNull
    public static MusicPlayerStatusManager getInstance(@Nullable Context context) {
        Context context2;
        if (context == null) {
            context = x.a();
        }
        if (mInstance == null) {
            mInstance = new MusicPlayerStatusManager(context);
        }
        if (context != null) {
            mInstance.mContext = context.getApplicationContext();
        }
        MusicPlayerStatusManager musicPlayerStatusManager = mInstance;
        if (musicPlayerStatusManager.mAudioManager == null && (context2 = musicPlayerStatusManager.mContext) != null) {
            musicPlayerStatusManager.mAudioManager = (AudioManager) context2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        }
        return mInstance;
    }

    public static String getLastChangeStatFrom() {
        return mLastChangeStatFrom;
    }

    public static long getLastChangeStatTime() {
        return mLastChangeStateTime;
    }

    private boolean isBluetoothVoiceMusicMode(int i7) {
        return (BluetoothUtil.isBlueToothA2DPConnected() || BluetoothUtil.isBlueToothHeadsetConnected()) && BuildConfigBridge.getImpl().isSdk() && BuildConfigBridge.getImpl().supportBlueToothVoice() && BuildConfigBridge.getImpl().getSdkSpeechEngine() != -1 && i7 == 3;
    }

    public static boolean isLocked() {
        StringBuilder sb = new StringBuilder();
        sb.append("mMusicLockList is:");
        List<String> list = mMusicLockList;
        sb.append(list);
        L.d(TAG, sb.toString());
        return !list.isEmpty();
    }

    public static boolean isOriginalPlaying() {
        return mOriginalPlaying;
    }

    public static boolean isQQMusicOriginalPlaying() {
        return mQQMusicOriginalPlaying;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(int i7) {
        L.d(TAG, "mTTSFocusListener onAudioFocusChange:" + i7 + ",mTTSAudioFocusRequestHint:" + this.mTTSAudioFocusRequestHint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryReallyResume$0() {
        this.mBroadcastReceiver.onReceive(this.mContext, this.mIntentSpeechDestroy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMusicFocusLoss() {
        OnMusicFocusLossListener next;
        List<OnMusicFocusLossListener> list = onAudioFocusLossListeners;
        synchronized (list) {
            try {
                Iterator<OnMusicFocusLossListener> it = list.iterator();
                if (it.hasNext() && (next = it.next()) != null && next.onMusicAudioFocusLoss()) {
                    it.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void pauseMusicReallyBy(String str) {
        BroadcastReceiver broadcastReceiver;
        try {
            L.d(TAG, "PauseMusicReallyBy:" + str);
            m.a().b(str);
            List<String> list = mPauseList;
            synchronized (list) {
                try {
                    if (list.isEmpty()) {
                        list.add(str);
                        Context context = this.mContext;
                        if (context != null && (broadcastReceiver = this.mBroadcastReceiver) != null) {
                            broadcastReceiver.onReceive(context, this.mIntentSpeechCreate);
                        }
                    } else if (!list.contains(str)) {
                        list.add(str);
                        L.d(TAG, str + " add to pause list,list size:" + list.size());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void setMusicLockWhen(String str, boolean z6) {
        L.d(TAG, str + " set lock " + z6);
        List<String> list = mMusicLockList;
        synchronized (list) {
            try {
                if (!z6) {
                    list.remove(str);
                } else if (!list.contains(str)) {
                    list.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setMusicLockWhenSpeech(boolean z6) {
        setMusicLockWhen("SPEECH", z6);
    }

    public static boolean setOriginalPlaying(boolean z6, @Nullable String str) {
        return setOriginalPlaying(z6, str, false);
    }

    public static boolean setOriginalPlayingByQQMusic(boolean z6, @Nullable String str) {
        L.d(TAG, "setOriginalPlayingByQQMusic()  from == " + str);
        return setOriginalPlaying(z6, str, true);
    }

    public static void setmLastChangeStatFrom(String str) {
        mLastChangeStatFrom = str;
    }

    private synchronized void tryPause(String str) {
        try {
            List<String> list = mFadeList;
            synchronized (list) {
                try {
                    if (list.isEmpty()) {
                        list.add(str);
                        if (this.mContext != null && this.mBroadcastReceiver != null) {
                            this.mIntentTTSStart.putExtra("IsThirdTTS", list.contains("PauseType_ThirdTTS"));
                            this.mBroadcastReceiver.onReceive(this.mContext, this.mIntentTTSStart);
                        }
                    } else if (!list.contains(str)) {
                        list.add(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private synchronized void tryReallyResume(String str) {
        boolean z6;
        boolean zIsEmpty;
        L.d(TAG, "tryReallyResume:" + str);
        m.a().e(str);
        List<String> list = mPauseList;
        synchronized (list) {
            z6 = !list.isEmpty();
            list.remove(str);
            zIsEmpty = list.isEmpty();
        }
        if (zIsEmpty && z6 && this.mContext != null && this.mBroadcastReceiver != null) {
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.music.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56257b.lambda$tryReallyResume$0();
                }
            });
        }
    }

    public static void tryReset(String str) {
        if (STATUS_CHANGE_BTN_CLICK.equals(str) || STATUS_CHANGE_ECP_EVENT.equals(str) || "ASR".equals(str)) {
            L.d(TAG, "reset all state");
            List<String> list = mMusicLockList;
            synchronized (list) {
                list.remove("SPEECH");
            }
            List<String> list2 = mPauseList;
            synchronized (list2) {
                list2.clear();
            }
            List<String> list3 = mFadeList;
            synchronized (list3) {
                list3.clear();
            }
        }
    }

    private synchronized void tryResume(String str) {
        List<String> list = mFadeList;
        synchronized (list) {
            try {
                boolean zContains = list.contains("PauseType_ThirdTTS");
                boolean z6 = !list.isEmpty();
                list.remove(str);
                if (list.isEmpty() && z6 && this.mContext != null && this.mBroadcastReceiver != null) {
                    this.mIntentTTSEnd.putExtra("IsThirdTTS", zContains);
                    this.mBroadcastReceiver.onReceive(this.mContext, this.mIntentTTSEnd);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void abandonAudioFocusBySelf(int i7, @Nullable String str) {
        if (str != null) {
            this.mAudioFocusList.remove(str);
        }
        if (!this.mAudioFocusList.isEmpty() && i7 != 3) {
            L.e(TAG, "wait next abandon, mAudioFocusList is:" + this.mAudioFocusList);
            return;
        }
        L.d(TAG, "abandonAudioFocusBySelf Hint:" + i7 + ",mVRAudioFocusRequestHint:" + this.mVRAudioFocusRequestHint + ",mTTSAudioFocusRequestHint:" + this.mTTSAudioFocusRequestHint + ",mMusicAudioFocusRequestHint:" + this.mMusicAudioFocusRequestHint);
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            if (Build.VERSION.SDK_INT < 26) {
                if (mOriginalPlaying) {
                    return;
                }
                L.d(TAG, "abandonAudioFocusBySelf Hint:" + i7 + ",mVRAudioFocusRequestHint:" + this.mVRAudioFocusRequestHint + ",mTTSAudioFocusRequestHint:" + this.mTTSAudioFocusRequestHint + ",mMusicAudioFocusRequestHint:" + this.mMusicAudioFocusRequestHint);
                if (i7 == 2) {
                    this.mAudioManager.abandonAudioFocus(this.mMusicFocusListener);
                    this.mVRAudioFocusRequestHint = Integer.MAX_VALUE;
                    return;
                } else {
                    if (i7 == 3) {
                        this.isHoldTTSTransientMayDuckFocus = false;
                        this.mAudioManager.abandonAudioFocus(this.mMusicFocusListener);
                        this.mTTSAudioFocusRequestHint = Integer.MAX_VALUE;
                        return;
                    }
                    return;
                }
            }
            AudioFocusRequest audioFocusRequest = this.mVRAudioFocusRequest;
            if (audioFocusRequest != null && i7 == 2 && this.mVRAudioFocusRequestHint == i7) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
                this.mVRAudioFocusRequestHint = Integer.MAX_VALUE;
                L.d(TAG, "abandonAudioFocusBySelf Hint:" + i7 + ",mVRAudioFocusRequestHint:" + this.mVRAudioFocusRequestHint);
                return;
            }
            AudioFocusRequest audioFocusRequest2 = this.mTTSAudioFocusRequest;
            if (audioFocusRequest2 != null && i7 == 3 && this.mTTSAudioFocusRequestHint == i7) {
                this.isHoldTTSTransientMayDuckFocus = false;
                audioManager.abandonAudioFocusRequest(audioFocusRequest2);
                this.mTTSAudioFocusRequestHint = Integer.MAX_VALUE;
                L.d(TAG, "abandonAudioFocusBySelf Hint:" + i7 + ",mTTSAudioFocusRequestHint:" + this.mTTSAudioFocusRequestHint);
                return;
            }
            AudioFocusRequest audioFocusRequest3 = this.mMusicAudioFocusRequest;
            if (audioFocusRequest3 != null && i7 == 1 && this.mMusicAudioFocusRequestHint == i7) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest3);
                this.mMusicAudioFocusRequestHint = Integer.MAX_VALUE;
                L.d(TAG, "abandonAudioFocusBySelf Hint:" + i7 + ",mMusicAudioFocusRequestHint:" + this.mMusicAudioFocusRequestHint);
            }
        }
    }

    public void addOnMusicFocusLossListener(OnMusicFocusLossListener onMusicFocusLossListener) {
        List<OnMusicFocusLossListener> list = onAudioFocusLossListeners;
        synchronized (list) {
            if (onMusicFocusLossListener != null) {
                try {
                    list.add(onMusicFocusLossListener);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean canPlay() {
        return !mPauseList.contains("PauseType_PHONE");
    }

    public BroadcastReceiver getBroadcastReceiver() {
        return this.mBroadcastReceiver;
    }

    public boolean isHoldMusicLongFocus() {
        return this.mMusicAudioFocusRequestHint == 1;
    }

    public boolean isHoldTTSTransientMayDuckFocus() {
        return this.mTTSAudioFocusRequestHint == 3 && this.isHoldTTSTransientMayDuckFocus;
    }

    public boolean isPauseByAudioShortFocus() {
        return mPauseList.contains("AudioShortFocus");
    }

    public boolean isVoiceAsrLocked() {
        return !mMusicLockListForASR.isEmpty();
    }

    public void lockMusicByAsr(String str) {
        L.d(TAG, "lockMusicByAsr mFrom = " + str);
        if ("ASR".equals(str)) {
            List<String> list = mMusicLockListForASR;
            synchronized (list) {
                list.add(str);
            }
        }
    }

    public void pauseMusicBecauseCarControlCmd() {
        BroadcastReceiver broadcastReceiver = this.mBroadcastReceiver;
        if (broadcastReceiver != null) {
            broadcastReceiver.onReceive(this.mContext, new Intent(BC_PAUSE_MUSIC_WHEN_CAR_CONTROL_CMD));
        }
    }

    public void pauseMusicBecauseCarFocusLoss() {
        BroadcastReceiver broadcastReceiver = this.mBroadcastReceiver;
        if (broadcastReceiver != null) {
            broadcastReceiver.onReceive(this.mContext, new Intent(BC_PAUSE_MUSIC_WHEN_CAR_AUDIO_FOCUS_LOSS));
        }
    }

    public void pauseMusicBecauseUsbMusicSwitchBT() {
        BroadcastReceiver broadcastReceiver = this.mBroadcastReceiver;
        if (broadcastReceiver != null) {
            broadcastReceiver.onReceive(this.mContext, new Intent(BC_PAUSE_MUSIC_WHEN_USB_MUSIC_SWITCH_BT));
        }
    }

    public synchronized void pausePlayByASR() {
        if (!mPauseList.contains("PauseType_ASR")) {
            pauseMusicReallyBy("PauseType_ASR");
        }
    }

    public synchronized void pausePlayByASRTTS() {
        pauseMusicReallyBy("PauseType_ASR_TTS");
    }

    public void pausePlayByAudioShortFocus() {
        pauseMusicReallyBy("AudioShortFocus");
    }

    public synchronized void pausePlayByDialog() {
        pauseMusicReallyBy("PauseType_Dialog");
    }

    public synchronized void pausePlayByIM() {
        pauseMusicReallyBy("PauseType_IM");
        setMusicLockWhen("PauseType_IM", true);
    }

    public synchronized void pausePlayByPHONE() {
        pauseMusicReallyBy("PauseType_PHONE");
    }

    public synchronized void pausePlayByRecord() {
        pauseMusicReallyBy("PauseType_Record");
    }

    public synchronized void pausePlayByReversingCar() {
        pauseMusicReallyBy("ReversingCar");
    }

    public synchronized void pausePlayByTTS() {
        tryPause("PauseType_TTS");
    }

    public synchronized void pausePlayByThirdMusic() {
        pauseMusicReallyBy("PauseType_ThirdMusic");
    }

    public synchronized void pausePlayByThirdTTS() {
        tryPause("PauseType_ThirdTTS");
    }

    public void removeOnMusicFocusLossListener(OnMusicFocusLossListener onMusicFocusLossListener) {
        List<OnMusicFocusLossListener> list = onAudioFocusLossListeners;
        synchronized (list) {
            list.remove(onMusicFocusLossListener);
        }
    }

    public synchronized void requestAudioFocusBySelf(int i7, int i8, String str) {
        AudioManager audioManager;
        int iRequestAudioFocus;
        AudioManager audioManager2;
        AudioFocusRequest audioFocusRequest;
        AudioFocusRequest audioFocusRequest2;
        if (this.mPxcForCar.n0() && i8 == 3) {
            L.d(TAG, "drop audio focus request:" + i8);
            return;
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            if (this.mVRAudioFocusRequest == null && i8 == 2) {
                com.google.android.exoplayer2.j.a();
                this.mVRAudioFocusRequest = com.google.android.exoplayer2.h.a(i8).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).setLegacyStreamType(i7).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.mVRFocusListener).build();
            }
            if (this.mTTSAudioFocusRequest == null && i8 == 3) {
                com.google.android.exoplayer2.j.a();
                this.mTTSAudioFocusRequest = com.google.android.exoplayer2.h.a(i8).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(4).setLegacyStreamType(i7).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.mTTSFocusListener).build();
            }
        }
        if (i9 < 26 || (audioManager2 = this.mAudioManager) == null) {
            if (!mOriginalPlaying && (audioManager = this.mAudioManager) != null) {
                iRequestAudioFocus = audioManager.requestAudioFocus(this.mMusicFocusListener, i7, i8);
            }
            return;
        } else if (i8 == 2 && (audioFocusRequest2 = this.mVRAudioFocusRequest) != null) {
            iRequestAudioFocus = audioManager2.requestAudioFocus(audioFocusRequest2);
            if (iRequestAudioFocus == 1) {
                this.mVRAudioFocusRequestHint = i8;
            }
        } else if (i8 != 3 || (audioFocusRequest = this.mTTSAudioFocusRequest) == null) {
            iRequestAudioFocus = 0;
        } else {
            iRequestAudioFocus = audioManager2.requestAudioFocus(audioFocusRequest);
            if (iRequestAudioFocus == 1) {
                this.mTTSAudioFocusRequestHint = i8;
                this.isHoldTTSTransientMayDuckFocus = true;
            }
        }
        if (iRequestAudioFocus == 0) {
            L.e(TAG, "requestAudioFocusBySelf failed:" + i8);
        } else if (iRequestAudioFocus == 1) {
            L.d(TAG, "requestAudioFocusBySelf granted:" + i8);
            if (i8 == 2) {
                this.mVRAudioFocusRequestHint = i8;
            } else {
                this.mTTSAudioFocusRequestHint = i8;
                this.isHoldTTSTransientMayDuckFocus = true;
            }
        }
        L.d(TAG, "requestAudioFocusBySelf mAudioFocusRequestHint:mVRAudioFocusRequestHint:" + this.mVRAudioFocusRequestHint + ",mTTSAudioFocusRequestHint:" + this.mTTSAudioFocusRequestHint + ",mMusicAudioFocusRequestHint:" + this.mMusicAudioFocusRequestHint);
        if (i8 == 2 && !TextUtils.isEmpty(str) && !this.mAudioFocusList.contains(str)) {
            this.mAudioFocusList.add(str);
        }
    }

    public boolean requestMusicAudioFocus() {
        BroadcastReceiver broadcastReceiver;
        L.d(TAG, "start requestMusicAudioFocus mMusicAudioFocusRequestHint:" + this.mMusicAudioFocusRequestHint);
        if (this.mAudioManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26 && this.mMusicAudioFocusRequest == null) {
            this.mMusicAudioFocusRequest = com.google.android.exoplayer2.h.a(1).setWillPauseWhenDucked(false).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.mMusicFocusListener).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build()).build();
        }
        int i7 = 10;
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                break;
            }
            int mode = this.mAudioManager.getMode();
            if (mode == 0 || isBluetoothVoiceMusicMode(mode) || TRTCRoomBridge.getImpl().isInTRTCRoom()) {
                if ((Build.VERSION.SDK_INT >= 26 ? this.mAudioManager.requestAudioFocus(this.mMusicAudioFocusRequest) : this.mAudioManager.requestAudioFocus(this.mMusicFocusListener, 3, 1)) != 0) {
                    Context context = this.mContext;
                    if (context != null && (broadcastReceiver = this.mBroadcastReceiver) != null) {
                        broadcastReceiver.onReceive(context, this.mIntentMusicAudioFocus);
                    }
                    this.mMusicAudioFocusRequestHint = 1;
                    this.isHoldTTSTransientMayDuckFocus = false;
                    L.d(TAG, "end   requestMusicAudioFocus mMusicAudioFocusRequestHint:" + this.mMusicAudioFocusRequestHint);
                    break;
                }
                L.e(TAG, "requestMusicAudioFocus failed,try later");
                Thread.sleep(300L);
            } else {
                L.e(TAG, "Trying to get Audio Focus ,Mode IN :" + mode);
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
            }
            i7 = i8;
        }
        return true;
    }

    public synchronized void resumePlayByASR() {
        tryReallyResume("PauseType_ASR");
    }

    public synchronized void resumePlayByASRTTS() {
        tryReallyResume("PauseType_ASR_TTS");
    }

    public void resumePlayByAudioShortFocus() {
        tryReallyResume("AudioShortFocus");
    }

    public synchronized void resumePlayByDialog() {
        tryReallyResume("PauseType_Dialog");
    }

    public synchronized void resumePlayByIM() {
        setMusicLockWhen("PauseType_IM", false);
        tryReallyResume("PauseType_IM");
    }

    public synchronized void resumePlayByPHONE() {
        tryReallyResume("PauseType_PHONE");
    }

    public synchronized void resumePlayByRecord() {
        tryReallyResume("PauseType_Record");
    }

    public synchronized void resumePlayByReversingCar() {
        tryReallyResume("ReversingCar");
    }

    public synchronized void resumePlayByTTS() {
        tryResume("PauseType_TTS");
    }

    public synchronized void resumePlayByThirdMusic() {
        tryReallyResume("PauseType_ThirdMusic");
    }

    public synchronized void resumePlayByThirdTTS() {
        tryResume("PauseType_ThirdTTS");
    }

    public void setBroadcastReceiver(BroadcastReceiver broadcastReceiver) {
        this.mBroadcastReceiver = broadcastReceiver;
    }

    public void tryResetVoiceAsrLockState() {
        L.d(TAG, "tryResetVoiceAsrLockState");
        List<String> list = mMusicLockListForASR;
        synchronized (list) {
            list.clear();
        }
    }

    private static boolean setOriginalPlaying(boolean z6, @Nullable String str, boolean z7) {
        if (str == null || !(str.equalsIgnoreCase(STATUS_CHANGE_BTN_CLICK) || str.equalsIgnoreCase(STATUS_CHANGE_WRC_CLICK) || str.equalsIgnoreCase(STATUS_CHANGE_BT) || str.equalsIgnoreCase(STATUS_CHANGE_PXC_DISCONNECT) || str.equalsIgnoreCase("ASR") || str.equalsIgnoreCase(STATUS_CHANGE_IM_MUSIC) || str.equalsIgnoreCase(STATUS_CHANGE_AUDIOFOCUS) || str.equalsIgnoreCase(STATUS_CHANGE_AUDIOFOCUS_GAIN) || str.equalsIgnoreCase(STATUS_CHANGE_AUTO_PLAYING) || str.equalsIgnoreCase(STATUS_CHANGE_ECP_EVENT) || str.equalsIgnoreCase(STATUS_CHANGE_QPLAY) || str.equalsIgnoreCase(STATUS_CHANGE_HTTP_ERROR) || str.equalsIgnoreCase(STATUS_CHANGE_MOBILE_CANCEL) || str.equalsIgnoreCase(STATUS_CHANGE_MUSIC_SEEK) || str.equalsIgnoreCase(STATUS_CHANGE_MUSIC_GAME) || str.equalsIgnoreCase(STATUS_CHANGE_LOGOUT))) {
            L.d(TAG, "from:" + str + ",mOriginalPlaying:" + mOriginalPlaying);
            return false;
        }
        if (z7) {
            mQQMusicOriginalPlaying = z6;
            mOriginalPlaying = z6;
        } else {
            mOriginalPlaying = z6;
            mQQMusicOriginalPlaying = false;
        }
        mLastChangeStatFrom = str;
        mLastChangeStateTime = System.currentTimeMillis();
        L.d(TAG, "setOriginalPlaying from:" + str + ",mOriginalPlaying:" + mOriginalPlaying);
        m.a().d(mOriginalPlaying, str);
        return true;
    }
}
