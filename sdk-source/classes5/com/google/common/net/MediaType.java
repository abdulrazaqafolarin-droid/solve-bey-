package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MediaType {
    public final String a;
    public final String b;
    public final ImmutableListMultimap<String, String> c;

    @CheckForNull
    @LazyInit
    public String d;

    @LazyInit
    public int e;

    @CheckForNull
    @LazyInit
    public Optional<Charset> f;
    public static final ImmutableListMultimap<String, String> g = ImmutableListMultimap.of("charset", Ascii.toLowerCase(Charsets.UTF_8.name()));
    public static final CharMatcher h = CharMatcher.ascii().and(CharMatcher.javaIsoControl().negate()).and(CharMatcher.isNot(' ')).and(CharMatcher.noneOf("()<>@,;:\\\"/[]?="));
    public static final CharMatcher i = CharMatcher.ascii().and(CharMatcher.noneOf("\"\\\r"));
    public static final CharMatcher j = CharMatcher.anyOf(" \t\r\n");
    public static final Map<MediaType, MediaType> k = Maps.newHashMap();
    public static final MediaType ANY_TYPE = f("*", "*");
    public static final MediaType ANY_TEXT_TYPE = f("text", "*");
    public static final MediaType ANY_IMAGE_TYPE = f("image", "*");
    public static final MediaType ANY_AUDIO_TYPE = f("audio", "*");
    public static final MediaType ANY_VIDEO_TYPE = f("video", "*");
    public static final MediaType ANY_APPLICATION_TYPE = f("application", "*");
    public static final MediaType ANY_FONT_TYPE = f("font", "*");
    public static final MediaType CACHE_MANIFEST_UTF_8 = g("text", "cache-manifest");
    public static final MediaType CSS_UTF_8 = g("text", "css");
    public static final MediaType CSV_UTF_8 = g("text", "csv");
    public static final MediaType HTML_UTF_8 = g("text", "html");
    public static final MediaType I_CALENDAR_UTF_8 = g("text", "calendar");
    public static final MediaType PLAIN_TEXT_UTF_8 = g("text", "plain");
    public static final MediaType TEXT_JAVASCRIPT_UTF_8 = g("text", "javascript");
    public static final MediaType TSV_UTF_8 = g("text", "tab-separated-values");
    public static final MediaType VCARD_UTF_8 = g("text", "vcard");
    public static final MediaType WML_UTF_8 = g("text", "vnd.wap.wml");
    public static final MediaType XML_UTF_8 = g("text", "xml");
    public static final MediaType VTT_UTF_8 = g("text", "vtt");
    public static final MediaType BMP = f("image", "bmp");
    public static final MediaType CRW = f("image", "x-canon-crw");
    public static final MediaType GIF = f("image", "gif");
    public static final MediaType ICO = f("image", "vnd.microsoft.icon");
    public static final MediaType JPEG = f("image", "jpeg");
    public static final MediaType PNG = f("image", "png");
    public static final MediaType PSD = f("image", "vnd.adobe.photoshop");
    public static final MediaType SVG_UTF_8 = g("image", "svg+xml");
    public static final MediaType TIFF = f("image", "tiff");
    public static final MediaType WEBP = f("image", "webp");
    public static final MediaType HEIF = f("image", "heif");
    public static final MediaType JP2K = f("image", "jp2");
    public static final MediaType MP4_AUDIO = f("audio", "mp4");
    public static final MediaType MPEG_AUDIO = f("audio", "mpeg");
    public static final MediaType OGG_AUDIO = f("audio", "ogg");
    public static final MediaType WEBM_AUDIO = f("audio", "webm");
    public static final MediaType L16_AUDIO = f("audio", "l16");
    public static final MediaType L24_AUDIO = f("audio", "l24");
    public static final MediaType BASIC_AUDIO = f("audio", "basic");
    public static final MediaType AAC_AUDIO = f("audio", "aac");
    public static final MediaType VORBIS_AUDIO = f("audio", "vorbis");
    public static final MediaType WMA_AUDIO = f("audio", "x-ms-wma");
    public static final MediaType WAX_AUDIO = f("audio", "x-ms-wax");
    public static final MediaType VND_REAL_AUDIO = f("audio", "vnd.rn-realaudio");
    public static final MediaType VND_WAVE_AUDIO = f("audio", "vnd.wave");
    public static final MediaType MP4_VIDEO = f("video", "mp4");
    public static final MediaType MPEG_VIDEO = f("video", "mpeg");
    public static final MediaType OGG_VIDEO = f("video", "ogg");
    public static final MediaType QUICKTIME = f("video", "quicktime");
    public static final MediaType WEBM_VIDEO = f("video", "webm");
    public static final MediaType WMV = f("video", "x-ms-wmv");
    public static final MediaType FLV_VIDEO = f("video", "x-flv");
    public static final MediaType THREE_GPP_VIDEO = f("video", "3gpp");
    public static final MediaType THREE_GPP2_VIDEO = f("video", "3gpp2");
    public static final MediaType APPLICATION_XML_UTF_8 = g("application", "xml");
    public static final MediaType ATOM_UTF_8 = g("application", "atom+xml");
    public static final MediaType BZIP2 = f("application", "x-bzip2");
    public static final MediaType DART_UTF_8 = g("application", "dart");
    public static final MediaType APPLE_PASSBOOK = f("application", "vnd.apple.pkpass");
    public static final MediaType EOT = f("application", "vnd.ms-fontobject");
    public static final MediaType EPUB = f("application", "epub+zip");
    public static final MediaType FORM_DATA = f("application", "x-www-form-urlencoded");
    public static final MediaType KEY_ARCHIVE = f("application", "pkcs12");
    public static final MediaType APPLICATION_BINARY = f("application", "binary");
    public static final MediaType GEO_JSON = f("application", "geo+json");
    public static final MediaType GZIP = f("application", "x-gzip");
    public static final MediaType HAL_JSON = f("application", "hal+json");
    public static final MediaType JAVASCRIPT_UTF_8 = g("application", "javascript");
    public static final MediaType JOSE = f("application", "jose");
    public static final MediaType JOSE_JSON = f("application", "jose+json");
    public static final MediaType JSON_UTF_8 = g("application", "json");
    public static final MediaType JWT = f("application", "jwt");
    public static final MediaType MANIFEST_JSON_UTF_8 = g("application", "manifest+json");
    public static final MediaType KML = f("application", "vnd.google-earth.kml+xml");
    public static final MediaType KMZ = f("application", "vnd.google-earth.kmz");
    public static final MediaType MBOX = f("application", "mbox");
    public static final MediaType APPLE_MOBILE_CONFIG = f("application", "x-apple-aspen-config");
    public static final MediaType MICROSOFT_EXCEL = f("application", "vnd.ms-excel");
    public static final MediaType MICROSOFT_OUTLOOK = f("application", "vnd.ms-outlook");
    public static final MediaType MICROSOFT_POWERPOINT = f("application", "vnd.ms-powerpoint");
    public static final MediaType MICROSOFT_WORD = f("application", "msword");
    public static final MediaType MEDIA_PRESENTATION_DESCRIPTION = f("application", "dash+xml");
    public static final MediaType WASM_APPLICATION = f("application", "wasm");
    public static final MediaType NACL_APPLICATION = f("application", "x-nacl");
    public static final MediaType NACL_PORTABLE_APPLICATION = f("application", "x-pnacl");
    public static final MediaType OCTET_STREAM = f("application", "octet-stream");
    public static final MediaType OGG_CONTAINER = f("application", "ogg");
    public static final MediaType OOXML_DOCUMENT = f("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final MediaType OOXML_PRESENTATION = f("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final MediaType OOXML_SHEET = f("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final MediaType OPENDOCUMENT_GRAPHICS = f("application", "vnd.oasis.opendocument.graphics");
    public static final MediaType OPENDOCUMENT_PRESENTATION = f("application", "vnd.oasis.opendocument.presentation");
    public static final MediaType OPENDOCUMENT_SPREADSHEET = f("application", "vnd.oasis.opendocument.spreadsheet");
    public static final MediaType OPENDOCUMENT_TEXT = f("application", "vnd.oasis.opendocument.text");
    public static final MediaType OPENSEARCH_DESCRIPTION_UTF_8 = g("application", "opensearchdescription+xml");
    public static final MediaType PDF = f("application", "pdf");
    public static final MediaType POSTSCRIPT = f("application", "postscript");
    public static final MediaType PROTOBUF = f("application", "protobuf");
    public static final MediaType RDF_XML_UTF_8 = g("application", "rdf+xml");
    public static final MediaType RTF_UTF_8 = g("application", "rtf");
    public static final MediaType SFNT = f("application", "font-sfnt");
    public static final MediaType SHOCKWAVE_FLASH = f("application", "x-shockwave-flash");
    public static final MediaType SKETCHUP = f("application", "vnd.sketchup.skp");
    public static final MediaType SOAP_XML_UTF_8 = g("application", "soap+xml");
    public static final MediaType TAR = f("application", "x-tar");
    public static final MediaType WOFF = f("application", "font-woff");
    public static final MediaType WOFF2 = f("application", "font-woff2");
    public static final MediaType XHTML_UTF_8 = g("application", "xhtml+xml");
    public static final MediaType XRD_UTF_8 = g("application", "xrd+xml");
    public static final MediaType ZIP = f("application", "zip");
    public static final MediaType FONT_COLLECTION = f("font", "collection");
    public static final MediaType FONT_OTF = f("font", "otf");
    public static final MediaType FONT_SFNT = f("font", "sfnt");
    public static final MediaType FONT_TTF = f("font", "ttf");
    public static final MediaType FONT_WOFF = f("font", "woff");
    public static final MediaType FONT_WOFF2 = f("font", "woff2");
    public static final Joiner.MapJoiner l = Joiner.on("; ").withKeyValueSeparator("=");

    public static final class Tokenizer {
        public final String a;
        public int b = 0;

        public Tokenizer(String str) {
            this.a = str;
        }

        @CanIgnoreReturnValue
        public char a(char c) {
            Preconditions.checkState(e());
            Preconditions.checkState(f() == c);
            this.b++;
            return c;
        }

        public char b(CharMatcher charMatcher) {
            Preconditions.checkState(e());
            char cF = f();
            Preconditions.checkState(charMatcher.matches(cF));
            this.b++;
            return cF;
        }

        public String c(CharMatcher charMatcher) {
            int i = this.b;
            String strD = d(charMatcher);
            Preconditions.checkState(this.b != i);
            return strD;
        }

        @CanIgnoreReturnValue
        public String d(CharMatcher charMatcher) {
            Preconditions.checkState(e());
            int i = this.b;
            this.b = charMatcher.negate().indexIn(this.a, i);
            return e() ? this.a.substring(i, this.b) : this.a.substring(i);
        }

        public boolean e() {
            int i = this.b;
            return i >= 0 && i < this.a.length();
        }

        public char f() {
            Preconditions.checkState(e());
            return this.a.charAt(this.b);
        }
    }

    public MediaType(String str, String str2, ImmutableListMultimap<String, String> immutableListMultimap) {
        this.a = str;
        this.b = str2;
        this.c = immutableListMultimap;
    }

    public static MediaType b(MediaType mediaType) {
        k.put(mediaType, mediaType);
        return mediaType;
    }

    public static MediaType create(String str, String str2) {
        MediaType mediaTypeE = e(str, str2, ImmutableListMultimap.of());
        mediaTypeE.f = Optional.absent();
        return mediaTypeE;
    }

    public static void d(Tokenizer tokenizer, char c) {
        CharMatcher charMatcher = j;
        tokenizer.d(charMatcher);
        tokenizer.a(c);
        tokenizer.d(charMatcher);
    }

    public static MediaType e(String str, String str2, Multimap<String, String> multimap) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(str2);
        Preconditions.checkNotNull(multimap);
        String strK = k(str);
        String strK2 = k(str2);
        Preconditions.checkArgument(!"*".equals(strK) || "*".equals(strK2), "A wildcard type cannot be used with a non-wildcard subtype");
        ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
        for (Map.Entry<String, String> entry : multimap.entries()) {
            String strK3 = k(entry.getKey());
            builder.put(strK3, j(strK3, entry.getValue()));
        }
        MediaType mediaType = new MediaType(strK, strK2, builder.build());
        return (MediaType) MoreObjects.firstNonNull(k.get(mediaType), mediaType);
    }

    public static MediaType f(String str, String str2) {
        MediaType mediaTypeB = b(new MediaType(str, str2, ImmutableListMultimap.of()));
        mediaTypeB.f = Optional.absent();
        return mediaTypeB;
    }

    public static MediaType g(String str, String str2) {
        MediaType mediaTypeB = b(new MediaType(str, str2, g));
        mediaTypeB.f = Optional.of(Charsets.UTF_8);
        return mediaTypeB;
    }

    public static String h(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    public static /* synthetic */ String i(String str) {
        return (!h.matchesAllOf(str) || str.isEmpty()) ? h(str) : str;
    }

    public static String j(String str, String str2) {
        Preconditions.checkNotNull(str2);
        Preconditions.checkArgument(CharMatcher.ascii().matchesAllOf(str2), "parameter values must be ASCII: %s", str2);
        return "charset".equals(str) ? Ascii.toLowerCase(str2) : str2;
    }

    public static String k(String str) {
        Preconditions.checkArgument(h.matchesAllOf(str));
        Preconditions.checkArgument(!str.isEmpty());
        return Ascii.toLowerCase(str);
    }

    @CanIgnoreReturnValue
    public static MediaType parse(String str) {
        String strC;
        Preconditions.checkNotNull(str);
        Tokenizer tokenizer = new Tokenizer(str);
        try {
            CharMatcher charMatcher = h;
            String strC2 = tokenizer.c(charMatcher);
            d(tokenizer, '/');
            String strC3 = tokenizer.c(charMatcher);
            ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
            while (tokenizer.e()) {
                d(tokenizer, ';');
                CharMatcher charMatcher2 = h;
                String strC4 = tokenizer.c(charMatcher2);
                d(tokenizer, '=');
                if ('\"' == tokenizer.f()) {
                    tokenizer.a('\"');
                    StringBuilder sb = new StringBuilder();
                    while ('\"' != tokenizer.f()) {
                        if ('\\' == tokenizer.f()) {
                            tokenizer.a('\\');
                            sb.append(tokenizer.b(CharMatcher.ascii()));
                        } else {
                            sb.append(tokenizer.c(i));
                        }
                    }
                    strC = sb.toString();
                    tokenizer.a('\"');
                } else {
                    strC = tokenizer.c(charMatcher2);
                }
                builder.put(strC4, strC);
            }
            return e(strC2, strC3, builder.build());
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException("Could not parse '" + str + "'", e);
        }
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        if (!this.c.isEmpty()) {
            sb.append("; ");
            l.appendTo(sb, Multimaps.transformValues((ListMultimap) this.c, new Function() { // from class: com.google.common.net.a
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return MediaType.i((String) obj);
                }
            }).entries());
        }
        return sb.toString();
    }

    public Optional<Charset> charset() {
        Optional<Charset> optionalAbsent = this.f;
        if (optionalAbsent == null) {
            optionalAbsent = Optional.absent();
            UnmodifiableIterator<String> it = this.c.get("charset").iterator();
            String str = null;
            while (it.hasNext()) {
                String next = it.next();
                if (str == null) {
                    optionalAbsent = Optional.of(Charset.forName(next));
                    str = next;
                } else if (!str.equals(next)) {
                    throw new IllegalStateException("Multiple charset values defined: " + str + ", " + next);
                }
            }
            this.f = optionalAbsent;
        }
        return optionalAbsent;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaType)) {
            return false;
        }
        MediaType mediaType = (MediaType) obj;
        return this.a.equals(mediaType.a) && this.b.equals(mediaType.b) && l().equals(mediaType.l());
    }

    public boolean hasWildcard() {
        return "*".equals(this.a) || "*".equals(this.b);
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Objects.hashCode(this.a, this.b, l());
        this.e = iHashCode;
        return iHashCode;
    }

    public boolean is(MediaType mediaType) {
        return (mediaType.a.equals("*") || mediaType.a.equals(this.a)) && (mediaType.b.equals("*") || mediaType.b.equals(this.b)) && this.c.entries().containsAll(mediaType.c.entries());
    }

    public final Map<String, ImmutableMultiset<String>> l() {
        return Maps.transformValues(this.c.asMap(), new Function() { // from class: com.google.common.net.b
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ImmutableMultiset.copyOf((Collection) obj);
            }
        });
    }

    public ImmutableListMultimap<String, String> parameters() {
        return this.c;
    }

    public String subtype() {
        return this.b;
    }

    public String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String strC = c();
        this.d = strC;
        return strC;
    }

    public String type() {
        return this.a;
    }

    public MediaType withCharset(Charset charset) {
        Preconditions.checkNotNull(charset);
        MediaType mediaTypeWithParameter = withParameter("charset", charset.name());
        mediaTypeWithParameter.f = Optional.of(charset);
        return mediaTypeWithParameter;
    }

    public MediaType withParameter(String str, String str2) {
        return withParameters(str, ImmutableSet.of(str2));
    }

    public MediaType withParameters(Multimap<String, String> multimap) {
        return e(this.a, this.b, multimap);
    }

    public MediaType withoutParameters() {
        return this.c.isEmpty() ? this : create(this.a, this.b);
    }

    public MediaType withParameters(String str, Iterable<String> iterable) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(iterable);
        String strK = k(str);
        ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
        UnmodifiableIterator<Map.Entry<String, String>> it = this.c.entries().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (!strK.equals(key)) {
                builder.put(key, next.getValue());
            }
        }
        Iterator<String> it2 = iterable.iterator();
        while (it2.hasNext()) {
            builder.put(strK, j(strK, it2.next()));
        }
        MediaType mediaType = new MediaType(this.a, this.b, builder.build());
        if (!strK.equals("charset")) {
            mediaType.f = this.f;
        }
        return (MediaType) MoreObjects.firstNonNull(k.get(mediaType), mediaType);
    }
}
