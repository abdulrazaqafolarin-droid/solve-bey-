package com.azure.xml;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.util.Base64;
import java.util.Objects;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class XmlReader implements AutoCloseable {
    public static final XMLInputFactory e;
    public final XMLStreamReader a;
    public XmlToken b;
    public boolean c = true;
    public String d;

    static {
        XMLInputFactory xMLInputFactoryNewInstance = XMLInputFactory.newInstance();
        e = xMLInputFactoryNewInstance;
        Boolean bool = Boolean.FALSE;
        xMLInputFactoryNewInstance.setProperty("javax.xml.stream.isSupportingExternalEntities", bool);
        xMLInputFactoryNewInstance.setProperty("javax.xml.stream.supportDTD", bool);
    }

    public XmlReader(XMLStreamReader xMLStreamReader) {
        Objects.requireNonNull(xMLStreamReader, "'reader' cannot be null.");
        this.a = xMLStreamReader;
        this.b = a(xMLStreamReader.getEventType());
    }

    public static XmlToken a(int i) {
        if (i == 1) {
            return XmlToken.START_ELEMENT;
        }
        if (i == 2) {
            return XmlToken.END_ELEMENT;
        }
        if (i == 7) {
            return XmlToken.START_DOCUMENT;
        }
        if (i == 8) {
            return XmlToken.END_DOCUMENT;
        }
        throw new IllegalStateException("Unknown/unsupported XMLStreamConstants: " + i);
    }

    public static XmlReader fromBytes(byte[] bArr) throws XMLStreamException {
        Objects.requireNonNull(bArr, "'xml' cannot be null.");
        return fromStream(new ByteArrayInputStream(bArr));
    }

    public static XmlReader fromReader(Reader reader) throws XMLStreamException {
        Objects.requireNonNull(reader, "'xml' cannot be null.");
        return new XmlReader(e.createXMLStreamReader(reader));
    }

    public static XmlReader fromStream(InputStream inputStream) throws XMLStreamException {
        Objects.requireNonNull(inputStream, "'xml' cannot be null.");
        return new XmlReader(e.createXMLStreamReader(inputStream));
    }

    public static XmlReader fromString(String str) throws XMLStreamException {
        Objects.requireNonNull(str, "'xml' cannot be null.");
        return fromReader(new StringReader(str));
    }

    public static XmlReader fromXmlStreamReader(XMLStreamReader xMLStreamReader) {
        return new XmlReader(xMLStreamReader);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    public final <T> T b(QName qName, XmlReadValueCallback<XmlReader, T> xmlReadValueCallback) throws XMLStreamException {
        XmlToken xmlTokenCurrentToken = currentToken();
        XmlToken xmlToken = XmlToken.START_ELEMENT;
        if (xmlTokenCurrentToken != xmlToken) {
            nextElement();
        }
        if (currentToken() != xmlToken) {
            throw new IllegalStateException("Illegal start of XML deserialization. Expected 'XmlToken.START_ELEMENT' but it was: 'XmlToken." + currentToken() + "'.");
        }
        QName elementName = getElementName();
        if (Objects.equals(qName, elementName)) {
            return xmlReadValueCallback.read(this);
        }
        throw new IllegalStateException("Expected XML element to be '" + qName + "' but it was: " + elementName + "'.");
    }

    @Override // java.lang.AutoCloseable
    public void close() throws XMLStreamException {
        this.a.close();
    }

    public XmlToken currentToken() {
        return this.b;
    }

    public byte[] getBinaryAttribute(String str, String str2) {
        String stringAttribute = getStringAttribute(str, str2);
        if (stringAttribute == null || stringAttribute.isEmpty()) {
            return null;
        }
        return Base64.getDecoder().decode(stringAttribute);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    public byte[] getBinaryElement() throws XMLStreamException {
        String stringElement = getStringElement();
        if (stringElement == null || stringElement.isEmpty()) {
            return null;
        }
        return Base64.getDecoder().decode(stringElement);
    }

    public boolean getBooleanAttribute(String str, String str2) {
        return Boolean.parseBoolean(getStringAttribute(str, str2));
    }

    public boolean getBooleanElement() throws XMLStreamException {
        return Boolean.parseBoolean(getStringElement());
    }

    public double getDoubleAttribute(String str, String str2) {
        return Double.parseDouble(getStringAttribute(str, str2));
    }

    public double getDoubleElement() throws XMLStreamException {
        return Double.parseDouble(getStringElement());
    }

    public QName getElementName() {
        return this.a.getName();
    }

    public float getFloatAttribute(String str, String str2) {
        return Float.parseFloat(getStringAttribute(str, str2));
    }

    public float getFloatElement() throws XMLStreamException {
        return Float.parseFloat(getStringElement());
    }

    public int getIntAttribute(String str, String str2) {
        return Integer.parseInt(getStringAttribute(str, str2));
    }

    public int getIntElement() throws XMLStreamException {
        return Integer.parseInt(getStringElement());
    }

    public long getLongAttribute(String str, String str2) {
        return Long.parseLong(getStringAttribute(str, str2));
    }

    public long getLongElement() throws XMLStreamException {
        return Long.parseLong(getStringElement());
    }

    public <T> T getNullableAttribute(String str, String str2, XmlReadValueCallback<String, T> xmlReadValueCallback) throws XMLStreamException {
        String stringAttribute = getStringAttribute(str, str2);
        if (stringAttribute == null) {
            return null;
        }
        return xmlReadValueCallback.read(stringAttribute);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    public <T> T getNullableElement(XmlReadValueCallback<String, T> xmlReadValueCallback) throws XMLStreamException {
        String stringElement = getStringElement();
        if (stringElement == null) {
            return null;
        }
        return xmlReadValueCallback.read(stringElement);
    }

    public String getStringAttribute(String str, String str2) {
        String attributeValue = this.a.getAttributeValue(str, str2);
        if ("".equals(attributeValue)) {
            return null;
        }
        return attributeValue;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    public String getStringElement() throws XMLStreamException {
        if (!this.c) {
            return this.d;
        }
        int next = this.a.next();
        String text = null;
        String[] strArr = null;
        int i = 0;
        int length = 0;
        while (next != 2) {
            if (next == 4 || next == 12 || next == 6 || next == 9) {
                int i2 = i + 1;
                if (i2 == 1) {
                    text = this.a.getText();
                    length = text.length();
                } else {
                    if (i2 == 2) {
                        strArr = new String[4];
                        strArr[0] = text;
                    }
                    if (i2 > strArr.length - 1) {
                        String[] strArr2 = new String[strArr.length * 2];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    String text2 = this.a.getText();
                    strArr[i] = text2;
                    length += text2.length();
                }
                i = i2;
            } else if (next != 3 && next != 5) {
                throw new XMLStreamException("Unexpected event type while reading element value " + next);
            }
            next = this.a.next();
        }
        if (i == 0) {
            this.d = null;
        } else if (i == 1) {
            this.d = text;
        } else {
            StringBuilder sb = new StringBuilder(length);
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(strArr[i3]);
            }
            this.d = sb.toString();
        }
        this.c = false;
        return this.d;
    }

    public XmlToken nextElement() throws XMLStreamException {
        int next = this.a.next();
        while (next != 1 && next != 2 && next != 8) {
            next = this.a.next();
        }
        XmlToken xmlTokenA = a(next);
        this.b = xmlTokenA;
        this.c = true;
        this.d = null;
        return xmlTokenA;
    }

    public <T> T readObject(String str, XmlReadValueCallback<XmlReader, T> xmlReadValueCallback) throws XMLStreamException {
        return (T) readObject(null, str, xmlReadValueCallback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    public void skipElement() throws XMLStreamException {
        if (currentToken() != XmlToken.START_ELEMENT) {
            return;
        }
        int i = 1;
        while (i > 0) {
            XmlToken xmlTokenNextElement = nextElement();
            if (xmlTokenNextElement == XmlToken.START_ELEMENT) {
                i++;
            } else if (xmlTokenNextElement != XmlToken.END_ELEMENT) {
                return;
            } else {
                i--;
            }
        }
    }

    public <T> T readObject(String str, String str2, XmlReadValueCallback<XmlReader, T> xmlReadValueCallback) throws XMLStreamException {
        return (T) b(new QName(str, str2), xmlReadValueCallback);
    }
}
