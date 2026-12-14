package net.easyconn.carman.view.cover;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.map.sdk.eventbus.MessageEvent;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class CoverGoogleNiView extends FrameLayout {
    public static final String TAG = "CoverNiView";
    private b actionListener;
    private Context context;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CoverGoogleNiView.this.actionListener != null) {
                CoverGoogleNiView.this.actionListener.a();
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public CoverGoogleNiView(@NonNull Context context) {
        super(context);
        this.context = context;
        init();
    }

    private void init() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        onCreate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            f3.b.j().E();
            b3.a.r().stopNavigation();
            b bVar = this.actionListener;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public boolean onBackPressed() {
        b bVar = this.actionListener;
        if (bVar == null) {
            return false;
        }
        bVar.a();
        return true;
    }

    @SuppressLint({"SetTextI18n"})
    protected void onCreate() {
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.fragment_cover_google_ni, (ViewGroup) this, true);
        viewInflate.findViewById(R.id.ll_back).setOnClickListener(new a());
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_stop_navi);
        if (MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap() && f3.b.j().n()) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.cover.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f58238b.lambda$onCreate$0(view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_title)).setText(GeneralUtil.getFormatString(this.context.getString(net.easyconn.carman.common.R.string.cover_ni_title), this.context));
        onShow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageEvent messageEvent) {
    }

    public void onHide() {
        L.d("CoverNiView", "onHide");
        setVisibility(8);
    }

    public void onShow() {
        L.d("CoverNiView", "onShow");
        setVisibility(0);
    }

    public void setActionListener(b bVar) {
        this.actionListener = bVar;
    }

    public CoverGoogleNiView(@NonNull Context context, Bundle bundle) {
        super(context);
        this.context = context;
        init();
    }

    public CoverGoogleNiView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
        init();
    }
}
