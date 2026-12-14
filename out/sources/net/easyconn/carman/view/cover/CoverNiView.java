package net.easyconn.carman.view.cover;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import q2.h0;

/* JADX INFO: loaded from: classes8.dex */
public class CoverNiView extends CoverStateView implements h3.i.a {
    public static final int COVER_FROM_CARD = 2;
    public static final int COVER_FROM_OTHER = 1;
    public static final String TAG = "CoverNiView";
    private c actionListener;
    private LinearLayout icBack;
    private View vShade;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CoverNiView.this.actionListener != null) {
                CoverNiView.this.actionListener.c();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            ((CoverStateView) CoverNiView.this).mActivity.onBackPressed();
        }
    }

    public interface c {
        void a();

        void b();

        void c();
    }

    public CoverNiView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            b3.a.r().n(false, getContext());
            f3.b.j().E();
            b3.a.r().stopNavigation();
            onHide();
        }
    }

    private void onRefreshTranslucentStatus() {
        if (MapHelper.isGoogleMap()) {
            TranslucentStatusUtil.setTextDark(getContext(), true ^ h3.i.f47803a.h());
        } else {
            TranslucentStatusUtil.setTextDark(getContext(), true);
        }
    }

    private void updateMapShade() {
        if (MapHelper.isGoogleMap()) {
            if (this.vShade.getParent() == null) {
                addView(this.vShade, new ViewGroup.LayoutParams(-1, -1));
            }
            this.vShade.setBackgroundColor(ContextCompat.getColor(getContext(), h3.i.f47803a.h() ? R.color.c_s1_google : android.R.color.transparent));
            this.vShade.bringToFront();
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.fragment_cover_ni;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public BaseCoverLayout.a getPage() {
        return BaseCoverLayout.a.PAGE_VIRTUAL_MAP;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public boolean onBackPressed() {
        if (!h0.F().T()) {
            c cVar = this.actionListener;
            if (cVar == null) {
                return false;
            }
            cVar.a();
            return true;
        }
        if (ActivityBridge.getImpl().getHomePageIndex() == 0) {
            this.mActivity.finish();
            return true;
        }
        if (!(this.mActivity instanceof EcBaseActivity)) {
            return false;
        }
        ActivityBridge.getImpl().setCurrentIndex(1);
        ((EcBaseActivity) this.mActivity).c1();
        return false;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected void onCreate() {
        TextView textView = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_to_phone_navi);
        textView.setText(getResources().getString(net.easyconn.carman.common.R.string.cover_ni_to_phone_navi) + " >");
        textView.setOnClickListener(new a());
        LinearLayout linearLayout = (LinearLayout) findViewById(net.easyconn.carman.ec.R.id.ll_back);
        this.icBack = linearLayout;
        linearLayout.setOnClickListener(new b());
        TextView textView2 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_stop_navi);
        if (MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap() && f3.b.j().n()) {
            textView2.setVisibility(0);
            textView.setVisibility(8);
        } else {
            textView2.setVisibility(8);
            textView.setVisibility(0);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.cover.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f58256b.lambda$onCreate$0(view);
            }
        });
        ((TextView) findViewById(net.easyconn.carman.ec.R.id.tv_title)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.cover_ni_title), getContext()));
        View view = new View(getContext());
        this.vShade = view;
        view.setElevation(20.0f);
        updateMapShade();
        h3.i.f47803a.k(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageEvent messageEvent) {
        c cVar;
        if (MapBoxNaviBridge.getInstance().enableMapBox() && messageEvent.getType() == MessageType.STOP_NAVIGATION && (cVar = this.actionListener) != null) {
            cVar.b();
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onHide() {
        L.d("CoverNiView", "onHide");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        h3.i.f47803a.q(this);
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onShow() {
        L.d("CoverNiView", "onShow");
        if (MapBoxNaviBridge.getInstance().enableMapBox() && !EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        onRefreshTranslucentStatus();
    }

    @Override // h3.i.a
    public void onThemeChanged(@NonNull h3.i.b bVar) {
        updateMapShade();
    }

    public void setActionListener(c cVar) {
        this.actionListener = cVar;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    @NonNull
    public String tag() {
        return "CoverNiView";
    }

    public CoverNiView(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }

    public CoverNiView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
