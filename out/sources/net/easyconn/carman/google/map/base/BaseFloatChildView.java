package net.easyconn.carman.google.map.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.maps.GoogleMap;
import g3.e;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseFloatChildView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f55323b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected Context f55324f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected View f55325g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected GoogleMap f55326h0;

    public BaseFloatChildView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void A() {
        L.d(C(), "onResume");
    }

    public void B() {
    }

    public abstract String C();

    @Nullable
    public String getFrom() {
        return null;
    }

    public abstract int getLayoutId();

    @Nullable
    public String getSearchKeywords() {
        return null;
    }

    public void getSuggestionResultError() {
    }

    public void getSuggestionResultSuccess() {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public boolean isRtl() {
        View view = this.f55325g0;
        return view != null && view.getLayoutDirection() == 1;
    }

    public void o() {
        setVisibility(8);
    }

    public void p() {
    }

    public abstract void q(Context context);

    public boolean r() {
        return !(getContext() instanceof Activity);
    }

    public void s(Bundle bundle) {
        L.d(C(), "onAdded");
    }

    public void setSplitMirror(boolean z6) {
        L.d("BaseFloatChildView", "setSplitMirror isStart = " + z6);
    }

    public boolean t() {
        e eVar = this.f55323b;
        if (eVar == null) {
            return true;
        }
        eVar.r(this);
        return true;
    }

    public void u(int i7) {
    }

    public void v() {
        L.d(C(), "onMapLoaded");
    }

    public void w() {
        L.d(C(), "onNavigationDestroy");
    }

    public void x() {
        L.d(C(), "onNavigatorReady");
    }

    public void y() {
        L.d(C(), "onPause");
    }

    public void z() {
        if (this.f55323b != null) {
            L.d(C(), "onRemoved, top view is: " + this.f55323b.j());
        }
    }

    public BaseFloatChildView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55324f0 = context;
        p();
        this.f55325g0 = View.inflate(context, getLayoutId(), this);
        q(context);
    }
}
