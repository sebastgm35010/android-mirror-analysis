package com.mapbox.maps.extension.style.types;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002J'\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\fJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0011"}, d2 = {"Lcom/mapbox/maps/extension/style/types/Formatted;", "Ljava/util/ArrayList;", "Lcom/mapbox/maps/extension/style/types/FormattedSection;", "Lkotlin/collections/ArrayList;", "()V", "formattedSection", "", "section", "text", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getTextAsString", "toValue", "Lcom/mapbox/bindgen/Value;", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Formatted extends ArrayList<FormattedSection> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0002\b\u00030\tj\u0006\u0012\u0002\b\u0003`\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/extension/style/types/Formatted$Companion;", "", "()V", "fromExpression", "Lcom/mapbox/maps/extension/style/types/Formatted;", "expression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "fromProperty", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Formatted fromExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            Object objUnwrapToAny = TypeUtilsKt.unwrapToAny(expression);
            if (objUnwrapToAny instanceof ArrayList) {
                return fromProperty((ArrayList) objUnwrapToAny);
            }
            throw new UnsupportedOperationException("Requested type " + ((Object) ArrayList.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
        }

        @NotNull
        public final Formatted fromProperty(@NotNull ArrayList<?> list) {
            Intrinsics.j(list, "list");
            Formatted formatted = new Formatted();
            if (Intrinsics.e(k.I(list), "format")) {
                int i7 = 0;
                for (Object element : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        f.u();
                    }
                    if (element instanceof String) {
                        Intrinsics.i(element, "element");
                        FormattedSection formattedSection = new FormattedSection((String) element, null, null, null, 14, null);
                        Object obj = list.get(i8);
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<*, *>{ kotlin.collections.TypeAliasesKt.HashMap<*, *> }");
                        }
                        HashMap map = (HashMap) obj;
                        Set setKeySet = map.keySet();
                        Intrinsics.i(setKeySet, "optionsMap.keys");
                        for (Object key : setKeySet) {
                            if (Intrinsics.e(key, PointAnnotationOptions.PROPERTY_TEXT_COLOR)) {
                                Intrinsics.i(key, "key");
                                Object obj2 = map.get(key);
                                if (obj2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                                }
                                final ArrayList arrayList = (ArrayList) obj2;
                                if (Intrinsics.e(k.I(arrayList), "rgba")) {
                                    formattedSection.setTextColor(ColorUtils.INSTANCE.rgbaExpressionToColorString(ExpressionDslKt.rgba(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.maps.extension.style.types.Formatted$Companion$fromProperty$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                            invoke((Expression.ExpressionBuilder) obj3);
                                            return Unit.f48771a;
                                        }

                                        public final void invoke(@NotNull Expression.ExpressionBuilder rgba) {
                                            Intrinsics.j(rgba, "$this$rgba");
                                            Object obj3 = arrayList.get(0);
                                            if (obj3 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                                            }
                                            rgba.literal(((Double) obj3).doubleValue());
                                            Object obj4 = arrayList.get(1);
                                            if (obj4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                                            }
                                            rgba.literal(((Double) obj4).doubleValue());
                                            Object obj5 = arrayList.get(2);
                                            if (obj5 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                                            }
                                            rgba.literal(((Double) obj5).doubleValue());
                                            Object obj6 = arrayList.get(3);
                                            if (obj6 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                                            }
                                            rgba.literal(((Double) obj6).doubleValue());
                                        }
                                    })));
                                }
                            } else if (Intrinsics.e(key, "font-scale")) {
                                Intrinsics.i(key, "key");
                                Object obj3 = map.get(key);
                                if (obj3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                                }
                                formattedSection.setFontScale((Double) obj3);
                            } else if (Intrinsics.e(key, "text-font")) {
                                Intrinsics.i(key, "key");
                                Object obj4 = map.get(key);
                                if (obj4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                                }
                                ArrayList arrayList2 = (ArrayList) obj4;
                                if (Intrinsics.e(k.I(arrayList2), "literal")) {
                                    Object objR0 = CollectionsKt___CollectionsKt.r0(arrayList2);
                                    if (objR0 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                                    }
                                    formattedSection.setFontStack((ArrayList) objR0);
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                        formatted.add(formattedSection);
                    }
                    i7 = i8;
                }
            }
            return formatted;
        }

        private Companion() {
        }
    }

    public /* bridge */ boolean contains(FormattedSection formattedSection) {
        return super.contains((Object) formattedSection);
    }

    public final void formattedSection(@NotNull String text, @NotNull Function1<? super FormattedSection, Unit> block) {
        Intrinsics.j(text, "text");
        Intrinsics.j(block, "block");
        FormattedSection formattedSection = new FormattedSection(text, null, null, null, 14, null);
        block.invoke(formattedSection);
        add(formattedSection);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @NotNull
    public final String getTextAsString() {
        StringBuilder sb = new StringBuilder();
        Iterator<FormattedSection> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().getText());
        }
        String string = sb.toString();
        Intrinsics.i(string, "stringBuilder.toString()");
        return string;
    }

    public /* bridge */ int indexOf(FormattedSection formattedSection) {
        return super.indexOf((Object) formattedSection);
    }

    public /* bridge */ int lastIndexOf(FormattedSection formattedSection) {
        return super.lastIndexOf((Object) formattedSection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ FormattedSection remove(int i7) {
        return removeAt(i7);
    }

    public /* bridge */ FormattedSection removeAt(int i7) {
        return (FormattedSection) super.remove(i7);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public final Value toValue() {
        ArrayList arrayList = new ArrayList(g.v(this, 10));
        Iterator<FormattedSection> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toValue$extension_style_publicRelease());
        }
        return new Value((List<Value>) arrayList);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof FormattedSection) {
            return contains((FormattedSection) obj);
        }
        return false;
    }

    public final void formattedSection(@NotNull FormattedSection section) {
        Intrinsics.j(section, "section");
        add(section);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof FormattedSection) {
            return indexOf((FormattedSection) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof FormattedSection) {
            return lastIndexOf((FormattedSection) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(FormattedSection formattedSection) {
        return super.remove((Object) formattedSection);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof FormattedSection) {
            return remove((FormattedSection) obj);
        }
        return false;
    }
}
