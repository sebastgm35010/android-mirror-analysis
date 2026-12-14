package net.easyconn.carman.system.view.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import net.easyconn.carman.theme.dark.R;

/* JADX INFO: loaded from: classes8.dex */
public class SideBar extends View {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static String[] f57440k0 = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57441b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Paint f57442f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Context f57443g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f57444h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final float f57445i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final float f57446j0;

    public interface a {
    }

    public SideBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57441b = -1;
        this.f57442f0 = new Paint();
        this.f57445i0 = 5.0f;
        this.f57446j0 = 5.0f;
        this.f57443g0 = context;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float y6 = motionEvent.getY();
        int i7 = this.f57441b;
        float height = y6 / getHeight();
        String[] strArr = f57440k0;
        int length = (int) (height * strArr.length);
        if (action == 1) {
            setBackgroundDrawable(new ColorDrawable(0));
            this.f57441b = -1;
            invalidate();
            TextView textView = this.f57444h0;
            if (textView != null) {
                textView.setVisibility(4);
            }
        } else if (i7 != length && length >= 0 && length < strArr.length) {
            TextView textView2 = this.f57444h0;
            if (textView2 != null) {
                textView2.setText(strArr[length]);
                this.f57444h0.setVisibility(0);
            }
            this.f57441b = length;
            invalidate();
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        int length = height / f57440k0.length;
        for (int i7 = 0; i7 < f57440k0.length; i7++) {
            this.f57442f0.setColor(getResources().getColor(R.color.side_bar_letter_color));
            this.f57442f0.setAntiAlias(true);
            this.f57442f0.setTextSize(this.f57443g0.getResources().getDimension(net.easyconn.carman.system.R.dimen.public_text_size_twelve));
            if (i7 == this.f57441b) {
                this.f57442f0.setColor(Color.parseColor("#3399ff"));
                this.f57442f0.setFakeBoldText(true);
            }
            if (getResources().getConfiguration().orientation != 2) {
                canvas.drawText(f57440k0[i7], (width / 2) - (this.f57442f0.measureText(f57440k0[i7]) / 2.0f), (length * i7) + length + 5.0f, this.f57442f0);
            } else if ((f57440k0[i7].toUpperCase().charAt(0) - 'A') % 3 == 0) {
                canvas.drawText(f57440k0[i7], (width / 2) - (this.f57442f0.measureText(f57440k0[i7]) / 2.0f), (length * i7) + length + 5.0f, this.f57442f0);
            } else {
                if ((f57440k0[i7].toUpperCase().charAt(0) - 'A') % 3 == 1) {
                    if (f57440k0[i7].charAt(0) != 'Z') {
                        canvas.drawCircle(width / 2, (length * i7) + length + 5.0f, 5.0f, this.f57442f0);
                    }
                }
            }
            this.f57442f0.reset();
        }
    }

    public void setOnTouchingLetterChangedListener(a aVar) {
    }

    public void setTextView(TextView textView) {
        this.f57444h0 = textView;
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57441b = -1;
        this.f57442f0 = new Paint();
        this.f57445i0 = 5.0f;
        this.f57446j0 = 5.0f;
        this.f57443g0 = context;
    }
}
