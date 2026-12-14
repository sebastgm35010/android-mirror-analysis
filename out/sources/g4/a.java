package g4;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.easyconn.carman.sdk_communication.f0;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f47669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f47670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f47671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f47672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Point f47673e;

    public a(Context context, f0 f0Var) {
        super(context);
        this.f47670b = new StringBuilder();
        byte[] bArr = new byte[10];
        this.f47671c = bArr;
        this.f47672d = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        this.f47673e = new Point();
        this.f47669a = f0Var;
    }

    public boolean a(short s6, short s7, short s8, short s9, short s10, Display display) {
        float f7;
        float f8;
        float f9;
        float f10;
        if (this.f47669a.G() >= 5000) {
            if (display != null) {
                display.getRealSize(this.f47673e);
                int rotation = display.getRotation();
                if (rotation != 0) {
                    if (rotation == 1) {
                        Point point = this.f47673e;
                        f9 = (1.0f - (s7 / point.y)) * 10000.0f;
                        f10 = (s6 / point.x) * 10000.0f;
                    } else if (rotation == 2) {
                        Point point2 = this.f47673e;
                        f7 = (1.0f - (s6 / point2.x)) * 10000.0f;
                        f8 = (1.0f - (s7 / point2.y)) * 10000.0f;
                    } else if (rotation != 3) {
                        f10 = 0.0f;
                        f9 = 0.0f;
                    } else {
                        Point point3 = this.f47673e;
                        f9 = (s7 / point3.y) * 10000.0f;
                        f10 = (1.0f - (s6 / point3.x)) * 10000.0f;
                    }
                    short s11 = (short) f9;
                    s7 = (short) f10;
                    s6 = s11;
                } else {
                    Point point4 = this.f47673e;
                    f7 = (s6 / point4.x) * 10000.0f;
                    f8 = (s7 / point4.y) * 10000.0f;
                }
                float f11 = f8;
                f9 = f7;
                f10 = f11;
                short s12 = (short) f9;
                s7 = (short) f10;
                s6 = s12;
            } else {
                Point point5 = this.f47673e;
                point5.y = 0;
                point5.x = 0;
            }
        }
        this.f47672d.putShort(s8);
        this.f47672d.putShort(s6);
        this.f47672d.putShort(s7);
        this.f47672d.putShort(s9);
        this.f47672d.putShort(s10);
        this.f47670b.setLength(0);
        StringBuilder sb = this.f47670b;
        sb.append(" eventType:");
        sb.append((int) s8);
        sb.append(',');
        sb.append("x:");
        sb.append((int) s6);
        sb.append(',');
        sb.append("y:");
        sb.append((int) s7);
        sb.append(',');
        sb.append("slot:");
        sb.append((int) s9);
        sb.append(',');
        sb.append("keyCode:");
        sb.append((int) s10);
        sb.append(',');
        return true;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 262160;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        this.mCmdBaseReq.j(this.f47671c);
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + this.f47670b.toString();
    }
}
