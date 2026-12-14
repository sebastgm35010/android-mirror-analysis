package com.hp.hpl.sparta;

/* JADX INFO: loaded from: classes5.dex */
public interface ParseHandler {
    void characters(char[] cArr, int i7, int i8) throws ParseException;

    void endDocument() throws ParseException;

    void endElement(Element element) throws ParseException;

    ParseSource getParseSource();

    void setParseSource(ParseSource parseSource);

    void startDocument() throws ParseException;

    void startElement(Element element) throws ParseException;
}
