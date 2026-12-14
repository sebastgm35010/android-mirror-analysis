package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsc {
    public static final /* synthetic */ int zza = 0;
    private static final zzob zzb = zzob.zzn("http", "https", "mailto", "ftp");
    private static final zzob zzc = zzob.zzp("audio/3gpp2", MimeTypes.AUDIO_AMR_NB, "audio/aac", MimeTypes.AUDIO_MIDI, "audio/mp3", MimeTypes.AUDIO_MP4, MimeTypes.AUDIO_MPEG, "audio/oga", MimeTypes.AUDIO_OGG, MimeTypes.AUDIO_OPUS, "audio/x-m4a", MimeTypes.AUDIO_MATROSKA, "audio/x-wav", MimeTypes.AUDIO_WAV, MimeTypes.AUDIO_WEBM, "image/bmp", "image/gif", MimeTypes.IMAGE_JPEG, "image/jpg", "image/png", "image/svg+xml", "image/tiff", "image/webp", "image/x-icon", MimeTypes.VIDEO_MPEG, MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_OGG, MimeTypes.VIDEO_WEBM, MimeTypes.VIDEO_MATROSKA, "font/ttf");
    private static final zzob zzd = zzob.zzk();

    public static zzsb zza(String str, zzsb zzsbVar) {
        char cCharAt;
        int i7;
        char cCharAt2;
        char cCharAt3;
        zzob zzobVar = zzd;
        String strZza = zzlu.zza(str);
        zzox it = zzb.iterator();
        while (it.hasNext()) {
            if (strZza.startsWith(String.valueOf((String) it.next()).concat(":"))) {
                return new zzsb(str);
            }
        }
        if (!strZza.startsWith("data:")) {
            Iterator it2 = zzobVar.iterator();
            while (it2.hasNext()) {
                if (strZza.startsWith(String.valueOf(zzlu.zza(((zzry) it2.next()).name()).replace('_', '-')).concat(":"))) {
                    return new zzsb(str);
                }
            }
            for (int i8 = 0; i8 < str.length() && (cCharAt = str.charAt(i8)) != '#' && cCharAt != '/'; i8++) {
                if (cCharAt == ':') {
                    return zzsbVar;
                }
                if (cCharAt == '?') {
                    break;
                }
            }
            return new zzsb(str);
        }
        String strZza2 = zzlu.zza(str);
        if (strZza2.startsWith("data:") && strZza2.length() > 5) {
            int i9 = 5;
            while (i9 < strZza2.length() && (cCharAt3 = strZza2.charAt(i9)) != ';' && cCharAt3 != ',') {
                i9++;
            }
            if (zzc.contains(strZza2.substring(5, i9)) && strZza2.startsWith(";base64,", i9) && (i7 = i9 + 8) < strZza2.length()) {
                while (i7 < strZza2.length() && (cCharAt2 = strZza2.charAt(i7)) != '=') {
                    if ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || ((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '/')) {
                        i7++;
                    }
                }
                while (i7 < strZza2.length()) {
                    if (strZza2.charAt(i7) == '=') {
                        i7++;
                    }
                }
                return new zzsb(str);
            }
        }
        return zzsbVar;
    }
}
