package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    @Nullable
    Bundle arguments;

    @NonNull
    ViewGroup mContainer;

    @NonNull
    g mHost;

    @NonNull
    View mView;

    @Nullable
    Bundle result;
    int requestCode = Integer.MAX_VALUE;
    int resultCode = Integer.MAX_VALUE;

    public abstract String TAG();

    public abstract int containerId();

    public void finish() {
        getLayerManager().C();
    }

    @Nullable
    public Bundle getArguments() {
        return this.arguments;
    }

    @NonNull
    public Rect getContainerSize() {
        Rect rect = new Rect();
        this.mContainer.getLocalVisibleRect(rect);
        return rect;
    }

    @NonNull
    public Context getContext() {
        return this.mHost.d();
    }

    public abstract y1.a getEnterAnim();

    public abstract y1.a getExitAnim();

    @Nullable
    public q getFragmentLayerManager() {
        return null;
    }

    public e getHost() {
        return this.mHost.e();
    }

    @NonNull
    public final q getLayerManager() {
        return this.mHost.f();
    }

    public abstract int getLayoutId();

    @NonNull
    public Resources getResources() {
        return getContext().getResources();
    }

    @NonNull
    public View getView() {
        return this.mView;
    }

    public void gone() {
        this.mView.setVisibility(8);
    }

    public boolean goneTop() {
        return true;
    }

    public void onActivityPause() {
    }

    public void onActivityResume() {
    }

    public void onActivityStart() {
    }

    public void onActivityStop() {
    }

    abstract void onAttach();

    public boolean onBackPressed() {
        return false;
    }

    abstract View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup);

    abstract void onDestroy();

    public void onLayerResult(int i7, int i8, @Nullable Bundle bundle) {
    }

    abstract void onPause();

    abstract void onPostCreate();

    abstract void onResume();

    public abstract void onSplitMirrorStart();

    public abstract void onSplitMirrorStartBegin();

    public abstract void onSplitMirrorStop();

    public abstract void onSplitMirrorStopBegin();

    abstract void onViewCreate(View view);

    public final void setResult(int i7) {
        setResult(i7, null);
    }

    public void visible() {
        this.mView.setVisibility(0);
    }

    public final void setResult(int i7, @Nullable Bundle bundle) {
        if (i7 == Integer.MAX_VALUE) {
            throw new RuntimeException("not use Integer.MAX_VAULE to requestCode");
        }
        this.resultCode = i7;
        this.result = bundle;
    }
}
