package com.mapbox.bindgen;

import androidx.annotation.NonNull;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class Cleaner {
    private CleanerImpl impl = new CleanerImpl();

    private static class CleanerImpl implements Runnable {

        @NonNull
        private ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();

        @NonNull
        private Set<Finalizer> references = Collections.newSetFromMap(new ConcurrentHashMap());

        public void register(@NonNull Object obj, @NonNull Runnable runnable) {
            this.references.add(new Finalizer(obj, this.referenceQueue, runnable));
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.references.isEmpty()) {
                try {
                    Reference<? extends Object> referenceRemove = this.referenceQueue.remove(60000L);
                    if (referenceRemove != null) {
                        Finalizer finalizer = (Finalizer) referenceRemove;
                        finalizer.finalizeResources();
                        finalizer.clear();
                        this.references.remove(finalizer);
                    }
                } catch (InterruptedException unused) {
                }
            }
        }

        public void start() {
            Thread thread = new Thread(this);
            thread.setDaemon(true);
            thread.setPriority(8);
            thread.start();
        }
    }

    private static class Finalizer extends PhantomReference<Object> {

        @NonNull
        Runnable cleanable;

        public Finalizer(@NonNull Object obj, @NonNull ReferenceQueue<? super Object> referenceQueue, @NonNull Runnable runnable) {
            super(obj, referenceQueue);
            this.cleanable = runnable;
        }

        public void finalizeResources() {
            this.cleanable.run();
        }
    }

    private Cleaner() {
    }

    public static Cleaner create() {
        Cleaner cleaner = new Cleaner();
        cleaner.impl.register(cleaner, new Runnable() { // from class: com.mapbox.bindgen.a
            @Override // java.lang.Runnable
            public final void run() {
                Cleaner.lambda$create$0();
            }
        });
        cleaner.impl.start();
        return cleaner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$0() {
    }

    public void register(@NonNull Object obj, @NonNull Runnable runnable) {
        Objects.requireNonNull(obj, "obj");
        Objects.requireNonNull(runnable, "action");
        this.impl.register(obj, runnable);
    }
}
