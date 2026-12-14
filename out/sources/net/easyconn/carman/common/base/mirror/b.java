package net.easyconn.carman.common.base.mirror;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends f {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        ViewGroup viewGroup;
        if (!this.mView.isAttachedToWindow() || (viewGroup = (ViewGroup) this.mView.getParent()) == null) {
            return;
        }
        viewGroup.removeView(this.mView);
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @Nullable
    public y1.a getEnterAnim() {
        return null;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @Nullable
    public y1.a getExitAnim() {
        return null;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean goneTop() {
        return super.goneTop();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onAttach() {
        L.d("Layer", TAG() + " onAttach() --->> " + getContainerSize());
    }

    public void onCreate(View view) {
        L.d("Layer", TAG() + " onCreate() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        return layoutInflater.inflate(getLayoutId(), viewGroup, false);
    }

    public void onDestroy() {
        L.d("Layer", TAG() + " onDestroy() --->> ");
        l2.j(getContext()).C();
        this.mView.postDelayed(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54479b.v();
            }
        }, 200L);
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onPause() {
        i1.onPageEnd(TAG());
        L.d("Layer", TAG() + " onPause() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onPostCreate() {
        L.d("Layer", TAG() + " onPostCreate() --->> ");
    }

    public void onResume() {
        i1.onPageStart(TAG());
        L.d("Layer", TAG() + " onResume() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onSplitMirrorStart() {
        L.d("Layer", TAG() + " onSplitMirrorStart() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onSplitMirrorStartBegin() {
        L.d("Layer", TAG() + " onSplitMirrorStartBegin() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onSplitMirrorStop() {
        L.d("Layer", TAG() + " onSplitMirrorStop() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    @CallSuper
    public void onSplitMirrorStopBegin() {
        L.d("Layer", TAG() + " onSplitMirrorStopBegin() --->> ");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public final void onViewCreate(@NonNull View view) {
        L.d("Layer", TAG() + " onViewCreate() " + getContext().getResources().getDisplayMetrics());
        onCreate(view);
    }
}
