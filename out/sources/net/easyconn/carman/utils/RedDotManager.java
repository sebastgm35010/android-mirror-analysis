package net.easyconn.carman.utils;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class RedDotManager {
    private static volatile RedDotManager sInstance;

    @NonNull
    private final List<OnRedDotVisibilityListener> mListenerContainer = new ArrayList();

    @NonNull
    private final RedDotStorage mRedDotStorage = new RedDotStorage(net.easyconn.carman.common.base.x.a());

    public interface OnRedDotVisibilityListener {
        void onCheckVisibility(@NonNull RedDotStorage redDotStorage);
    }

    private RedDotManager() {
    }

    @NonNull
    public static RedDotManager getInstance() {
        if (sInstance == null) {
            synchronized (RedDotManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new RedDotManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static RedDotStorage getStorage() {
        return getInstance().mRedDotStorage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callback$0(RedDotStorage redDotStorage) {
        Iterator it = new ArrayList(this.mListenerContainer).iterator();
        while (it.hasNext()) {
            ((OnRedDotVisibilityListener) it.next()).onCheckVisibility(redDotStorage);
        }
    }

    public synchronized void addOnRedDotVisibilityListener(@NonNull OnRedDotVisibilityListener onRedDotVisibilityListener) {
        if (!this.mListenerContainer.contains(onRedDotVisibilityListener)) {
            this.mListenerContainer.add(onRedDotVisibilityListener);
            onRedDotVisibilityListener.onCheckVisibility(this.mRedDotStorage);
        }
    }

    void callback(@NonNull final RedDotStorage redDotStorage) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f57713b.lambda$callback$0(redDotStorage);
            }
        });
    }

    public synchronized void removeOnRedDotVisibilityListener(@NonNull OnRedDotVisibilityListener onRedDotVisibilityListener) {
        this.mListenerContainer.remove(onRedDotVisibilityListener);
    }
}
