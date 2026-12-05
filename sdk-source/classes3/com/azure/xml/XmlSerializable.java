package com.azure.xml;

import com.azure.xml.XmlSerializable;
import javax.xml.stream.XMLStreamException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface XmlSerializable<T extends XmlSerializable<T>> {
    static <T extends XmlSerializable<T>> T fromXml(XmlReader xmlReader) throws XMLStreamException {
        throw new UnsupportedOperationException("Implementation of XmlSerializable must define this factory method.");
    }

    XmlWriter toXml(XmlWriter xmlWriter) throws XMLStreamException;

    XmlWriter toXml(XmlWriter xmlWriter, String str) throws XMLStreamException;

    static <T extends XmlSerializable<T>> T fromXml(XmlReader xmlReader, String str) throws XMLStreamException {
        throw new UnsupportedOperationException("Implementation of XmlSerializable must define this factory method.");
    }
}
