package com.google.android.libraries.navigation;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.google.android.libraries.navigation.internal.wf.ds;
import com.google.android.libraries.navigation.internal.wf.eh;
import com.google.android.libraries.navigation.internal.wf.ei;
import com.google.android.libraries.navigation.internal.wf.fg;

/* JADX INFO: loaded from: classes4.dex */
public class DirectionsListView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fg f5576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ds f5577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.to.r f5581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private eh f5582g;

    public DirectionsListView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.f5576a.g();
    }

    public final void b() {
        this.f5577b.aA();
    }

    @Override // android.view.View
    @UiThread
    public void onConfigurationChanged(Configuration configuration) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            if (this.f5576a != null) {
                this.f5577b.ax(configuration);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onCreate(Bundle bundle) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            if (this.f5578c) {
                com.google.android.libraries.navigation.internal.hp.m.b("Error: DirectionsListView.onCreate() was called twice!");
                return;
            }
            this.f5578c = true;
            this.f5582g = new e(this, bundle);
            ei.a().d(this.f5582g);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onDestroy() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            ei.a().e(this.f5582g);
            if (this.f5576a != null) {
                removeAllViews();
                this.f5577b.e();
            }
            this.f5578c = false;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onPause() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            fg fgVar = this.f5576a;
            if (fgVar != null) {
                fgVar.f();
            }
            this.f5580e = false;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onResume() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            if (this.f5580e) {
                com.google.android.libraries.navigation.internal.hp.m.b("Error: DirectionsListView.onResume() was called twice without any calls to onPause()!");
                return;
            }
            if (this.f5576a != null) {
                a();
            }
            this.f5580e = true;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onSaveInstanceState(Bundle bundle) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            ds dsVar = this.f5577b;
            if (dsVar != null) {
                dsVar.az(bundle);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onStart() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            if (this.f5579d) {
                com.google.android.libraries.navigation.internal.hp.m.b("Error: DirectionsListView.onStart() was called twice without any calls to onStop()!");
                return;
            }
            if (this.f5576a != null) {
                b();
            }
            this.f5579d = true;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onStop() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            if (this.f5576a != null) {
                this.f5577b.aB();
            }
            this.f5579d = false;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public DirectionsListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DirectionsListView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f5577b = new ds();
        this.f5578c = false;
        this.f5579d = false;
        this.f5580e = false;
        this.f5581f = new f(this);
    }
}
