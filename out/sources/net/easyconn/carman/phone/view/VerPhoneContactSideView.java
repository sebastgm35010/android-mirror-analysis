package net.easyconn.carman.phone.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class VerPhoneContactSideView extends View {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static String[] f56753m0 = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "", "#", "", ""};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f56754b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f56755f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Paint f56756g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Context f56757h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f56758i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f56759j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final float f56760k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final float f56761l0;

    public interface a {
        void r(String str);
    }

    public VerPhoneContactSideView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f56755f0 = -1;
        this.f56756g0 = new Paint();
        this.f56760k0 = 5.0f;
        this.f56761l0 = 15.0f;
        this.f56757h0 = context;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float y6 = motionEvent.getY();
        int i7 = this.f56755f0;
        a aVar = this.f56754b;
        float height = y6 / getHeight();
        String[] strArr = f56753m0;
        int length = (int) (height * strArr.length);
        if (action == 1) {
            setBackgroundDrawable(new ColorDrawable(0));
            this.f56755f0 = -1;
            invalidate();
            TextView textView = this.f56759j0;
            if (textView != null) {
                textView.setVisibility(4);
            }
        } else if (i7 != length && length >= 0 && length < strArr.length && !TextUtils.isEmpty(strArr[length])) {
            if (aVar != null) {
                aVar.r(f56753m0[length]);
            }
            TextView textView2 = this.f56759j0;
            if (textView2 != null && this.f56758i0) {
                textView2.setText(f56753m0[length]);
                this.f56759j0.setVisibility(0);
            }
            this.f56755f0 = length;
            invalidate();
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        int length = height / (f56753m0.length - 1);
        for (int i7 = 0; i7 < f56753m0.length; i7++) {
            this.f56756g0.setColor(Color.parseColor("#333333"));
            this.f56756g0.setAntiAlias(true);
            this.f56756g0.setTextSize(this.f56757h0.getResources().getDimension(R.dimen.x36));
            if (i7 == this.f56755f0) {
                this.f56756g0.setColor(Color.parseColor("#FF7220"));
                this.f56756g0.setFakeBoldText(true);
            }
            if (getResources().getConfiguration().orientation == 2) {
                int i8 = i7 % 3;
                if (i8 == 0) {
                    canvas.drawText(f56753m0[i7], (width / 2) - (this.f56756g0.measureText(f56753m0[i7]) / 2.0f), (length * i7) + length + 15.0f, this.f56756g0);
                } else if (i8 == 1) {
                    if (i7 == f56753m0.length - 2) {
                        return;
                    } else {
                        canvas.drawCircle(width / 2, (length * i7) + length + 15.0f, 5.0f, this.f56756g0);
                    }
                }
            } else {
                if (!TextUtils.isEmpty(f56753m0[i7])) {
                    if ("#".equals(f56753m0[i7])) {
                        canvas.drawText(f56753m0[i7], (width / 2) - (this.f56756g0.measureText(f56753m0[i7]) / 2.0f), ((i7 - 1) * length) + length + 15.0f, this.f56756g0);
                    } else {
                        canvas.drawText(f56753m0[i7], (width / 2) - (this.f56756g0.measureText(f56753m0[i7]) / 2.0f), (length * i7) + length + 15.0f, this.f56756g0);
                    }
                }
            }
            this.f56756g0.reset();
        }
    }

    public void setOnTouchingLetterChangedListener(a aVar) {
        this.f56754b = aVar;
    }

    public void setPartHighLight(int i7) {
        this.f56755f0 = i7;
        invalidate();
    }

    public void setShow(boolean z6) {
        this.f56758i0 = z6;
    }

    public void setTextView(TextView textView) {
        this.f56759j0 = textView;
    }

    public VerPhoneContactSideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56755f0 = -1;
        this.f56756g0 = new Paint();
        this.f56760k0 = 5.0f;
        this.f56761l0 = 15.0f;
        this.f56757h0 = context;
    }
}
