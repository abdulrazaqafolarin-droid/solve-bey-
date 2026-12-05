package com.azure.xml;

import javax.xml.stream.XMLStreamException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@FunctionalInterface
public interface XmlReadValueCallback<T, R> {
    R read(T t2) throws XMLStreamException;
}
