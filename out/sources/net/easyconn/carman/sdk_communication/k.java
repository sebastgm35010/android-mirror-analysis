package net.easyconn.carman.sdk_communication;

/* JADX INFO: loaded from: classes8.dex */
public enum k {
    ECP_AUDIO_FORMAT_U8(0),
    ECP_AUDIO_FORMAT_S8(1),
    ECP_AUDIO_FORMAT_U16_LE(2),
    ECP_AUDIO_FORMAT_S16_LE(3),
    ECP_AUDIO_FORMAT_U16_BE(4),
    ECP_AUDIO_FORMAT_S16_BE(5),
    ECP_AUDIO_FORMAT_U24_LE(6),
    ECP_AUDIO_FORMAT_S24_LE(7),
    ECP_AUDIO_FORMAT_U24_BE(8),
    ECP_AUDIO_FORMAT_S24_BE(9),
    ECP_AUDIO_FORMAT_U32_LE(10),
    ECP_AUDIO_FORMAT_S32_LE(11),
    ECP_AUDIO_FORMAT_U32_BE(12),
    ECP_AUDIO_FORMAT_S32_BE(13),
    ECP_AUDIO_FORMAT_F32(14);

    public int val;

    k(int i7) {
        this.val = i7;
    }

    public static k a(int i7) throws Exception {
        if (i7 == 2) {
            return ECP_AUDIO_FORMAT_S16_LE;
        }
        if (i7 == 3) {
            return ECP_AUDIO_FORMAT_U8;
        }
        if (i7 == 4) {
            return ECP_AUDIO_FORMAT_F32;
        }
        throw new Exception("not support type:" + i7);
    }
}
