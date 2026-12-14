package com.google.android.libraries.navigation.internal.aeh;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.Stack;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes4.dex */
final class i extends DefaultHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap f18135a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Stack f18136b = new Stack();

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        if (this.f18136b.size() > 0) {
            h hVar = (h) this.f18136b.lastElement();
            hVar.f18134c.append("</");
            hVar.f18134c.append(str2);
            hVar.f18134c.append(">");
            int i7 = hVar.f18133b - 1;
            hVar.f18133b = i7;
            if (i7 == 0) {
                String string = hVar.f18134c.toString();
                this.f18135a.put(hVar.f18132a, string);
                this.f18136b.pop();
                if (this.f18136b.size() > 0) {
                    ((h) this.f18136b.lastElement()).f18134c.append(string);
                }
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        String value = attributes.getValue("id");
        if (value != null) {
            this.f18136b.push(new h(value));
        }
        if (this.f18136b.size() > 0) {
            h hVar = (h) this.f18136b.lastElement();
            hVar.f18133b++;
            StringBuilder sb = hVar.f18134c;
            sb.append("<");
            sb.append(str2);
            for (int i7 = 0; i7 < attributes.getLength(); i7++) {
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb.append(attributes.getQName(i7));
                sb.append("='");
                sb.append(o.c(attributes.getValue(i7)));
                sb.append("'");
            }
            sb.append(">");
        }
    }
}
