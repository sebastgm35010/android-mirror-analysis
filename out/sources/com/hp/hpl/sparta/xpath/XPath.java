package com.hp.hpl.sparta.xpath;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class XPath {
    private static final int ASSERTION = 0;
    private static Hashtable cache_ = new Hashtable();
    private boolean absolute_;
    private Stack steps_;
    private String string_;

    private XPath(String str) throws XPathException {
        this(str, new InputStreamReader(new ByteArrayInputStream(str.getBytes())));
    }

    private String generateString() {
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration enumerationElements = this.steps_.elements();
        boolean z6 = true;
        while (enumerationElements.hasMoreElements()) {
            Step step = (Step) enumerationElements.nextElement();
            if (!z6 || this.absolute_) {
                stringBuffer.append('/');
                if (step.isMultiLevel()) {
                    stringBuffer.append('/');
                }
            }
            stringBuffer.append(step.toString());
            z6 = false;
        }
        return stringBuffer.toString();
    }

    public static XPath get(String str) throws XPathException {
        XPath xPath;
        synchronized (cache_) {
            try {
                xPath = (XPath) cache_.get(str);
                if (xPath == null) {
                    xPath = new XPath(str);
                    cache_.put(str, xPath);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xPath;
    }

    public Object clone() {
        int size = this.steps_.size();
        Step[] stepArr = new Step[size];
        Enumeration enumerationElements = this.steps_.elements();
        for (int i7 = 0; i7 < size; i7++) {
            stepArr[i7] = (Step) enumerationElements.nextElement();
        }
        return new XPath(this.absolute_, stepArr);
    }

    public String getIndexingAttrName() throws XPathException {
        BooleanExpr predicate = ((Step) this.steps_.peek()).getPredicate();
        if (predicate instanceof AttrExistsExpr) {
            return ((AttrExistsExpr) predicate).getAttrName();
        }
        throw new XPathException(this, "has no indexing attribute name (must end with predicate of the form [@attrName]");
    }

    public String getIndexingAttrNameOfEquals() throws XPathException {
        BooleanExpr predicate = ((Step) this.steps_.peek()).getPredicate();
        if (predicate instanceof AttrEqualsExpr) {
            return ((AttrEqualsExpr) predicate).getAttrName();
        }
        return null;
    }

    public Enumeration getSteps() {
        return this.steps_.elements();
    }

    public boolean isAbsolute() {
        return this.absolute_;
    }

    public boolean isStringValue() {
        return ((Step) this.steps_.peek()).isStringValue();
    }

    public String toString() {
        if (this.string_ == null) {
            this.string_ = generateString();
        }
        return this.string_;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0051 A[Catch: IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:3:0x000a, B:5:0x002d, B:7:0x0035, B:12:0x0041, B:25:0x006e, B:13:0x0049, B:18:0x0051, B:19:0x005a, B:20:0x005b, B:22:0x0061, B:24:0x0067, B:11:0x003e), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[Catch: IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:3:0x000a, B:5:0x002d, B:7:0x0035, B:12:0x0041, B:25:0x006e, B:13:0x0049, B:18:0x0051, B:19:0x005a, B:20:0x005b, B:22:0x0061, B:24:0x0067, B:11:0x003e), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[Catch: IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:3:0x000a, B:5:0x002d, B:7:0x0035, B:12:0x0041, B:25:0x006e, B:13:0x0049, B:18:0x0051, B:19:0x005a, B:20:0x005b, B:22:0x0061, B:24:0x0067, B:11:0x003e), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x004d A[EDGE_INSN: B:31:0x004d->B:15:0x004d BREAK  A[LOOP:0: B:25:0x006e->B:24:0x0067], SYNTHETIC] */
    private XPath(String str, Reader reader) throws XPathException {
        boolean z6;
        Stack stack;
        Step step;
        int i7;
        boolean z7;
        this.steps_ = new Stack();
        try {
            this.string_ = str;
            SimpleStreamTokenizer simpleStreamTokenizer = new SimpleStreamTokenizer(reader);
            simpleStreamTokenizer.ordinaryChar('/');
            simpleStreamTokenizer.ordinaryChar('.');
            simpleStreamTokenizer.wordChars(':', ':');
            simpleStreamTokenizer.wordChars('_', '_');
            if (simpleStreamTokenizer.nextToken() == 47) {
                this.absolute_ = true;
                if (simpleStreamTokenizer.nextToken() == 47) {
                    simpleStreamTokenizer.nextToken();
                    z6 = true;
                }
                stack = this.steps_;
                step = new Step(this, z6, simpleStreamTokenizer);
                while (true) {
                    stack.push(step);
                    i7 = simpleStreamTokenizer.ttype;
                    if (i7 != 47) {
                        break;
                    }
                    if (simpleStreamTokenizer.nextToken() == 47) {
                        simpleStreamTokenizer.nextToken();
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    stack = this.steps_;
                    step = new Step(this, z7, simpleStreamTokenizer);
                }
                if (i7 == -1) {
                } else {
                    throw new XPathException(this, "at end of XPATH expression", simpleStreamTokenizer, "end of expression");
                }
            }
            this.absolute_ = false;
            z6 = false;
            stack = this.steps_;
            step = new Step(this, z6, simpleStreamTokenizer);
            while (true) {
                stack.push(step);
                i7 = simpleStreamTokenizer.ttype;
                if (i7 != 47) {
                    break;
                    break;
                }
                if (simpleStreamTokenizer.nextToken() == 47) {
                    simpleStreamTokenizer.nextToken();
                    z7 = true;
                } else {
                    z7 = false;
                }
                stack = this.steps_;
                step = new Step(this, z7, simpleStreamTokenizer);
            }
            if (i7 == -1) {
            } else {
                throw new XPathException(this, "at end of XPATH expression", simpleStreamTokenizer, "end of expression");
            }
        } catch (IOException e7) {
            throw new XPathException(this, e7);
        }
    }

    public static XPath get(boolean z6, Step[] stepArr) {
        XPath xPath = new XPath(z6, stepArr);
        String string = xPath.toString();
        synchronized (cache_) {
            try {
                XPath xPath2 = (XPath) cache_.get(string);
                if (xPath2 != null) {
                    return xPath2;
                }
                cache_.put(string, xPath);
                return xPath;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean isStringValue(String str) throws XPathException, IOException {
        return get(str).isStringValue();
    }

    private XPath(boolean z6, Step[] stepArr) {
        this.steps_ = new Stack();
        for (Step step : stepArr) {
            this.steps_.addElement(step);
        }
        this.absolute_ = z6;
        this.string_ = null;
    }
}
