package com.easyconn.epsdk;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface IEPVideoSource {
    int onCapture(ByteBuffer byteBuffer, int i7);

    void onRequestForceKeyFrame();

    int onStart(int i7, int i8, int i9);

    void onStop();

    void onVideoConfig(EPTypes.EPMirrorConfig ePMirrorConfig);
}
