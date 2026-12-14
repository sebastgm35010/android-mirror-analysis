package e6;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends RejectedExecutionException {
    public i() {
        super("Inline execution is prohibited for this request");
    }
}
