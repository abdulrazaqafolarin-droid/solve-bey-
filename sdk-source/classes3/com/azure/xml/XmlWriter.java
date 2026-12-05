package com.azure.xml;

import com.bumptech.glide.load.Key;
import com.franmontiel.persistentcookiejar.BuildConfig;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class XmlWriter implements AutoCloseable {
    public static final XMLOutputFactory b = XMLOutputFactory.newInstance();
    public final XMLStreamWriter a;

    public XmlWriter(XMLStreamWriter xMLStreamWriter) {
        Objects.requireNonNull(xMLStreamWriter, "'writer' cannot be null.");
        this.a = xMLStreamWriter;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(bArr);
    }

    public static XmlWriter fromXmlStreamWriter(XMLStreamWriter xMLStreamWriter) {
        return new XmlWriter(xMLStreamWriter);
    }

    public static XmlWriter toStream(OutputStream outputStream) throws XMLStreamException {
        Objects.requireNonNull(outputStream, "'xml' cannot be null.");
        return new XmlWriter(b.createXMLStreamWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8)));
    }

    public static XmlWriter toWriter(Writer writer) throws XMLStreamException {
        Objects.requireNonNull(writer, "'xml' cannot be null.");
        return new XmlWriter(b.createXMLStreamWriter(writer));
    }

    @Override // java.lang.AutoCloseable
    public void close() throws XMLStreamException {
        this.a.flush();
        this.a.close();
    }

    public XmlWriter flush() throws XMLStreamException {
        this.a.flush();
        return this;
    }

    public XmlWriter writeBinary(byte[] bArr) throws XMLStreamException {
        return bArr == null ? this : writeString(a(bArr));
    }

    public XmlWriter writeBinaryAttribute(String str, byte[] bArr) throws XMLStreamException {
        return writeBinaryAttribute(null, str, bArr);
    }

    public XmlWriter writeBinaryElement(String str, byte[] bArr) throws XMLStreamException {
        return writeBinaryElement(null, str, bArr);
    }

    public XmlWriter writeBoolean(boolean z2) throws XMLStreamException {
        return writeString(String.valueOf(z2));
    }

    public XmlWriter writeBooleanAttribute(String str, boolean z2) throws XMLStreamException {
        return writeStringAttribute(str, String.valueOf(z2));
    }

    public XmlWriter writeBooleanElement(String str, boolean z2) throws XMLStreamException {
        return writeBooleanElement((String) null, str, z2);
    }

    public XmlWriter writeCDataString(String str) throws XMLStreamException {
        if (str == null) {
            return this;
        }
        this.a.writeCData(str);
        return this;
    }

    public XmlWriter writeDouble(double d) throws XMLStreamException {
        return writeString(String.valueOf(d));
    }

    public XmlWriter writeDoubleAttribute(String str, double d) throws XMLStreamException {
        return writeStringAttribute(str, String.valueOf(d));
    }

    public XmlWriter writeDoubleElement(String str, double d) throws XMLStreamException {
        return writeDoubleElement(null, str, d);
    }

    public XmlWriter writeEndElement() throws XMLStreamException {
        this.a.writeEndElement();
        return this;
    }

    public XmlWriter writeFloat(float f) throws XMLStreamException {
        return writeString(String.valueOf(f));
    }

    public XmlWriter writeFloatAttribute(String str, float f) throws XMLStreamException {
        return writeStringAttribute(str, String.valueOf(f));
    }

    public XmlWriter writeFloatElement(String str, float f) throws XMLStreamException {
        return writeFloatElement(null, str, f);
    }

    public XmlWriter writeInt(int i) throws XMLStreamException {
        return writeString(String.valueOf(i));
    }

    public XmlWriter writeIntAttribute(String str, int i) throws XMLStreamException {
        return writeStringAttribute(str, String.valueOf(i));
    }

    public XmlWriter writeIntElement(String str, int i) throws XMLStreamException {
        return writeIntElement(null, str, i);
    }

    public XmlWriter writeLong(long j) throws XMLStreamException {
        return writeString(String.valueOf(j));
    }

    public XmlWriter writeLongAttribute(String str, long j) throws XMLStreamException {
        return writeStringAttribute(str, String.valueOf(j));
    }

    public XmlWriter writeLongElement(String str, long j) throws XMLStreamException {
        return writeLongElement(null, str, j);
    }

    public XmlWriter writeNamespace(String str) throws XMLStreamException {
        if (Objects.equals(this.a.getNamespaceContext().getNamespaceURI(""), str)) {
            return this;
        }
        this.a.setDefaultNamespace(str);
        this.a.writeDefaultNamespace(str);
        return this;
    }

    public XmlWriter writeNumber(Number number) throws XMLStreamException {
        return number == null ? this : writeString(String.valueOf(number));
    }

    public XmlWriter writeNumberAttribute(String str, Number number) throws XMLStreamException {
        return writeNumberAttribute(null, str, number);
    }

    public XmlWriter writeNumberElement(String str, Number number) throws XMLStreamException {
        return writeNumberElement(null, str, number);
    }

    public XmlWriter writeStartDocument() throws XMLStreamException {
        return writeStartDocument(BuildConfig.VERSION_NAME, Key.STRING_CHARSET_NAME);
    }

    public XmlWriter writeStartElement(String str) throws XMLStreamException {
        return writeStartElement(null, str);
    }

    public XmlWriter writeStartSelfClosingElement(String str) throws XMLStreamException {
        return writeStartSelfClosingElement(null, str);
    }

    public XmlWriter writeString(String str) throws XMLStreamException {
        if (str == null) {
            return this;
        }
        this.a.writeCharacters(str);
        return this;
    }

    public XmlWriter writeStringAttribute(String str, String str2) throws XMLStreamException {
        return writeStringAttribute(null, str, str2);
    }

    public XmlWriter writeStringElement(String str, String str2) throws XMLStreamException {
        return writeStringElement(null, str, str2);
    }

    public XmlWriter writeXml(XmlSerializable<?> xmlSerializable) throws XMLStreamException {
        return writeXml(xmlSerializable, null);
    }

    public XmlWriter writeBinaryAttribute(String str, String str2, byte[] bArr) throws XMLStreamException {
        return bArr == null ? this : writeStringAttribute(str, str2, a(bArr));
    }

    public XmlWriter writeBinaryElement(String str, String str2, byte[] bArr) throws XMLStreamException {
        return bArr == null ? this : writeStartElement(str, str2).writeBinary(bArr).writeEndElement();
    }

    public XmlWriter writeBoolean(Boolean bool) throws XMLStreamException {
        return bool == null ? this : writeString(String.valueOf(bool));
    }

    public XmlWriter writeBooleanAttribute(String str, String str2, boolean z2) throws XMLStreamException {
        return writeStringAttribute(str, str2, String.valueOf(z2));
    }

    public XmlWriter writeBooleanElement(String str, String str2, boolean z2) throws XMLStreamException {
        return writeStartElement(str, str2).writeBoolean(z2).writeEndElement();
    }

    public XmlWriter writeDoubleAttribute(String str, String str2, double d) throws XMLStreamException {
        return writeStringAttribute(str, str2, String.valueOf(d));
    }

    public XmlWriter writeDoubleElement(String str, String str2, double d) throws XMLStreamException {
        return writeStartElement(str, str2).writeDouble(d).writeEndElement();
    }

    public XmlWriter writeFloatAttribute(String str, String str2, float f) throws XMLStreamException {
        return writeStringAttribute(str, str2, String.valueOf(f));
    }

    public XmlWriter writeFloatElement(String str, String str2, float f) throws XMLStreamException {
        return writeStartElement(str, str2).writeFloat(f).writeEndElement();
    }

    public XmlWriter writeIntAttribute(String str, String str2, int i) throws XMLStreamException {
        return writeStringAttribute(str, str2, String.valueOf(i));
    }

    public XmlWriter writeIntElement(String str, String str2, int i) throws XMLStreamException {
        return writeStartElement(str, str2).writeInt(i).writeEndElement();
    }

    public XmlWriter writeLongAttribute(String str, String str2, long j) throws XMLStreamException {
        return writeStringAttribute(str, str2, String.valueOf(j));
    }

    public XmlWriter writeLongElement(String str, String str2, long j) throws XMLStreamException {
        return writeStartElement(str, str2).writeLong(j).writeEndElement();
    }

    public XmlWriter writeNumberAttribute(String str, String str2, Number number) throws XMLStreamException {
        return number == null ? this : writeStringAttribute(str, str2, String.valueOf(number));
    }

    public XmlWriter writeNumberElement(String str, String str2, Number number) throws XMLStreamException {
        return number == null ? this : writeStartElement(str, str2).writeNumber(number).writeEndElement();
    }

    public XmlWriter writeStartDocument(String str, String str2) throws XMLStreamException {
        this.a.writeStartDocument(str2, str);
        return this;
    }

    public XmlWriter writeStartElement(String str, String str2) throws XMLStreamException {
        if (str == null) {
            this.a.writeStartElement(str2);
        } else {
            this.a.writeStartElement(str, str2);
        }
        return this;
    }

    public XmlWriter writeStartSelfClosingElement(String str, String str2) throws XMLStreamException {
        if (str == null) {
            this.a.writeEmptyElement(str2);
        } else {
            this.a.writeEmptyElement(str, str2);
        }
        return this;
    }

    public XmlWriter writeStringAttribute(String str, String str2, String str3) throws XMLStreamException {
        if (str3 == null) {
            return this;
        }
        if (str == null) {
            this.a.writeAttribute(str2, str3);
        } else {
            this.a.writeAttribute(str, str2, str3);
        }
        return this;
    }

    public XmlWriter writeStringElement(String str, String str2, String str3) throws XMLStreamException {
        return str3 == null ? this : writeStartElement(str, str2).writeString(str3).writeEndElement();
    }

    public XmlWriter writeXml(XmlSerializable<?> xmlSerializable, String str) throws XMLStreamException {
        return xmlSerializable == null ? this : xmlSerializable.toXml(this, str);
    }

    public XmlWriter writeBooleanAttribute(String str, Boolean bool) throws XMLStreamException {
        return writeBooleanAttribute((String) null, str, bool);
    }

    public XmlWriter writeBooleanElement(String str, Boolean bool) throws XMLStreamException {
        return writeBooleanElement((String) null, str, bool);
    }

    public XmlWriter writeBooleanAttribute(String str, String str2, Boolean bool) throws XMLStreamException {
        return bool == null ? this : writeStringAttribute(str, str2, String.valueOf(bool));
    }

    public XmlWriter writeBooleanElement(String str, String str2, Boolean bool) throws XMLStreamException {
        return bool == null ? this : writeStartElement(str, str2).writeBoolean(bool.booleanValue()).writeEndElement();
    }

    public XmlWriter writeNamespace(String str, String str2) throws XMLStreamException {
        if (str != null && !"xmlns".equals(str)) {
            if (Objects.equals(this.a.getNamespaceContext().getNamespaceURI(str), str2)) {
                return this;
            }
            this.a.writeNamespace(str, str2);
            return this;
        }
        return writeNamespace(str);
    }
}
