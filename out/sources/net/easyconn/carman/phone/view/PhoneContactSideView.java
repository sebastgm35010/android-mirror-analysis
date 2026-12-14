package net.easyconn.carman.phone.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PhoneContactSideView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f56747b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f56748f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Paint f56749g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Context f56750h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f56751i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f56752j0;

    public interface a {
    }

    public PhoneContactSideView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f56747b = new String[]{"★", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "#"};
        this.f56748f0 = -1;
        this.f56749g0 = new Paint();
        this.f56750h0 = context;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        for (int i7 = 0; i7 < this.f56747b.length; i7++) {
            this.f56749g0.setColor(Color.parseColor("#4a4a4a"));
            this.f56749g0.setTypeface(Typeface.DEFAULT);
            this.f56749g0.setAntiAlias(true);
            this.f56749g0.setTextAlign(Paint.Align.CENTER);
            this.f56749g0.setTextSize(this.f56750h0.getResources().getDimensionPixelSize(R.dimen.x50));
            this.f56749g0.setFakeBoldText(true);
            if (i7 == this.f56748f0) {
                this.f56749g0.setColor(Color.parseColor("#1ba0fc"));
            }
            int i8 = width / 28;
            canvas.drawText(this.f56747b[i7], (i7 * i8) + (i8 / 2), (height / 2) + (this.f56750h0.getResources().getDimensionPixelSize(R.dimen.x50) / 2), this.f56749g0);
            this.f56749g0.reset();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        int action = motionEvent.getAction();
        float x6 = motionEvent.getX();
        int i7 = this.f56748f0;
        float width = x6 / getWidth();
        String[] strArr = this.f56747b;
        int length = (int) (width * strArr.length);
        if (action != 1) {
            if (i7 != length && length >= 0 && length < strArr.length) {
                if (this.f56751i0 && (textView2 = this.f56752j0) != null) {
                    textView2.setText(strArr[length]);
                    this.f56752j0.setVisibility(0);
                }
                this.f56748f0 = length;
                invalidate();
                L.i("PhoneContactSideView", "contact:onTouchEvent==" + this.f56748f0);
            }
        } else if (this.f56751i0 && (textView = this.f56752j0) != null) {
            textView.setVisibility(4);
        }
        return true;
    }

    public void setOnTouchingLetterChangedListener(a aVar) {
    }

    public void setPartHighLight(int i7) {
        this.f56748f0 = i7;
        invalidate();
    }

    public void setShow(boolean z6) {
        this.f56751i0 = z6;
    }

    public void setTextView(TextView textView) {
        this.f56752j0 = textView;
    }

    public PhoneContactSideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56747b = new String[]{"★", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "#"};
        this.f56748f0 = -1;
        this.f56749g0 = new Paint();
        this.f56750h0 = context;
    }
}
