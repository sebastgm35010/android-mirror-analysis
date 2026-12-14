package com.google.android.libraries.navigation.internal.lg;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.q;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f28296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Bundle f28297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedList f28298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f28299d = new a(this);

    public static void l(FrameLayout frameLayout) {
        com.google.android.libraries.navigation.internal.ku.h hVar = com.google.android.libraries.navigation.internal.ku.h.f27870a;
        Context context = frameLayout.getContext();
        int iE = hVar.e(context);
        String strC = q.c(context, iE);
        String strB = q.b(context, iE);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentG = hVar.g(context, iE, null);
        if (intentG != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strB);
            linearLayout.addView(button);
            button.setOnClickListener(new e(context, intentG));
        }
    }

    private final void n(int i7) {
        while (!this.f28298c.isEmpty() && ((h) this.f28298c.getLast()).a() >= i7) {
            this.f28298c.removeLast();
        }
    }

    private final void o(@Nullable Bundle bundle, h hVar) {
        if (this.f28296a != null) {
            hVar.b();
            return;
        }
        if (this.f28298c == null) {
            this.f28298c = new LinkedList();
        }
        this.f28298c.add(hVar);
        if (bundle != null) {
            Bundle bundle2 = this.f28297b;
            if (bundle2 == null) {
                this.f28297b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        m(this.f28299d);
    }

    public final View a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        o(bundle, new d(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f28296a == null) {
            l(frameLayout);
        }
        return frameLayout;
    }

    public final void b(@Nullable Bundle bundle) {
        o(bundle, new c(this, bundle));
    }

    public final void c() {
        m mVar = this.f28296a;
        if (mVar != null) {
            mVar.c();
        } else {
            n(1);
        }
    }

    public final void d() {
        m mVar = this.f28296a;
        if (mVar != null) {
            mVar.d();
        } else {
            n(2);
        }
    }

    public final void e(Activity activity, Bundle bundle, @Nullable Bundle bundle2) {
        o(bundle2, new b(this, activity, bundle, bundle2));
    }

    public final void f() {
        m mVar = this.f28296a;
        if (mVar != null) {
            mVar.f();
        }
    }

    public final void g() {
        m mVar = this.f28296a;
        if (mVar != null) {
            mVar.g();
        } else {
            n(5);
        }
    }

    public final void h() {
        o(null, new g(this));
    }

    public final void i(Bundle bundle) {
        m mVar = this.f28296a;
        if (mVar != null) {
            mVar.i(bundle);
            return;
        }
        Bundle bundle2 = this.f28297b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public final void j() {
        o(null, new f(this));
    }

    public final void k() {
        m mVar = this.f28296a;
        if (mVar != null) {
            mVar.k();
        } else {
            n(4);
        }
    }

    protected abstract void m(a aVar);
}
