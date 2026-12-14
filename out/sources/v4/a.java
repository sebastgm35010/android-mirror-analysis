package v4;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Calendar;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.system.R;
import net.easyconn.carman.system.view.fragment.EasyconnActiveFragment;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
public class a extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f60624b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f60625f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f60626g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f60627h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f60628i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f60629j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f60630k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final net.easyconn.carman.common.view.f f60631l0 = new c();

    /* JADX INFO: renamed from: v4.a$a, reason: collision with other inner class name */
    class C0372a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f60632b;

        C0372a(int i7) {
            super(i7);
            this.f60632b = new long[10];
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            long[] jArr = this.f60632b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f60632b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f60632b[3] <= 3000) {
                this.f60632b = new long[10];
                if (a.this.getContext() instanceof BaseActivity) {
                    ((BaseActivity) a.this.getContext()).R(new EasyconnActiveFragment(), false);
                }
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f60634b;

        b(int i7) {
            super(i7);
            this.f60634b = new long[10];
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            long[] jArr = this.f60634b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f60634b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f60634b[5] <= 3000) {
                this.f60634b = new long[10];
                Activity activityO = net.easyconn.carman.b.n().o();
                if (activityO instanceof BaseActivity) {
                    ((BaseActivity) activityO).O();
                }
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            Bundle bundle = new Bundle();
            if (view.getId() == R.id.tv_about_privacy) {
                bundle.putString("url", a.w());
            } else if (view.getId() != R.id.tv_about_policy && view.getId() == R.id.tv_about_statement) {
                net.easyconn.carman.common.base.mirror.h.f().a(new q());
                return;
            }
            if (NetUtils.isOpenNetWork(a.this.getContext())) {
                net.easyconn.carman.common.base.mirror.h.f().b(new v3.j(), bundle);
            } else {
                v.e(net.easyconn.carman.common.R.string.network_close);
            }
        }
    }

    private static class d extends LinkMovementMethod {
        private d() {
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            boolean zOnTouchEvent = super.onTouchEvent(textView, spannable, motionEvent);
            if (!zOnTouchEvent && motionEvent.getAction() == 1) {
                ViewParent parent = textView.getParent();
                if (parent instanceof ViewGroup) {
                    return ((ViewGroup) parent).performClick();
                }
            }
            return zOnTouchEvent;
        }

        /* synthetic */ d(C0372a c0372a) {
            this();
        }
    }

    public static String w() {
        return "https://sites.google.com/view/carbitlink-privacy-policy-ad/home";
    }

    private void y() {
        OutlineProvider.clipRoundRect((View) this.f60624b, net.easyconn.carman.theme.dark.R.dimen.r_2);
        this.f60625f0.setText(getContext().getString(net.easyconn.carman.common.R.string.app_name_icon));
        this.f60626g0.setText(f2.a.a(getContext()));
        this.f60626g0.setMovementMethod(new d(null));
        if (getContext() instanceof BaseActivity) {
            this.f60624b.setOnClickListener(new C0372a(0));
            this.f60626g0.setOnClickListener(new b(0));
        }
        this.f60630k0.setText(getContext().getString(net.easyconn.carman.common.R.string.setting_about_copyright).replace("year", String.valueOf(Calendar.getInstance().get(1))));
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "AboutLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return OrientationManager.get().isLand(getContext()) ? R.layout.layer_about_land : R.layout.layer_about;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60624b = (ImageView) view.findViewById(R.id.iv_applogo);
        this.f60625f0 = (TextView) view.findViewById(R.id.tv_appname);
        this.f60626g0 = (TextView) view.findViewById(R.id.tv_version);
        this.f60627h0 = (TextView) view.findViewById(R.id.tv_about_statement);
        this.f60629j0 = (TextView) view.findViewById(R.id.tv_about_policy);
        this.f60628i0 = (TextView) view.findViewById(R.id.tv_about_privacy);
        this.f60630k0 = (TextView) view.findViewById(R.id.tv_copyright);
        this.f60627h0.setOnClickListener(this.f60631l0);
        this.f60628i0.setOnClickListener(this.f60631l0);
        this.f60629j0.setOnClickListener(this.f60631l0);
        y();
    }
}
