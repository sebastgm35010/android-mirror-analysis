package com.google.android.libraries.navigation.internal.aeh;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.core.view.ViewCompat;
import com.caverock.androidsvg.SVGParser;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationOptions;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes4.dex */
final class m extends DefaultHandler {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Matrix f18147w = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Picture f18149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Canvas f18150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Paint f18151d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Paint f18155h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap f18148a = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f18152e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Stack f18153f = new Stack();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Stack f18154g = new Stack();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f18156i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Stack f18157j = new Stack();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Stack f18158k = new Stack();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f18159l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Stack f18160m = new Stack();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    RectF f18161n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    RectF f18162o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    RectF f18163p = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f18164q = 72.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f18165r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18170x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f18171y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18172z = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    HashMap f18166s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    HashMap f18167t = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    g f18168u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    l f18169v = null;
    private boolean A = false;

    public m(Picture picture) {
        this.f18149b = picture;
        Paint paint = new Paint();
        this.f18151d = paint;
        paint.setAntiAlias(true);
        this.f18151d.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f18155h = paint2;
        paint2.setAntiAlias(true);
        this.f18155h.setStyle(Paint.Style.FILL);
    }

    private final g e(boolean z6, Attributes attributes) {
        g gVar = new g();
        gVar.f18119a = o.d("id", attributes);
        gVar.f18121c = z6;
        Float fValueOf = Float.valueOf(0.0f);
        if (z6) {
            gVar.f18122d = a("x1", attributes, fValueOf).floatValue();
            gVar.f18124f = a("x2", attributes, fValueOf).floatValue();
            gVar.f18123e = a("y1", attributes, fValueOf).floatValue();
            gVar.f18125g = a("y2", attributes, fValueOf).floatValue();
        } else {
            gVar.f18126h = a("cx", attributes, fValueOf).floatValue();
            gVar.f18127i = a("cy", attributes, fValueOf).floatValue();
            gVar.f18128j = a("r", attributes, fValueOf).floatValue();
        }
        String strD = o.d("gradientTransform", attributes);
        if (strD != null) {
            gVar.f18131m = o.a(strD);
        }
        String strD2 = o.d(SVGParser.XML_STYLESHEET_ATTR_HREF, attributes);
        if (strD2 != null) {
            if (strD2.startsWith("#")) {
                strD2 = strD2.substring(1);
            }
            gVar.f18120b = strD2;
        }
        return gVar;
    }

    private final Float f(String str, Attributes attributes) {
        return a(str, attributes, null);
    }

    private final void g(k kVar, Integer num, boolean z6, Paint paint) {
        paint.setColor(n(num.intValue()) | ViewCompat.MEASURED_STATE_MASK);
        Float fA = kVar.a("opacity");
        if (fA == null) {
            fA = kVar.a(true != z6 ? "stroke-opacity" : PolygonAnnotationOptions.PROPERTY_FILL_OPACITY);
        }
        if (fA == null) {
            fA = Float.valueOf(1.0f);
        }
        paint.setAlpha((int) (fA.floatValue() * 255.0f * this.f18159l));
    }

    private final void h(Path path) {
        path.computeBounds(this.f18161n, false);
        RectF rectF = this.f18161n;
        i(rectF.left, rectF.top);
        RectF rectF2 = this.f18161n;
        i(rectF2.right, rectF2.bottom);
    }

    private final void i(float f7, float f8) {
        RectF rectF = this.f18163p;
        if (f7 < rectF.left) {
            rectF.left = f7;
        }
        if (f7 > rectF.right) {
            rectF.right = f7;
        }
        if (f8 < rectF.top) {
            rectF.top = f8;
        }
        if (f8 > rectF.bottom) {
            rectF.bottom = f8;
        }
    }

    private final void j(float f7, float f8, float f9, float f10) {
        i(f7, f8);
        i(f7 + f9, f8 + f10);
    }

    private final void k() {
        this.f18150c.restore();
        this.f18165r--;
    }

    private final void l(Attributes attributes) {
        String strD = o.d("transform", attributes);
        Matrix matrixA = strD == null ? f18147w : o.a(strD);
        this.f18165r++;
        this.f18150c.save();
        this.f18150c.concat(matrixA);
    }

    private static final Paint.Align m(Attributes attributes) {
        String strD = o.d(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR, attributes);
        if (strD == null) {
            return null;
        }
        if ("middle".equals(strD)) {
            return Paint.Align.CENTER;
        }
        return TtmlNode.END.equals(strD) ? Paint.Align.RIGHT : Paint.Align.LEFT;
    }

