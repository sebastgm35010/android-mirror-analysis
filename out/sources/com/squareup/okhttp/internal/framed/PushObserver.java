package com.squareup.okhttp.internal.framed;

import java.io.IOException;
import java.util.List;
import okio.h;

/* JADX INFO: loaded from: classes7.dex */
public interface PushObserver {
    public static final PushObserver CANCEL = new PushObserver() { // from class: com.squareup.okhttp.internal.framed.PushObserver.1
        @Override // com.squareup.okhttp.internal.framed.PushObserver
        public boolean onData(int i7, h hVar, int i8, boolean z6) throws IOException {
            hVar.skip(i8);
            return true;
        }

        @Override // com.squareup.okhttp.internal.framed.PushObserver
        public boolean onHeaders(int i7, List<Header> list, boolean z6) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.framed.PushObserver
        public boolean onRequest(int i7, List<Header> list) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.framed.PushObserver
        public void onReset(int i7, ErrorCode errorCode) {
        }
    };

    boolean onData(int i7, h hVar, int i8, boolean z6) throws IOException;

    boolean onHeaders(int i7, List<Header> list, boolean z6);

    boolean onRequest(int i7, List<Header> list);

    void onReset(int i7, ErrorCode errorCode);
}
