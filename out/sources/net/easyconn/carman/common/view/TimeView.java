package net.easyconn.carman.common.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class TimeView extends TextView {
    private static final String TAG = "TimeView";
    private final SimpleDateFormat mTimeFormat;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b f55166p;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f55167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TimeView f55168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private BroadcastReceiver f55169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f55170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f55171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Runnable f55172f;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent != null) {
                    L.d(TimeView.TAG, "onReceive() " + intent.getAction());
                }
                b.this.d("Broadcast");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            d("Handler Runnable");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(String str) {
            this.f55168b.updateTime();
            if (this.f55171e == null) {
                this.f55171e = new Handler(Looper.getMainLooper());
            }
            this.f55171e.removeCallbacksAndMessages(null);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            long j7 = 60000 - ((calendar.get(13) * 1000) + calendar.get(14));
            L.v(TimeView.TAG, "onUpdateTime() from: " + str + ",delay " + j7);
            this.f55171e.postDelayed(this.f55172f, j7);
        }

        void e() {
            if (this.f55171e == null) {
                this.f55171e = new Handler(Looper.getMainLooper());
            }
            if (this.f55169c == null) {
                this.f55169c = new a();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter.addAction("android.intent.action.DATE_CHANGED");
                intentFilter.addAction("android.intent.action.TIME_SET");
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f55167a.registerReceiver(this.f55169c, intentFilter, 2);
                } else {
                    this.f55167a.registerReceiver(this.f55169c, intentFilter);
                }
                this.f55170d = true;
                L.d(TimeView.TAG, "registerReceiver()");
            }
            d(TtmlNode.START);
        }

        void f() {
            Handler handler = this.f55171e;
            if (handler != null) {
                handler.removeCallbacks(this.f55172f);
                this.f55171e = null;
            }
            BroadcastReceiver broadcastReceiver = this.f55169c;
            if (broadcastReceiver != null) {
                try {
                    this.f55167a.unregisterReceiver(broadcastReceiver);
                } catch (Exception e7) {
                    L.e(TimeView.TAG, "e = " + e7);
                }
                this.f55169c = null;
                L.d(TimeView.TAG, "unregisterReceiver()");
            }
        }

        private b(Context context, TimeView timeView) {
            this.f55170d = false;
            this.f55172f = new Runnable() { // from class: net.easyconn.carman.common.view.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55184b.c();
                }
            };
            this.f55167a = context;
            this.f55168b = timeView;
        }
    }

    public TimeView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTime() {
        setText(this.mTimeFormat.format(new Date()));
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        L.d(TAG, "onAttachedToWindow() ->>>");
        this.f55166p.e();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        L.d(TAG, "onDetachedFromWindow() ->>>");
        this.f55166p.f();
    }

    public TimeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimeView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mTimeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        this.f55166p = new b(x.a(), this);
        updateTime();
    }
}
