package com.google.android.exoplayer2.mediacodec;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT = new MediaCodecSelector() { // from class: com.google.android.exoplayer2.mediacodec.g
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecSelector
        public final List getDecoderInfos(String str, boolean z6, boolean z7) {
            return MediaCodecUtil.getDecoderInfos(str, z6, z7);
        }
    };

    List<MediaCodecInfo> getDecoderInfos(String str, boolean z6, boolean z7) throws MediaCodecUtil.DecoderQueryException;
}
