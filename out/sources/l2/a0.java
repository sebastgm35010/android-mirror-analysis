package l2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public class a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f53259d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f53260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f53261b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f53262c;

    private class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f53263a;

        private b() {
            this.f53263a = null;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            this.f53263a = action;
            if ("android.intent.action.SCREEN_ON".equals(action)) {
                a0.this.f53262c.a();
            } else if ("android.intent.action.SCREEN_OFF".equals(this.f53263a)) {
                a0.this.f53262c.c();
            } else if ("android.intent.action.USER_PRESENT".equals(this.f53263a)) {
                a0.this.f53262c.b();
            }
        }
    }

    public interface c {
        void a();

        void b();

        void c();
    }

    public a0(Context context) {
        this.f53260a = context;
        try {
            f53259d = PowerManager.class.getMethod("isScreenOn", new Class[0]);
        } catch (NoSuchMethodException unused) {
            System.out.println("API<7不可使用使用");
        }
    }

    private void c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (Build.VERSION.SDK_INT >= 26) {
            this.f53260a.registerReceiver(this.f53261b, intentFilter, 2);
        } else {
            this.f53260a.registerReceiver(this.f53261b, intentFilter);
        }
    }

    public void b(c cVar) {
        this.f53262c = cVar;
        c();
    }

    public void d() {
        this.f53260a.unregisterReceiver(this.f53261b);
    }
}
