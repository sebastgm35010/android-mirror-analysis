package androidx.mediarouter.media;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaRouter.PrepareTransferNotifier f1570b;

    @Override // java.lang.Runnable
    public final void run() {
        this.f1570b.finishTransfer();
    }
}
