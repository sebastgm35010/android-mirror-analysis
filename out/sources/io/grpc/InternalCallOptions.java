package io.grpc;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class InternalCallOptions {
    private InternalCallOptions() {
    }

    public static Boolean getWaitForReady(CallOptions callOptions) {
        return callOptions.getWaitForReady();
    }
}
