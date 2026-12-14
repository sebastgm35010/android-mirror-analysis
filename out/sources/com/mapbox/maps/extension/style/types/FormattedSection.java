package com.mapbox.maps.extension.style.types;

import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JB\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0019HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\r\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b,R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R&\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/mapbox/maps/extension/style/types/FormattedSection;", "", "text", "", "fontScale", "", "fontStack", "", "textColor", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;)V", "getFontScale", "()Ljava/lang/Double;", "setFontScale", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getFontStack", "()Ljava/util/List;", "setFontStack", "(Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getTextColor", "setTextColor", "(Ljava/lang/String;)V", EasyDriveProp.VALUE, "", "textColorAsInt", "getTextColorAsInt", "()I", "setTextColorAsInt", "(I)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;)Lcom/mapbox/maps/extension/style/types/FormattedSection;", "equals", "", "other", "hashCode", "toString", "toValue", "Lcom/mapbox/bindgen/Value;", "toValue$extension_style_publicRelease", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class FormattedSection {

    @Nullable
    private Double fontScale;

    @Nullable
    private List<String> fontStack;

    @NotNull
    private final String text;

    @Nullable
    private String textColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FormattedSection(@NotNull String text) {
        this(text, null, null, null, 14, null);
        Intrinsics.j(text, "text");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormattedSection copy$default(FormattedSection formattedSection, String str, Double d7, List list, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = formattedSection.text;
        }
        if ((i7 & 2) != 0) {
            d7 = formattedSection.fontScale;
        }
        if ((i7 & 4) != 0) {
            list = formattedSection.fontStack;
        }
        if ((i7 & 8) != 0) {
            str2 = formattedSection.textColor;
        }
        return formattedSection.copy(str, d7, list, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getFontScale() {
        return this.fontScale;
    }

    @Nullable
    public final List<String> component3() {
        return this.fontStack;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final FormattedSection copy(@NotNull String text, @Nullable Double fontScale, @Nullable List<String> fontStack, @Nullable String textColor) {
        Intrinsics.j(text, "text");
        return new FormattedSection(text, fontScale, fontStack, textColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormattedSection)) {
            return false;
        }
        FormattedSection formattedSection = (FormattedSection) other;
        return Intrinsics.e(this.text, formattedSection.text) && Intrinsics.e(this.fontScale, formattedSection.fontScale) && Intrinsics.e(this.fontStack, formattedSection.fontStack) && Intrinsics.e(this.textColor, formattedSection.textColor);
    }

    @Nullable
    public final Double getFontScale() {
        return this.fontScale;
    }

    @Nullable
    public final List<String> getFontStack() {
        return this.fontStack;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    @ColorInt
    public final int getTextColorAsInt() {
        Integer numRgbaToColor;
        String str = this.textColor;
        if (str == null || (numRgbaToColor = ColorUtils.INSTANCE.rgbaToColor(str)) == null) {
            throw new IllegalStateException("Property textColor is not set.");
        }
        return numRgbaToColor.intValue();
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Double d7 = this.fontScale;
        int iHashCode2 = (iHashCode + (d7 == null ? 0 : d7.hashCode())) * 31;
        List<String> list = this.fontStack;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.textColor;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final void setFontScale(@Nullable Double d7) {
        this.fontScale = d7;
    }

    public final void setFontStack(@Nullable List<String> list) {
        this.fontStack = list;
    }

    public final void setTextColor(@Nullable String str) {
        this.textColor = str;
    }

    public final void setTextColorAsInt(@ColorInt int i7) {
        this.textColor = ColorUtils.INSTANCE.colorToRgbaString(i7);
    }

    @NotNull
    public String toString() {
        return "FormattedSection(text=" + this.text + ", fontScale=" + this.fontScale + ", fontStack=" + this.fontStack + ", textColor=" + ((Object) this.textColor) + ')';
    }

    @NotNull
    public final Value toValue$extension_style_publicRelease() {
        HashMap map = new HashMap();
        Double d7 = this.fontScale;
        if (d7 != null) {
            map.put("font-scale", new Value(d7.doubleValue()));
        }
        List<String> list = this.fontStack;
        if (list != null) {
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(g.v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value((String) it.next()));
            }
            map.put("text-font", new Value((List<Value>) arrayList));
        }
        String str = this.textColor;
        if (str != null) {
            map.put(PointAnnotationOptions.PROPERTY_TEXT_COLOR, new Value(str));
        }
        return new Value((List<Value>) f.n(new Value(this.text), new Value((HashMap<String, Value>) map)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FormattedSection(@NotNull String text, @Nullable Double d7) {
        this(text, d7, null, null, 12, null);
        Intrinsics.j(text, "text");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FormattedSection(@NotNull String text, @Nullable Double d7, @Nullable List<String> list) {
        this(text, d7, list, null, 8, null);
        Intrinsics.j(text, "text");
    }

    @JvmOverloads
    public FormattedSection(@NotNull String text, @Nullable Double d7, @Nullable List<String> list, @Nullable String str) {
        Intrinsics.j(text, "text");
        this.text = text;
        this.fontScale = d7;
        this.fontStack = list;
        this.textColor = str;
    }

    public /* synthetic */ FormattedSection(String str, Double d7, List list, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : d7, (i7 & 4) != 0 ? null : list, (i7 & 8) != 0 ? null : str2);
    }
}
