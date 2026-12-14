package j4;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f48457d = "ECP_P2C_APPSTATUS_BACKGROUND";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f48458e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f48459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48461c;

    public b(Context context, boolean z6, boolean z7, a aVar) {
        this(context, z6, z7, aVar, -1);
    }

    public void a(int i7) {
        try {
            this.f48459a.put("mode", i7);
            if (i7 == 2) {
                this.f48459a.put("displayRotation", 0);
                this.f48459a.put("width", this.f48460b);
                this.f48459a.put("height", this.f48461c);
            }
        } catch (JSONException e7) {
            L.e(f48457d, e7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131120;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        this.mCmdBaseReq.j(this.f48459a.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f48459a;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f48463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f48464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f48465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f48466e;

        public a(int i7, int i8, int i9, int i10) {
            this(i7, i8, i9, i10, null);
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", this.f48462a);
                jSONObject.put("y", this.f48463b);
                jSONObject.put("width", this.f48464c);
                jSONObject.put("height", this.f48465d);
                a aVar = this.f48466e;
                if (aVar != null) {
                    jSONObject.put("uncoveredArea", aVar.a());
                }
            } catch (JSONException e7) {
                L.e(b.f48457d, e7);
            }
            return jSONObject;
        }

        public String toString() {
            return a().toString();
        }

        public a(int i7, int i8, int i9, int i10, a aVar) {
            this.f48462a = i7;
            this.f48463b = i8;
            this.f48464c = i9;
            this.f48465d = i10;
            this.f48466e = aVar;
        }
    }

    public b(Context context, boolean z6, boolean z7, a aVar, int i7) {
        super(context);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int rotation = defaultDisplay.getRotation();
        this.f48460b = Math.min(point.x, point.y);
        this.f48461c = Math.max(point.x, point.y);
        boolean z8 = true;
        boolean z9 = rotation == 1 || rotation == 3;
        if (i7 != -1) {
            z8 = i7 == 1 || rotation == 3;
        } else {
            if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
                if (f48458e) {
                    i7 = 1;
                }
            } else {
                f48458e = z9;
            }
            i7 = rotation;
            z8 = z9;
        }
        JSONObject jSONObject = new JSONObject();
        this.f48459a = jSONObject;
        try {
            jSONObject.put("displayRotation", i7);
            jSONObject.put("width", z8 ? this.f48461c : this.f48460b);
            jSONObject.put("height", z8 ? this.f48460b : this.f48461c);
            jSONObject.put("enableAccessibility", z6);
            jSONObject.put("enableAOAHid", z7);
            if (aVar != null) {
                jSONObject.put("mirrorOverlayPos", aVar.a());
            }
        } catch (JSONException e7) {
            L.e(f48457d, e7);
        }
    }
}
