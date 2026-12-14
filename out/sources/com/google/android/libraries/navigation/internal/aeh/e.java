package com.google.android.libraries.navigation.internal.aeh;

import android.graphics.Picture;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f18113a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18115c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f18116d = 72.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18114b = false;

    public final b a() throws d {
        InputStream inputStream = this.f18113a;
        if (inputStream == null) {
            throw new IllegalStateException("No input SVG provided");
        }
        boolean z6 = this.f18115c;
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            Picture picture = new Picture();
            m mVar = new m(picture);
            mVar.f18164q = 72.0f;
            if (z6) {
                xMLReader.setContentHandler(mVar);
                xMLReader.parse(new InputSource(inputStream));
            } else {
                f fVar = new f(inputStream);
                i iVar = new i();
                xMLReader.setContentHandler(iVar);
                xMLReader.parse(new InputSource(fVar.a()));
                mVar.f18148a = iVar.f18135a;
                xMLReader.setContentHandler(mVar);
                xMLReader.parse(new InputSource(fVar.a()));
            }
            b bVar = new b(picture);
            float f7 = mVar.f18163p.top;
            if (this.f18114b) {
                try {
                    this.f18113a.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return bVar;
        } catch (Exception e8) {
            throw new d(e8);
        }
    }

    public final void b() {
        this.f18115c = true;
    }
}
