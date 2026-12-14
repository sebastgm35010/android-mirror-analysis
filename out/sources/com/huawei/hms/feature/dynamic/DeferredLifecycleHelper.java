package com.huawei.hms.feature.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
    public static final int STATUS_ONCREATED = 1;
    public static final int STATUS_ONCREATEVIEW = 2;
    public static final int STATUS_ONINFLATE = 0;
    public static final int STATUS_ONRESUME = 5;
    public static final int STATUS_ONSTART = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43102a = "DeferredLifecycleHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f43103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f43104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinkedList<a> f43105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnDelegateCreatedListener<T> f43106e = (OnDelegateCreatedListener<T>) new OnDelegateCreatedListener<T>() { // from class: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.1
        @Override // com.huawei.hms.feature.dynamic.OnDelegateCreatedListener
        public final void onDelegateCreated(T t6) {
            DeferredLifecycleHelper.this.f43103b = t6;
            Iterator it = DeferredLifecycleHelper.this.f43105d.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(DeferredLifecycleHelper.this.f43103b);
            }
            DeferredLifecycleHelper.this.f43105d.clear();
            DeferredLifecycleHelper.c(DeferredLifecycleHelper.this);
        }
    };

    interface a {
        int a();

        void a(LifecycleDelegate lifecycleDelegate);
    }

    static /* synthetic */ Bundle c(DeferredLifecycleHelper deferredLifecycleHelper) {
        deferredLifecycleHelper.f43104c = null;
        return null;
    }

    protected abstract void createDelegate(OnDelegateCreatedListener<T> onDelegateCreatedListener);

    public T getDelegate() {
        return this.f43103b;
    }

    public void onCreate(final Bundle bundle) {
        a(bundle, new a() { // from class: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.3
            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final int a() {
                return 1;
            }

            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final void a(LifecycleDelegate lifecycleDelegate) {
                Log.d(DeferredLifecycleHelper.f43102a, "IDelegateLifeCycleCall onCreate:");
                lifecycleDelegate.onCreate(bundle);
            }
        });
    }

    public View onCreateView(final LayoutInflater layoutInflater, final ViewGroup viewGroup, final Bundle bundle) {
        final FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        a(bundle, new a() { // from class: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.4
            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final int a() {
                return 2;
            }

            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final void a(LifecycleDelegate lifecycleDelegate) {
                frameLayout.removeAllViews();
                frameLayout.addView(DeferredLifecycleHelper.this.f43103b.onCreateView(layoutInflater, viewGroup, bundle));
            }
        });
        return frameLayout;
    }

    public void onDestroy() {
        T t6 = this.f43103b;
        if (t6 != null) {
            t6.onDestroy();
        } else {
            a(0);
        }
    }

    public void onDestroyView() {
        T t6 = this.f43103b;
        if (t6 != null) {
            t6.onDestroyView();
        } else {
            a(1);
        }
    }

    public void onInflate(final Activity activity, final Bundle bundle, final Bundle bundle2) {
        a(bundle2, new a() { // from class: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.2
            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final int a() {
                return 0;
            }

            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final void a(LifecycleDelegate lifecycleDelegate) {
                DeferredLifecycleHelper.this.f43103b.onInflate(activity, bundle, bundle2);
            }
        });
    }

    public void onLowMemory() {
        T t6 = this.f43103b;
        if (t6 != null) {
            t6.onLowMemory();
        }
    }

    public void onPause() {
        T t6 = this.f43103b;
        if (t6 != null) {
            t6.onPause();
        } else {
            a(5);
        }
    }

    public void onResume() {
        a((Bundle) null, new a() { // from class: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.6
            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final int a() {
                return 5;
            }

            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final void a(LifecycleDelegate lifecycleDelegate) {
                Log.d(DeferredLifecycleHelper.f43102a, "IDelegateLifeCycleCall onResume:");
                lifecycleDelegate.onResume();
            }
        });
    }

    public void onSaveInstanceState(Bundle bundle) {
        T t6 = this.f43103b;
        if (t6 != null) {
            t6.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.f43104c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void onStart() {
        a((Bundle) null, new a() { // from class: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.5
            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final int a() {
                return 4;
            }

            @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.a
            public final void a(LifecycleDelegate lifecycleDelegate) {
                Log.d(DeferredLifecycleHelper.f43102a, "IDelegateLifeCycleCall onStart:");
                lifecycleDelegate.onStart();
            }
        });
    }

    public void onStop() {
        T t6 = this.f43103b;
        if (t6 != null) {
            t6.onStop();
        } else {
            a(4);
        }
    }

    private void a(int i7) {
        while (!this.f43105d.isEmpty() && this.f43105d.getLast().a() >= i7) {
            this.f43105d.removeLast();
        }
    }

    private final void a(Bundle bundle, a aVar) {
        T t6 = this.f43103b;
        if (t6 != null) {
            aVar.a(t6);
            return;
        }
        if (this.f43105d == null) {
            this.f43105d = new LinkedList<>();
        }
        this.f43105d.add(aVar);
        if (bundle != null) {
            Bundle bundle2 = this.f43104c;
            if (bundle2 == null) {
                this.f43104c = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        createDelegate(this.f43106e);
    }
}
