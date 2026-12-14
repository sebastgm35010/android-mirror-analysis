package net.easyconn.carman.sdk_communication;

/* JADX INFO: loaded from: classes8.dex */
public enum l {
    ECP_AUDIO_TYPE_TTS(1),
    ECP_AUDIO_TYPE_VR(2),
    ECP_AUDIO_TYPE_IM(3),
    ECP_AUDIO_TYPE_MUSIC(4);

    private int val;

    l(int i7) {
        this.val = i7;
    }

    public static l a(int i7) {
        l lVar = ECP_AUDIO_TYPE_TTS;
        if (i7 == lVar.val) {
            return lVar;
        }
        l lVar2 = ECP_AUDIO_TYPE_VR;
        if (i7 == lVar2.val) {
            return lVar2;
        }
        l lVar3 = ECP_AUDIO_TYPE_IM;
        if (i7 == lVar3.val) {
            return lVar3;
        }
        l lVar4 = ECP_AUDIO_TYPE_MUSIC;
        if (i7 == lVar4.val) {
            return lVar4;
        }
        return null;
    }

    public int f() {
        return this.val;
    }
}
