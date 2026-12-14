package io.grpc.okhttp.internal.framed;

import io.grpc.okhttp.internal.Protocol;
import okio.g;
import okio.h;

/* JADX INFO: loaded from: classes7.dex */
public interface Variant {
    Protocol getProtocol();

    FrameReader newReader(h hVar, boolean z6);

    FrameWriter newWriter(g gVar, boolean z6);
}