    private static final int n(int i7) {
        return i7 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public final Float a(String str, Attributes attributes, Float f7) {
        Float fValueOf;
        int width;
        float height;
        float fFloatValue;
        float fFloatValue2;
        float f8;
        float f9 = this.f18164q;
        String strD = o.d(str, attributes);
        if (strD == null) {
            fValueOf = null;
        } else {
            if (strD.endsWith("px")) {
                fFloatValue = Float.parseFloat(strD.substring(0, strD.length() - 2));
            } else {
                if (strD.endsWith("pt")) {
                    fFloatValue2 = Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * f9;
                    f8 = 72.0f;
                } else if (strD.endsWith("pc")) {
                    fFloatValue2 = Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * f9;
                    f8 = 6.0f;
                } else if (strD.endsWith("cm")) {
                    fFloatValue2 = Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * f9;
                    f8 = 2.54f;
                } else if (strD.endsWith("mm")) {
                    fFloatValue2 = Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * f9;
                    f8 = 254.0f;
                } else if (strD.endsWith(V6Worldview.INDIA)) {
                    fFloatValue = Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * f9;
                } else if (strD.endsWith("em")) {
                    fValueOf = Float.valueOf(Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * this.f18155h.getTextSize());
                } else if (strD.endsWith("ex")) {
                    fValueOf = Float.valueOf((Float.valueOf(strD.substring(0, strD.length() - 2)).floatValue() * this.f18155h.getTextSize()) / 2.0f);
                } else if (strD.endsWith("%")) {
                    Float fValueOf2 = Float.valueOf(strD.substring(0, strD.length() - 1));
                    if (str.indexOf("x") >= 0 || str.equals("width")) {
                        width = this.f18150c.getWidth();
                    } else {
                        if (str.indexOf("y") >= 0 || str.equals("height")) {
                            width = this.f18150c.getHeight();
                        } else {
                            height = (this.f18150c.getHeight() + this.f18150c.getWidth()) / 2.0f;
                        }
                        fValueOf = Float.valueOf(fValueOf2.floatValue() * height);
                    }
                    height = width / 100.0f;
                    fValueOf = Float.valueOf(fValueOf2.floatValue() * height);
                } else {
                    fValueOf = Float.valueOf(strD);
                }
                fFloatValue = fFloatValue2 / f8;
            }
            fValueOf = Float.valueOf(fFloatValue);
        }
        return fValueOf == null ? f7 : fValueOf;
    }

    public final boolean b(k kVar, HashMap map) {
        if ("none".equals(kVar.c("display"))) {
            return false;
        }
        String strC = kVar.c("fill");
        if (strC == null) {
            if (this.f18156i) {
                return this.f18155h.getColor() != 0;
            }
            this.f18155h.setShader(null);
            this.f18155h.setColor(ViewCompat.MEASURED_STATE_MASK);
            return true;
        }
        if (strC.startsWith("url(#")) {
            Shader shader = (Shader) map.get(strC.substring(5, strC.length() - 1));
            if (shader != null) {
                this.f18155h.setShader(shader);
                return true;
            }
            this.f18155h.setShader(null);
            g(kVar, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), true, this.f18155h);
            return true;
        }
        if (strC.equalsIgnoreCase("none")) {
            this.f18155h.setShader(null);
            this.f18155h.setColor(0);
            return true;
        }
        this.f18155h.setShader(null);
        Integer numB = kVar.b("fill");
        if (numB != null) {
            g(kVar, numB, true, this.f18155h);
            return true;
        }
        g(kVar, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), true, this.f18155h);
        return true;
    }

    public final boolean c(k kVar) {
        if ("none".equals(kVar.c("display"))) {
            return false;
        }
        Float fA = kVar.a("stroke-width");
        if (fA != null) {
            this.f18151d.setStrokeWidth(fA.floatValue());
        }
        float f7 = 0.0f;
        if (this.f18151d.getStrokeWidth() <= 0.0f) {
            return false;
        }
        String strC = kVar.c("stroke-linecap");
        if ("round".equals(strC)) {
            this.f18151d.setStrokeCap(Paint.Cap.ROUND);
        } else if ("square".equals(strC)) {
            this.f18151d.setStrokeCap(Paint.Cap.SQUARE);
        } else if ("butt".equals(strC)) {
            this.f18151d.setStrokeCap(Paint.Cap.BUTT);
        }
        String strC2 = kVar.c("stroke-linejoin");
        if ("miter".equals(strC2)) {
            this.f18151d.setStrokeJoin(Paint.Join.MITER);
        } else if ("round".equals(strC2)) {
            this.f18151d.setStrokeJoin(Paint.Join.ROUND);
        } else if ("bevel".equals(strC2)) {
            this.f18151d.setStrokeJoin(Paint.Join.BEVEL);
        }
        String strC3 = kVar.c("stroke-dasharray");
        String strC4 = kVar.c("stroke-dashoffset");
        if (strC3 != null) {
            if (strC3.equals("none")) {
                this.f18151d.setPathEffect(null);
            } else {
                StringTokenizer stringTokenizer = new StringTokenizer(strC3, " ,");
                int iCountTokens = stringTokenizer.countTokens();
                if ((iCountTokens & 1) == 1) {
                    iCountTokens += iCountTokens;
                }
                float[] fArr = new float[iCountTokens];
                float f8 = 1.0f;
                int i7 = 0;
                float f9 = 0.0f;
                while (stringTokenizer.hasMoreTokens()) {
                    int i8 = i7 + 1;
                    try {
                        f8 = Float.parseFloat(stringTokenizer.nextToken());
                    } catch (NumberFormatException unused) {
                    }
                    fArr[i7] = f8;
                    f9 += f8;
                    i7 = i8;
                }
                int i9 = 0;
                while (i7 < iCountTokens) {
                    float f10 = fArr[i9];
                    fArr[i7] = f10;
                    f9 += f10;
                    i7++;
                    i9++;
                }
                if (strC4 != null) {
                    try {
                        f7 = Float.parseFloat(strC4) % f9;
                    } catch (NumberFormatException unused2) {
                    }
                }
                this.f18151d.setPathEffect(new DashPathEffect(fArr, f7));
            }
        }
        String strC5 = kVar.c("stroke");
        if (strC5 == null) {
            if (this.f18152e) {
                return this.f18151d.getColor() != 0;
            }
            this.f18151d.setColor(0);
            return false;
        }
        if (strC5.equalsIgnoreCase("none")) {
            this.f18151d.setColor(0);
            return false;
        }
        Integer numB = kVar.b("stroke");
        if (numB != null) {
            g(kVar, numB, false, this.f18151d);
            return true;
        }
        this.f18151d.setColor(0);
        return false;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i7, int i8) {
        l lVar = this.f18169v;
        if (lVar == null || !lVar.f18145f) {
            return;
        }
        String str = lVar.f18144e;
        if (str == null) {
            lVar.f18144e = new String(cArr, i7, i8);
        } else {
            lVar.f18144e = str.concat(new String(cArr, i7, i8));
        }
        if (lVar.f18146g > 0) {
            Paint paint = lVar.f18140a;
            if (paint == null) {
                paint = lVar.f18141b;
            }
            Rect rect = new Rect();
            String str2 = lVar.f18144e;
            paint.getTextBounds(str2, 0, str2.length(), rect);
            lVar.f18143d += lVar.f18146g == 1 ? -rect.centerY() : rect.height();
        }
    }

    public final void d(Attributes attributes, Paint paint) {
        Typeface typefaceCreate;
        if ("none".equals(attributes.getValue("display"))) {
            return;
        }
        if (attributes.getValue("font-size") != null) {
            paint.setTextSize(a("font-size", attributes, Float.valueOf(10.0f)).floatValue());
        }
        String strD = o.d("font-family", attributes);
        String strD2 = o.d("font-style", attributes);
        String strD3 = o.d("font-weight", attributes);
        if (strD == null && strD2 == null && strD3 == null) {
            typefaceCreate = null;
        } else {
            int i7 = true != TtmlNode.ITALIC.equals(strD2) ? 0 : 2;
            if (TtmlNode.BOLD.equals(strD3)) {
                i7 |= 1;
            }
            typefaceCreate = Typeface.create(strD, i7);
        }
        if (typefaceCreate != null) {
            paint.setTypeface(typefaceCreate);
        }
        if (m(attributes) != null) {
            paint.setTextAlign(m(attributes));
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        g gVar;
        g gVar2;
        int i7 = 0;
        if (this.A) {
            if (str2.equals("defs")) {
                this.A = false;
                return;
            }
            return;
        }
        if (str2.equals("svg")) {
            this.f18149b.endRecording();
            return;
        }
        boolean z6 = this.f18170x;
        if (!z6 && str2.equals("text")) {
            l lVar = this.f18169v;
            if (lVar != null) {
                Canvas canvas = this.f18150c;
                Paint paint = lVar.f18141b;
                if (paint != null) {
                    canvas.drawText(lVar.f18144e, lVar.f18142c, lVar.f18143d, paint);
                }
                Paint paint2 = lVar.f18140a;
                if (paint2 != null) {
                    canvas.drawText(lVar.f18144e, lVar.f18142c, lVar.f18143d, paint2);
                }
                this.f18169v.f18145f = false;
            }
            k();
            return;
        }
        if (str2.equals("linearGradient")) {
            g gVar3 = this.f18168u;
            if (gVar3.f18119a != null) {
                String str4 = gVar3.f18120b;
                if (str4 != null && (gVar2 = (g) this.f18167t.get(str4)) != null) {
                    this.f18168u = gVar2.a(this.f18168u);
                }
                int size = this.f18168u.f18130l.size();
                int[] iArr = new int[size];
                for (int i8 = 0; i8 < size; i8++) {
                    iArr[i8] = ((Integer) this.f18168u.f18130l.get(i8)).intValue();
                }
                int size2 = this.f18168u.f18129k.size();
                float[] fArr = new float[size2];
                while (i7 < size2) {
                    fArr[i7] = ((Float) this.f18168u.f18129k.get(i7)).floatValue();
                    i7++;
                }
                g gVar4 = this.f18168u;
                LinearGradient linearGradient = new LinearGradient(gVar4.f18122d, gVar4.f18123e, gVar4.f18124f, gVar4.f18125g, iArr, fArr, Shader.TileMode.CLAMP);
                Matrix matrix = this.f18168u.f18131m;
                if (matrix != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                this.f18166s.put(this.f18168u.f18119a, linearGradient);
                HashMap map = this.f18167t;
                g gVar5 = this.f18168u;
                map.put(gVar5.f18119a, gVar5);
                return;
            }
            return;
        }
        if (!str2.equals("radialGradient")) {
            if (str2.equals("g")) {
                if (this.f18172z) {
                    this.f18172z = false;
                }
                if (z6) {
                    int i9 = this.f18171y - 1;
                    this.f18171y = i9;
                    if (i9 == 0) {
                        this.f18170x = false;
                    }
                }
                this.f18166s.clear();
                k();
                this.f18155h = (Paint) this.f18157j.pop();
                this.f18156i = ((Boolean) this.f18158k.pop()).booleanValue();
                this.f18151d = (Paint) this.f18153f.pop();
                this.f18152e = ((Boolean) this.f18154g.pop()).booleanValue();
                this.f18159l = ((Float) this.f18160m.pop()).floatValue();
                return;
            }
            return;
        }
        g gVar6 = this.f18168u;
        if (gVar6.f18119a != null) {
            String str5 = gVar6.f18120b;
            if (str5 != null && (gVar = (g) this.f18167t.get(str5)) != null) {
                this.f18168u = gVar.a(this.f18168u);
            }
            int size3 = this.f18168u.f18130l.size();
            int[] iArr2 = new int[size3];
            for (int i10 = 0; i10 < size3; i10++) {
                iArr2[i10] = ((Integer) this.f18168u.f18130l.get(i10)).intValue();
            }
            int size4 = this.f18168u.f18129k.size();
            float[] fArr2 = new float[size4];
            while (i7 < size4) {
                fArr2[i7] = ((Float) this.f18168u.f18129k.get(i7)).floatValue();
                i7++;
            }
            g gVar7 = this.f18168u;
            RadialGradient radialGradient = new RadialGradient(gVar7.f18126h, gVar7.f18127i, gVar7.f18128j, iArr2, fArr2, Shader.TileMode.CLAMP);
            Matrix matrix2 = this.f18168u.f18131m;
            if (matrix2 != null) {
                radialGradient.setLocalMatrix(matrix2);
            }
            this.f18166s.put(this.f18168u.f18119a, radialGradient);
            HashMap map2 = this.f18167t;
            g gVar8 = this.f18168u;
            map2.put(gVar8.f18119a, gVar8);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startDocument() {
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0322 A[PHI: r0
  0x0322: PHI (r0v50 java.lang.Float) = (r0v45 java.lang.Float), (r0v44 java.lang.Float) binds: [B:136:0x0327, B:132:0x0320] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v60 */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        float fA;
        float f7;
        boolean z6;
        float f8;
        ?? r6;
        m mVar = this;
        Attributes attributes2 = attributes;
        if (!mVar.f18152e) {
            mVar.f18151d.setAlpha(255);
        }
        if (!mVar.f18156i) {
            mVar.f18155h.setAlpha(255);
        }
        float f9 = 0.0f;
        if (mVar.f18172z) {
            if (str2.equals("rect")) {
                Float f10 = mVar.f("x", attributes2);
                if (f10 == null) {
                    f10 = Float.valueOf(0.0f);
                }
                Float f11 = mVar.f("y", attributes2);
                if (f11 == null) {
                    f11 = Float.valueOf(0.0f);
                }
                mVar.f18162o = new RectF(f10.floatValue(), f11.floatValue(), f10.floatValue() + mVar.f("width", attributes2).floatValue(), f11.floatValue() + mVar.f("height", attributes2).floatValue());
                return;
            }
            return;
        }
        if (mVar.A) {
            return;
        }
        if (str2.equals("svg")) {
            mVar.f18150c = mVar.f18149b.beginRecording((int) Math.ceil(mVar.f("width", attributes2).floatValue()), (int) Math.ceil(mVar.f("height", attributes2).floatValue()));
            return;
        }
        if (str2.equals("defs")) {
            mVar.A = true;
            return;
        }
        if (str2.equals("linearGradient")) {
            mVar.f18168u = mVar.e(true, attributes2);
            return;
        }
        if (str2.equals("radialGradient")) {
            mVar.f18168u = mVar.e(false, attributes2);
            return;
        }
        if (str2.equals("stop")) {
            if (mVar.f18168u != null) {
                Float f12 = mVar.f("offset", attributes2);
                f12.floatValue();
                n nVar = new n(o.d(TtmlNode.TAG_STYLE, attributes2));
                String strA = nVar.a("stop-color");
                int i7 = strA != null ? strA.startsWith("#") ? Integer.parseInt(strA.substring(1), 16) : Integer.parseInt(strA, 16) : -16777216;
                String strA2 = nVar.a("stop-opacity");
                int iN = n(i7);
                int iRound = strA2 != null ? iN | (Math.round(Float.parseFloat(strA2) * 255.0f) << 24) : iN | ViewCompat.MEASURED_STATE_MASK;
                mVar.f18168u.f18129k.add(f12);
                mVar.f18168u.f18130l.add(Integer.valueOf(iRound));
                return;
            }
            return;
        }
        if (str2.equals("use")) {
            String value = attributes2.getValue("xlink:href");
            String value2 = attributes2.getValue("transform");
            String value3 = attributes2.getValue("x");
            String value4 = attributes2.getValue("y");
            StringBuilder sb = new StringBuilder();
            sb.append("<g xmlns='http://www.w3.org/2000/svg' xmlns:xlink='http://www.w3.org/1999/xlink' version='1.1'");
            if (value2 != null || value3 != null || value4 != null) {
                sb.append(" transform='");
                if (value2 != null) {
                    sb.append(o.c(value2));
                }
                if (value3 != null || value4 != null) {
                    sb.append("translate(");
                    sb.append(value3 != null ? o.c(value3) : "0");
                    sb.append(",");
                    sb.append(value4 != null ? o.c(value4) : "0");
                    sb.append(")");
                }
                sb.append("'");
            }
            for (int i8 = 0; i8 < attributes.getLength(); i8++) {
                String qName = attributes2.getQName(i8);
                if (!"x".equals(qName) && !"y".equals(qName) && !"width".equals(qName) && !"height".equals(qName) && !"xlink:href".equals(qName) && !"transform".equals(qName)) {
                    sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb.append(qName);
                    sb.append("='");
                    sb.append(o.c(attributes2.getValue(i8)));
                    sb.append("'");
                }
            }
            sb.append(">");
            sb.append((String) mVar.f18148a.get(value.substring(1)));
            sb.append("</g>");
            InputSource inputSource = new InputSource(new StringReader(sb.toString()));
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                xMLReader.setContentHandler(mVar);
                xMLReader.parse(inputSource);
                return;
            } catch (Exception e7) {
                e7.printStackTrace();
                return;
            }
        }
        if (str2.equals("g")) {
            if ("bounds".equalsIgnoreCase(o.d("id", attributes2))) {
                r6 = 1;
                mVar.f18172z = true;
            } else {
                r6 = 1;
            }
            if (mVar.f18170x) {
                mVar.f18171y += r6;
            }
            if ("none".equals(o.d("display", attributes2)) && !mVar.f18170x) {
                mVar.f18170x = r6;
                mVar.f18171y = r6;
            }
            mVar.l(attributes2);
            k kVar = new k(attributes2);
            mVar.f18157j.push(new Paint(mVar.f18155h));
            mVar.f18153f.push(new Paint(mVar.f18151d));
            mVar.f18158k.push(Boolean.valueOf(mVar.f18156i));
            mVar.f18154g.push(Boolean.valueOf(mVar.f18152e));
            mVar.f18160m.push(Float.valueOf(mVar.f18159l));
            Float f13 = mVar.f("opacity", attributes2);
            if (f13 != null) {
                mVar.f18159l *= f13.floatValue();
            }
            mVar.d(attributes2, mVar.f18155h);
            mVar.d(attributes2, mVar.f18151d);
            mVar.b(kVar, mVar.f18166s);
            mVar.c(kVar);
            mVar.f18156i |= kVar.c("fill") != null;
            mVar.f18152e |= kVar.c("stroke") != null;
            return;
        }
        boolean z7 = mVar.f18170x;
        j jVarB = null;
        if (!z7 && str2.equals("rect")) {
            Float fValueOf = Float.valueOf(0.0f);
            Float fA2 = mVar.a("x", attributes2, fValueOf);
            Float fA3 = mVar.a("y", attributes2, fValueOf);
            Float f14 = mVar.f("width", attributes2);
            Float f15 = mVar.f("height", attributes2);
            Float fA4 = mVar.a("rx", attributes2, null);
            Float fA5 = mVar.a("ry", attributes2, null);
            if (fA4 != null) {
                fValueOf = fA4;
                if (fA5 == null) {
                    fA5 = fValueOf;
                }
            } else if (fA5 == null) {
                fA5 = fValueOf;
            } else {
                fValueOf = fA5;
            }
            mVar.l(attributes2);
            k kVar2 = new k(attributes2);
            if (mVar.b(kVar2, mVar.f18166s)) {
                mVar.j(fA2.floatValue(), fA3.floatValue(), f14.floatValue(), f15.floatValue());
                if (fValueOf.floatValue() > 0.0f || fA5.floatValue() > 0.0f) {
                    mVar.f18161n.set(fA2.floatValue(), fA3.floatValue(), fA2.floatValue() + f14.floatValue(), fA3.floatValue() + f15.floatValue());
                    mVar.f18150c.drawRoundRect(mVar.f18161n, fValueOf.floatValue(), fA5.floatValue(), mVar.f18155h);
                } else {
                    mVar.f18150c.drawRect(fA2.floatValue(), fA3.floatValue(), f14.floatValue() + fA2.floatValue(), f15.floatValue() + fA3.floatValue(), mVar.f18155h);
                }
            }
            if (mVar.c(kVar2)) {
                if (fValueOf.floatValue() > 0.0f || fA5.floatValue() > 0.0f) {
                    mVar.f18161n.set(fA2.floatValue(), fA3.floatValue(), fA2.floatValue() + f14.floatValue(), fA3.floatValue() + f15.floatValue());
                    mVar.f18150c.drawRoundRect(mVar.f18161n, fValueOf.floatValue(), fA5.floatValue(), mVar.f18151d);
                } else {
                    mVar.f18150c.drawRect(fA2.floatValue(), fA3.floatValue(), fA2.floatValue() + f14.floatValue(), fA3.floatValue() + f15.floatValue(), mVar.f18151d);
                }
            }
            k();
            return;
        }
        if (!z7 && str2.equals("image")) {
            String strD = o.d(SVGParser.XML_STYLESHEET_ATTR_HREF, attributes2);
            if (!strD.startsWith("data") || strD.indexOf("base64") <= 0) {
                return;
            }
            String strSubstring = strD.substring(strD.indexOf(",") + 1);
            Float fValueOf2 = Float.valueOf(0.0f);
            Float fA6 = mVar.a("x", attributes2, fValueOf2);
            Float fA7 = mVar.a("y", attributes2, fValueOf2);
            Float fA8 = mVar.a("width", attributes2, fValueOf2);
            Float fA9 = mVar.a("height", attributes2, fValueOf2);
            mVar.l(attributes2);
            mVar.j(fA6.floatValue(), fA7.floatValue(), fA8.floatValue(), fA9.floatValue());
            Canvas canvas = mVar.f18150c;
            float fFloatValue = fA6.floatValue();
            float fFloatValue2 = fA7.floatValue();
            float fFloatValue3 = fA8.floatValue();
            float fFloatValue4 = fA9.floatValue();
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.prepareToDraw();
                Paint paint = new Paint(3);
                RectF rectF = new RectF(fFloatValue, fFloatValue2, fFloatValue3 + fFloatValue, fFloatValue4 + fFloatValue2);
                canvas.clipRect(rectF, Region.Op.REPLACE);
                canvas.drawBitmap(bitmapDecodeByteArray, (Rect) null, rectF, paint);
                bitmapDecodeByteArray.recycle();
            }
            k();
            return;
        }
        if (!z7 && str2.equals("line")) {
            Float f16 = mVar.f("x1", attributes2);
            Float f17 = mVar.f("x2", attributes2);
            Float f18 = mVar.f("y1", attributes2);
            Float f19 = mVar.f("y2", attributes2);
            if (mVar.c(new k(attributes2))) {
                mVar.l(attributes2);
                mVar.i(f16.floatValue(), f18.floatValue());
                mVar.i(f17.floatValue(), f19.floatValue());
                mVar.f18150c.drawLine(f16.floatValue(), f18.floatValue(), f17.floatValue(), f19.floatValue(), mVar.f18151d);
                k();
                return;
            }
            return;
        }
        if (!z7 && str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
            Float f20 = mVar.f("cx", attributes2);
            Float f21 = mVar.f("cy", attributes2);
            Float f22 = mVar.f("r", attributes2);
            if (f20 == null || f21 == null || f22 == null) {
                return;
            }
            mVar.l(attributes2);
            k kVar3 = new k(attributes2);
            if (mVar.b(kVar3, mVar.f18166s)) {
                mVar.i(f20.floatValue() - f22.floatValue(), f21.floatValue() - f22.floatValue());
                mVar.i(f20.floatValue() + f22.floatValue(), f21.floatValue() + f22.floatValue());
                mVar.f18150c.drawCircle(f20.floatValue(), f21.floatValue(), f22.floatValue(), mVar.f18155h);
            }
            if (mVar.c(kVar3)) {
                mVar.f18150c.drawCircle(f20.floatValue(), f21.floatValue(), f22.floatValue(), mVar.f18151d);
            }
            k();
            return;
        }
        if (!z7 && str2.equals("ellipse")) {
            Float f23 = mVar.f("cx", attributes2);
            Float f24 = mVar.f("cy", attributes2);
            Float f25 = mVar.f("rx", attributes2);
            Float f26 = mVar.f("ry", attributes2);
            if (f23 == null || f24 == null || f25 == null || f26 == null) {
                return;
            }
            mVar.l(attributes2);
            k kVar4 = new k(attributes2);
            mVar.f18161n.set(f23.floatValue() - f25.floatValue(), f24.floatValue() - f26.floatValue(), f23.floatValue() + f25.floatValue(), f24.floatValue() + f26.floatValue());
            if (mVar.b(kVar4, mVar.f18166s)) {
                mVar.i(f23.floatValue() - f25.floatValue(), f24.floatValue() - f26.floatValue());
                mVar.i(f23.floatValue() + f25.floatValue(), f24.floatValue() + f26.floatValue());
                mVar.f18150c.drawOval(mVar.f18161n, mVar.f18155h);
            }
            if (mVar.c(kVar4)) {
                mVar.f18150c.drawOval(mVar.f18161n, mVar.f18151d);
            }
            k();
            return;
        }
        if (!z7 && (str2.equals(TilequeryCriteria.TILEQUERY_GEOMETRY_POLYGON) || str2.equals(DirectionsCriteria.GEOMETRY_POLYLINE))) {
            int length = attributes.getLength();
            for (int i9 = 0; i9 < length; i9++) {
                if (attributes2.getLocalName(i9).equals("points")) {
                    jVarB = o.b(attributes2.getValue(i9));
                    break;
                }
            }
            if (jVarB != null) {
                Path path = new Path();
                ArrayList arrayList = jVarB.f18137a;
                if (arrayList.size() > 1) {
                    mVar.l(attributes2);
                    k kVar5 = new k(attributes2);
                    path.moveTo(((Float) arrayList.get(0)).floatValue(), ((Float) arrayList.get(1)).floatValue());
                    for (int i10 = 2; i10 < arrayList.size(); i10 += 2) {
                        path.lineTo(((Float) arrayList.get(i10)).floatValue(), ((Float) arrayList.get(i10 + 1)).floatValue());
                    }
                    if (str2.equals(TilequeryCriteria.TILEQUERY_GEOMETRY_POLYGON)) {
                        path.close();
                    }
                    if (mVar.b(kVar5, mVar.f18166s)) {
                        mVar.h(path);
                        mVar.f18150c.drawPath(path, mVar.f18155h);
                    }
                    if (mVar.c(kVar5)) {
                        mVar.f18150c.drawPath(path, mVar.f18151d);
                    }
                    k();
                    return;
                }
                return;
            }
            return;
        }
        boolean z8 = false;
        if (z7 || !str2.equals(FileDownloadModel.PATH)) {
            if (!z7 && str2.equals("text")) {
                mVar.l(attributes2);
                mVar.f18169v = new l(mVar, attributes2);
                return;
            }
            if (z7) {
                return;
            }
            String str4 = "";
            for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                str4 = str4 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + attributes2.getLocalName(i11) + "='" + attributes2.getValue(i11) + "'";
            }
            return;
        }
        String strD2 = o.d("d", attributes2);
        int length2 = strD2.length();
        a aVar = new a(strD2);
        aVar.c();
        Path path2 = new Path();
        RectF rectF2 = new RectF();
        char c7 = 'x';
        float f27 = 0.0f;
        float f28 = 0.0f;
        float f29 = 0.0f;
        float f30 = 0.0f;
        float f31 = 0.0f;
        float f32 = 0.0f;
        while (true) {
            int i12 = aVar.f18107a;
            if (i12 >= length2) {
                Path path3 = path2;
                mVar.l(attributes2);
                k kVar6 = new k(attributes2);
                if (mVar.b(kVar6, mVar.f18166s)) {
                    mVar.h(path3);
                    mVar.f18150c.drawPath(path3, mVar.f18155h);
                }
                if (mVar.c(kVar6)) {
                    mVar.f18150c.drawPath(path3, mVar.f18151d);
                }
                k();
                return;
            }
            char cCharAt = strD2.charAt(i12);
            if (!Character.isDigit(cCharAt) && cCharAt != '.' && cCharAt != '-') {
                aVar.b();
                c7 = cCharAt;
            } else if (c7 == 'M') {
                c7 = 'L';
            } else if (c7 == 'm') {
                c7 = 'l';
            }
            path2.computeBounds(rectF2, true);
            switch (c7) {
                case 'A':
                case 'a':
                    float fA10 = aVar.a();
                    float fA11 = aVar.a();
                    float fA12 = aVar.a();
                    int iA = (int) aVar.a();
                    int iA2 = (int) aVar.a();
                    float fA13 = aVar.a();
                    float fA14 = aVar.a();
                    if (c7 == 'a') {
                        fA13 += f28;
                        fA14 += f29;
                    }
                    float f33 = fA13;
                    float f34 = fA14;
                    float f35 = f27;
                    double d7 = f28;
                    float f36 = f30;
                    double d8 = f29;
                    double d9 = fA10;
                    double d10 = fA11;
                    a aVar2 = aVar;
                    Path path4 = path2;
                    double d11 = fA12;
                    boolean z9 = iA == 1;
                    boolean z10 = iA2 == 1;
                    double radians = Math.toRadians(d11 % 360.0d);
                    double dCos = Math.cos(radians);
                    double dSin = Math.sin(radians);
                    boolean z11 = z10;
                    boolean z12 = z9;
                    double d12 = f33;
                    double d13 = (d7 - d12) / 2.0d;
                    aVar = aVar2;
                    double d14 = f34;
                    double d15 = (d8 - d14) / 2.0d;
                    double dAbs = Math.abs(d9);
                    double d16 = dAbs * dAbs;
                    double dAbs2 = Math.abs(d10);
                    double d17 = dAbs2 * dAbs2;
                    double d18 = ((-dSin) * d13) + (d15 * dCos);
                    double d19 = d18 * d18;
                    double d20 = (dCos * d13) + (dSin * d15);
                    double d21 = d20 * d20;
                    double d22 = (d21 / d16) + (d19 / d17);
                    if (d22 > 1.0d) {
                        dAbs *= Math.sqrt(d22);
                        dAbs2 *= Math.sqrt(d22);
                        d17 = dAbs2 * dAbs2;
                        d16 = dAbs * dAbs;
                    }
                    double d23 = z12 == z11 ? -1.0d : 1.0d;
                    double d24 = d19 * d16;
                    double d25 = d21 * d17;
                    double d26 = (((d16 * d17) - d24) - d25) / (d24 + d25);
                    if (d26 < 0.0d) {
                        d26 = 0.0d;
                    }
                    double dSqrt = d23 * Math.sqrt(d26);
                    double d27 = (d7 + d12) / 2.0d;
                    double d28 = (d8 + d14) / 2.0d;
                    double d29 = ((dAbs * d18) / dAbs2) * dSqrt;
                    double d30 = dCos * d29;
                    double d31 = dSqrt * (-((dAbs2 * d20) / dAbs));
                    double d32 = dSin * d31;
                    double d33 = dSin * d29;
                    double d34 = dCos * d31;
                    double d35 = d20 - d29;
                    double d36 = -d20;
                    double d37 = -d18;
                    double d38 = (d18 - d31) / dAbs2;
                    double d39 = d35 / dAbs;
                    double d40 = (d39 * d39) + (d38 * d38);
                    double dAcos = (d38 < 0.0d ? -1.0d : 1.0d) * Math.acos(d39 / Math.sqrt(d40));
                    double d41 = (d37 - d31) / dAbs2;
                    double d42 = (d36 - d29) / dAbs;
                    double d43 = (d39 * d41) - (d38 * d42) < 0.0d ? -1.0d : 1.0d;
                    double degrees = Math.toDegrees(dAcos);
                    double degrees2 = Math.toDegrees(d43 * Math.acos(((d39 * d42) + (d38 * d41)) / Math.sqrt(d40 * ((d42 * d42) + (d41 * d41)))));
                    if (iA2 != 1) {
                        if (degrees2 > 0.0d) {
                            degrees2 -= 360.0d;
                        }
                    } else if (degrees2 < 0.0d) {
                        degrees2 += 360.0d;
                    }
                    double d44 = d28 + d33 + d34;
                    double d45 = d27 + (d30 - d32);
                    float f37 = (float) (degrees2 % 360.0d);
                    path2 = path4;
                    path2.addArc(new RectF((float) (d45 - dAbs), (float) (d44 - dAbs2), (float) (d45 + dAbs), (float) (d44 + dAbs2)), (float) (degrees % 360.0d), f37);
                    f27 = f35;
                    f30 = f36;
                    f29 = f34;
                    fA = f33;
                    z6 = false;
                    break;
                case 'C':
                case 'c':
                    float fA15 = aVar.a();
                    float fA16 = aVar.a();
                    float fA17 = aVar.a();
                    float fA18 = aVar.a();
                    float fA19 = aVar.a();
                    float fA20 = aVar.a();
                    if (c7 == 'c') {
                        fA15 += f28;
                        fA17 += f28;
                        fA19 += f28;
                        fA16 += f29;
                        fA18 += f29;
                        fA20 += f29;
                    }
                    float f38 = fA18;
                    float f39 = fA19;
                    float f40 = fA20;
                    f30 = fA17;
                    path2.cubicTo(fA15, fA16, f30, f38, f39, f40);
                    f27 = f38;
                    fA = f39;
                    f29 = f40;
                    z6 = true;
                    length2 = length2;
                    path2 = path2;
                    break;
                case 'H':
                case 'h':
                    fA = aVar.a();
                    if (c7 == 'h') {
                        path2.rLineTo(fA, 0.0f);
                        f7 = f28 + fA;
                        fA = f7;
                        z6 = false;
                        aVar = aVar;
                    } else {
                        path2.lineTo(fA, f29);
                        aVar = aVar;
                        path2 = path2;
                        z6 = false;
                    }
                    break;
                case 'L':
                case 'l':
                    fA = aVar.a();
                    float fA21 = aVar.a();
                    if (c7 == 'l') {
                        path2.rLineTo(fA, fA21);
                        f7 = f28 + fA;
                        f29 += fA21;
                        fA = f7;
                        z6 = false;
                        aVar = aVar;
                    } else {
                        path2.lineTo(fA, fA21);
                        aVar = aVar;
                        path2 = path2;
                        f29 = fA21;
                        z6 = false;
                    }
                    break;
                case 'M':
                case 'm':
                    float fA22 = aVar.a();
                    float fA23 = aVar.a();
                    if (c7 == 'm') {
                        path2.rMoveTo(fA22, fA23);
                        f8 = f28 + fA22;
                        f29 += fA23;
                    } else {
                        path2.moveTo(fA22, fA23);
                        f8 = fA22;
                        f29 = fA23;
                    }
                    fA = f8;
                    f32 = fA;
                    f31 = f29;
                    z6 = false;
                    aVar = aVar;
                    break;
                case 'Q':
                case 'q':
                    float fA24 = aVar.a();
                    float fA25 = aVar.a();
                    float fA26 = aVar.a();
                    float fA27 = aVar.a();
                    if (c7 == 'q') {
                        fA26 += f28;
                        fA27 += f29;
                        fA24 += f28;
                        fA25 += f29;
                    }
                    float f41 = fA24;
                    fA = fA26;
                    float f42 = fA27;
                    f30 = f41;
                    path2.cubicTo(f28, f29, f30, fA25, fA, f42);
                    f27 = fA25;
                    f29 = f42;
                    z6 = true;
                    length2 = length2;
                    path2 = path2;
                    break;
                case 'S':
                case 's':
                    float f43 = f29 + f29;
                    float f44 = f28 + f28;
                    float fA28 = aVar.a();
                    float fA29 = aVar.a();
                    float fA30 = aVar.a();
                    float fA31 = aVar.a();
                    if (c7 == 's') {
                        fA28 += f28;
                        fA30 += f28;
                        fA29 += f29;
                        fA31 += f29;
                    }
                    float f45 = fA29;
                    f30 = fA28;
                    path2.cubicTo(f44 - f30, f43 - f27, f30, f45, fA30, fA31);
                    fA = fA30;
                    f29 = fA31;
                    f27 = f45;
                    z6 = true;
                    length2 = length2;
                    path2 = path2;
                    break;
                case 'T':
                case 't':
                    float f46 = f29 + f29;
                    float f47 = f28 + f28;
                    float fA32 = aVar.a();
                    float fA33 = aVar.a();
                    if (c7 == 't') {
                        fA32 += f28;
                        fA33 += f29;
                    }
                    fA = fA32;
                    float f48 = f46 - f27;
                    f30 = f47 - f30;
                    path2.cubicTo(f28, f29, f30, f48, fA, fA33);
                    f29 = fA33;
                    f27 = f48;
                    z6 = true;
                    length2 = length2;
                    path2 = path2;
                    break;
                case 'V':
                case 'v':
                    float fA34 = aVar.a();
                    if (c7 == 'v') {
                        path2.rLineTo(f9, fA34);
                        f29 += fA34;
                        strD2 = strD2;
                        length2 = length2;
                        path2 = path2;
                        rectF2 = rectF2;
                        z6 = z8;
                        c7 = c7;
                        fA = f28;
                    } else {
                        path2.lineTo(f28, fA34);
                        strD2 = strD2;
                        length2 = length2;
                        path2 = path2;
                        rectF2 = rectF2;
                        z6 = z8;
                        c7 = c7;
                        fA = f28;
                        f29 = fA34;
                    }
                    aVar = aVar;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    strD2 = strD2;
                    length2 = length2;
                    aVar = aVar;
                    path2 = path2;
                    rectF2 = rectF2;
                    z6 = z8;
                    c7 = c7;
                    f29 = f31;
                    fA = f32;
                    break;
                default:
                    aVar.b();
                    strD2 = strD2;
                    length2 = length2;
                    path2 = path2;
                    rectF2 = rectF2;
                    z6 = z8;
                    c7 = c7;
                    fA = f28;
                    aVar = aVar;
                    break;
            }
            aVar.c();
            if (true != z6) {
                f27 = f29;
            }
            if (true != z6) {
                f30 = fA;
            }
            mVar = this;
            strD2 = strD2;
            attributes2 = attributes;
            path2 = path2;
            aVar = aVar;
            rectF2 = rectF2;
            length2 = length2;
            c7 = c7;
            f9 = 0.0f;
            f28 = fA;
            z8 = false;
        }
    }
}
