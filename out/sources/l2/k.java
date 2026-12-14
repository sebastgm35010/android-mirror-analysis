package l2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static k f53283e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread f53284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f53286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f53287d = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(kVar.g(kVar.f53285b)).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(10000);
                if (httpURLConnection.getResponseCode() == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    k.this.f53286c = BitmapFactory.decodeStream(inputStream);
                } else {
                    k.this.f53286c = null;
                }
            } catch (IOException e7) {
                L.e("ImageCacheUtils", e7.toString());
            }
        }
    }

    public static synchronized k f() {
        try {
            if (f53283e == null) {
                f53283e = new k();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f53283e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g(String str) {
        String str2;
        if (str != null) {
            str2 = str.substring(0, str.indexOf(".com") + 4) + "/favicon.ico";
        } else {
            str2 = "";
        }
        L.d("ImageCacheUtils", "url:" + str2);
        return str2;
    }

    public Bitmap d(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        if (intrinsicHeight <= 0) {
            intrinsicHeight = 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public Bitmap e() {
        return this.f53286c;
    }

    public String h() {
        String str = this.f53285b;
        return str == null ? "" : str;
    }

    public void i(Bitmap bitmap) {
        this.f53286c = bitmap;
    }

    public void j(String str) {
        this.f53285b = str;
    }

    public void k() {
        Thread thread = new Thread(this.f53287d);
        this.f53284a = thread;
        thread.start();
    }

    public void l() {
        this.f53285b = null;
        this.f53286c = null;
    }
}
