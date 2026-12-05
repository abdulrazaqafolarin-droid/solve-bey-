package com.azure.core.implementation.http.rest;

import com.azure.core.annotation.BodyParam;
import com.azure.core.annotation.Delete;
import com.azure.core.annotation.ExpectedResponses;
import com.azure.core.annotation.FormParam;
import com.azure.core.annotation.Get;
import com.azure.core.annotation.Head;
import com.azure.core.annotation.HeaderParam;
import com.azure.core.annotation.Headers;
import com.azure.core.annotation.HostParam;
import com.azure.core.annotation.Options;
import com.azure.core.annotation.Patch;
import com.azure.core.annotation.PathParam;
import com.azure.core.annotation.Post;
import com.azure.core.annotation.Put;
import com.azure.core.annotation.QueryParam;
import com.azure.core.annotation.ReturnValueWireType;
import com.azure.core.annotation.UnexpectedResponseExceptionType;
import com.azure.core.exception.HttpResponseException;
import com.azure.core.http.ContentType;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpMethod;
import com.azure.core.http.rest.Page;
import com.azure.core.http.rest.RequestOptions;
import com.azure.core.http.rest.Response;
import com.azure.core.http.rest.ResponseBase;
import com.azure.core.http.rest.StreamResponse;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.implementation.http.UnexpectedExceptionInformation;
import com.azure.core.implementation.serializer.HttpResponseDecodeData;
import com.azure.core.util.Base64Url;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.DateTimeRfc1123;
import com.azure.core.util.ExpandableStringEnum;
import com.azure.core.util.UrlBuilder;
import com.azure.core.util.serializer.SerializerAdapter;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SwaggerMethodParser implements HttpResponseDecodeData {
    public static final List<Class<? extends Annotation>> C = Arrays.asList(Delete.class, Get.class, Head.class, Options.class, Patch.class, Post.class, Put.class);
    public Map<Integer, UnexpectedExceptionInformation> A;
    public UnexpectedExceptionInformation B;
    public final String a;
    public final String b;
    public final HttpMethod c;
    public final String d;
    public final List<RangeReplaceSubstitution> e;
    public final List<RangeReplaceSubstitution> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<QuerySubstitution> f1220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Substitution> f1221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<HeaderSubstitution> f1222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HttpHeaders f1223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f1224k;
    public final String l;
    public final Type m;
    public final BitSet n;
    public final Type o;
    public final Type p;
    public final UnexpectedResponseExceptionType[] q;
    public final int r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final String z;

    public SwaggerMethodParser(Method method) {
        this(SwaggerInterfaceParser.getInstance(method.getDeclaringClass()), method);
    }

    public static void h(SerializerAdapter serializerAdapter, Object obj, boolean z, UrlBuilder urlBuilder, String str) {
        String strT = t(serializerAdapter, obj);
        if (strT != null) {
            if (z) {
                strT = UrlEscapers.QUERY_ESCAPER.escape(strT);
            }
            urlBuilder.addQueryParameter(str, strT);
        }
    }

    public static String i(String str, List<RangeReplaceSubstitution> list, Object[] objArr, SerializerAdapter serializerAdapter) {
        if (objArr == null || CoreUtils.isNullOrEmpty(list)) {
            return str;
        }
        int length = str.length();
        ArrayList<Map.Entry> arrayList = new ArrayList(list.size());
        int length2 = length;
        for (RangeReplaceSubstitution rangeReplaceSubstitution : list) {
            int methodParameterIndex = rangeReplaceSubstitution.getMethodParameterIndex();
            if (methodParameterIndex >= 0 && methodParameterIndex < objArr.length) {
                String strT = t(serializerAdapter, objArr[methodParameterIndex]);
                if (strT != null && !strT.isEmpty() && rangeReplaceSubstitution.shouldEncode()) {
                    strT = UrlEscapers.PATH_ESCAPER.escape(strT);
                }
                if (strT == null) {
                    strT = "";
                }
                length2 += strT.length() - rangeReplaceSubstitution.getSize();
                arrayList.add(new AbstractMap.SimpleEntry(rangeReplaceSubstitution, strT));
            }
        }
        StringBuilder sb = new StringBuilder(length2);
        int end = 0;
        for (Map.Entry entry : arrayList) {
            if (end < ((RangeReplaceSubstitution) entry.getKey()).getStart()) {
                sb.append((CharSequence) str, end, ((RangeReplaceSubstitution) entry.getKey()).getStart());
            }
            sb.append((String) entry.getValue());
            end = ((RangeReplaceSubstitution) entry.getKey()).getEnd();
        }
        if (end < length) {
            sb.append((CharSequence) str, end, length);
        }
        return sb.toString();
    }

    public static /* synthetic */ String l(SerializerAdapter serializerAdapter, boolean z, Object obj) {
        return u(serializerAdapter, obj, z);
    }

    public static /* synthetic */ String m(String str, String str2) {
        return str + "=" + str2;
    }

    public static /* synthetic */ String n(SerializerAdapter serializerAdapter, Object[] objArr, Substitution substitution) {
        return v(serializerAdapter, substitution.getUrlParameterName(), objArr[substitution.getMethodParameterIndex()], substitution.shouldEncode());
    }

    public static /* synthetic */ boolean o(Type type) {
        return TypeUtil.getRawClass(type) == ResponseBase.class;
    }

    public static /* synthetic */ boolean p(Type type) {
        return TypeUtil.typeImplementsInterface(type, Response.class);
    }

    public static /* synthetic */ boolean q(Type type) {
        return TypeUtil.getRawClass(type) == Mono.class;
    }

    public static /* synthetic */ boolean r(Type type) {
        return TypeUtil.getRawClass(type) == Flux.class;
    }

    public static String t(SerializerAdapter serializerAdapter, Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj.getClass().isPrimitive() || (obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof DateTimeRfc1123)) {
            return String.valueOf(obj);
        }
        if (obj instanceof OffsetDateTime) {
            return ((OffsetDateTime) obj).format(DateTimeFormatter.ISO_INSTANT);
        }
        if (!(obj instanceof ExpandableStringEnum) && !obj.getClass().isEnum()) {
            return serializerAdapter.serializeRaw(obj);
        }
        String string = obj.toString();
        return string == null ? "null" : string;
    }

    public static String u(SerializerAdapter serializerAdapter, Object obj, boolean z) {
        if (obj == null) {
            return null;
        }
        String strT = t(serializerAdapter, obj);
        return z ? UrlEscapers.FORM_ESCAPER.escape(strT) : strT;
    }

    public static Type unwrapReturnType(Type type) {
        if (type == null) {
            return null;
        }
        if (TypeUtil.isTypeOrSubTypeOf(type, ResponseBase.class)) {
            return unwrapReturnType(TypeUtil.getTypeArguments(x(type, new Predicate() { // from class: com.azure.core.implementation.http.rest.d0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return SwaggerMethodParser.o((Type) obj);
                }
            }))[1]);
        }
        if (TypeUtil.isTypeOrSubTypeOf(type, Response.class)) {
            return unwrapReturnType(TypeUtil.getTypeArgument(x(type, new Predicate() { // from class: com.azure.core.implementation.http.rest.e0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return SwaggerMethodParser.p((Type) obj);
                }
            })));
        }
        if (TypeUtil.isTypeOrSubTypeOf(type, Mono.class)) {
            return unwrapReturnType(TypeUtil.getTypeArgument(x(type, new Predicate() { // from class: com.azure.core.implementation.http.rest.f0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return SwaggerMethodParser.q((Type) obj);
                }
            })));
        }
        return TypeUtil.isTypeOrSubTypeOf(type, Flux.class) ? unwrapReturnType(TypeUtil.getTypeArgument(x(type, new Predicate() { // from class: com.azure.core.implementation.http.rest.g0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SwaggerMethodParser.r((Type) obj);
            }
        }))) : type;
    }

    public static String v(final SerializerAdapter serializerAdapter, String str, Object obj, final boolean z) {
        if (obj == null) {
            return null;
        }
        final String strEscape = UrlEscapers.FORM_ESCAPER.escape(str);
        if (obj instanceof List) {
            return (String) ((List) obj).stream().map(new Function() { // from class: com.azure.core.implementation.http.rest.k0
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return SwaggerMethodParser.l(serializerAdapter, z, obj2);
                }
            }).filter(new i0()).map(new Function() { // from class: com.azure.core.implementation.http.rest.l0
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return SwaggerMethodParser.m(strEscape, (String) obj2);
                }
            }).collect(Collectors.joining("&"));
        }
        return strEscape + "=" + u(serializerAdapter, obj, z);
    }

    public static void w(String str, List<RangeReplaceSubstitution> list, Object[] objArr, UrlBuilder urlBuilder, SerializerAdapter serializerAdapter) {
        String strI = i(str, list, objArr, serializerAdapter);
        int iIndexOf = strI.indexOf("://");
        if (iIndexOf == -1) {
            urlBuilder.setHost(strI);
            return;
        }
        urlBuilder.setScheme(strI.substring(0, iIndexOf));
        String strSubstring = strI.substring(iIndexOf + 3);
        if (CoreUtils.isNullOrEmpty(strSubstring)) {
            urlBuilder.setHost(strI);
        } else {
            urlBuilder.setHost(strSubstring);
        }
    }

    public static Type x(Type type, Predicate<Type> predicate) {
        while (!predicate.test(type)) {
            type = TypeUtil.getSuperType(type);
        }
        return type;
    }

    public String getBodyContentType() {
        return this.l;
    }

    public Type getBodyJavaType() {
        return this.m;
    }

    public String getFullyQualifiedMethodName() {
        return this.b;
    }

    public HttpMethod getHttpMethod() {
        return this.c;
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public Type getReturnType() {
        return this.o;
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public Type getReturnValueWireType() {
        return this.p;
    }

    public String getSpanName() {
        return this.z;
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public UnexpectedExceptionInformation getUnexpectedException(int i2) {
        if (this.A == null) {
            this.A = s();
        }
        return this.A.getOrDefault(Integer.valueOf(i2), this.B);
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public boolean isExpectedResponseStatusCode(int i2) {
        BitSet bitSet = this.n;
        if (bitSet == null) {
            return i2 < 400;
        }
        return bitSet.get(i2);
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public boolean isHeadersEagerlyConverted() {
        return this.y;
    }

    public boolean isReactive() {
        return this.t;
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public boolean isResponseBodyIgnored() {
        return this.x;
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public boolean isResponseEagerlyRead() {
        return this.w;
    }

    @Override // com.azure.core.implementation.serializer.HttpResponseDecodeData
    public boolean isReturnTypeDecodeable() {
        return this.v;
    }

    public boolean isStreamResponse() {
        return this.u;
    }

    public boolean j(Type type) {
        return TypeUtil.isTypeOrSubTypeOf(type, Mono.class) || TypeUtil.isTypeOrSubTypeOf(type, Flux.class) || TypeUtil.isTypeOrSubTypeOf(type, Publisher.class);
    }

    public boolean k(Type type) {
        return TypeUtil.getRawClass(type).equals(StreamResponse.class);
    }

    public final Map<Integer, UnexpectedExceptionInformation> s() {
        HashMap map = new HashMap();
        for (UnexpectedResponseExceptionType unexpectedResponseExceptionType : this.q) {
            UnexpectedExceptionInformation unexpectedExceptionInformation = new UnexpectedExceptionInformation(unexpectedResponseExceptionType.value());
            if (unexpectedResponseExceptionType.code().length == 0) {
                this.B = unexpectedExceptionInformation;
            } else {
                for (int i2 : unexpectedResponseExceptionType.code()) {
                    map.put(Integer.valueOf(i2), unexpectedExceptionInformation);
                }
            }
        }
        if (this.B == null) {
            this.B = new UnexpectedExceptionInformation(HttpResponseException.class);
        }
        return map;
    }

    public Object setBody(final Object[] objArr, final SerializerAdapter serializerAdapter) {
        Integer num = this.f1224k;
        Object obj = (num == null || objArr == null || num.intValue() < 0 || this.f1224k.intValue() >= objArr.length) ? null : objArr[this.f1224k.intValue()];
        return (CoreUtils.isNullOrEmpty(this.f1221h) || objArr == null) ? obj : this.f1221h.stream().map(new Function() { // from class: com.azure.core.implementation.http.rest.h0
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return SwaggerMethodParser.n(serializerAdapter, objArr, (Substitution) obj2);
            }
        }).filter(new i0()).collect(Collectors.joining("&"));
    }

    public Context setContext(Object[] objArr) {
        int i2 = this.r;
        if (i2 < 0) {
            return Context.NONE;
        }
        Context context = (Context) objArr[i2];
        return context != null ? context : Context.NONE;
    }

    public void setEncodedQueryParameters(Object[] objArr, UrlBuilder urlBuilder, SerializerAdapter serializerAdapter) {
        if (objArr == null) {
            return;
        }
        for (QuerySubstitution querySubstitution : this.f1220g) {
            int methodParameterIndex = querySubstitution.getMethodParameterIndex();
            if (methodParameterIndex >= 0 && methodParameterIndex < objArr.length) {
                Object obj = objArr[querySubstitution.getMethodParameterIndex()];
                if (querySubstitution.mergeParameters() && (obj instanceof List)) {
                    Iterator it = ((List) obj).iterator();
                    while (it.hasNext()) {
                        h(serializerAdapter, it.next(), querySubstitution.shouldEncode(), urlBuilder, querySubstitution.getUrlParameterName());
                    }
                } else {
                    h(serializerAdapter, obj, querySubstitution.shouldEncode(), urlBuilder, querySubstitution.getUrlParameterName());
                }
            }
        }
    }

    public void setHeaders(Object[] objArr, HttpHeaders httpHeaders, SerializerAdapter serializerAdapter) {
        httpHeaders.setAllHttpHeaders(this.f1223j);
        if (objArr == null) {
            return;
        }
        for (HeaderSubstitution headerSubstitution : this.f1222i) {
            int methodParameterIndex = headerSubstitution.getMethodParameterIndex();
            if (methodParameterIndex >= 0 && methodParameterIndex < objArr.length) {
                Object obj = objArr[headerSubstitution.getMethodParameterIndex()];
                if (obj instanceof Map) {
                    String urlParameterName = headerSubstitution.getUrlParameterName();
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        String str = urlParameterName + ((String) entry.getKey());
                        String strT = t(serializerAdapter, entry.getValue());
                        if (strT != null) {
                            httpHeaders.set(str, strT);
                        }
                    }
                } else {
                    String strT2 = t(serializerAdapter, obj);
                    if (strT2 != null) {
                        httpHeaders.set(headerSubstitution.getHeaderName(), strT2);
                    }
                }
            }
        }
    }

    public String setPath(Object[] objArr, SerializerAdapter serializerAdapter) {
        return i(this.d, this.f, objArr, serializerAdapter);
    }

    public RequestOptions setRequestOptions(Object[] objArr) {
        int i2 = this.s;
        if (i2 < 0) {
            return null;
        }
        return (RequestOptions) objArr[i2];
    }

    public void setSchemeAndHost(Object[] objArr, UrlBuilder urlBuilder, SerializerAdapter serializerAdapter) {
        w(this.a, this.e, objArr, urlBuilder, serializerAdapter);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x030d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public SwaggerMethodParser(SwaggerInterfaceParser swaggerInterfaceParser, Method method) {
        ?? r8;
        ?? r7;
        boolean z;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.f1220g = new ArrayList();
        this.f1221h = new ArrayList();
        this.f1222i = new ArrayList();
        this.f1223j = new HttpHeaders();
        this.a = swaggerInterfaceParser.getHost();
        this.b = method.getDeclaringClass().getName() + "." + method.getName();
        if (method.isAnnotationPresent(Get.class)) {
            this.c = HttpMethod.GET;
            this.d = ((Get) method.getAnnotation(Get.class)).value();
        } else if (method.isAnnotationPresent(Put.class)) {
            this.c = HttpMethod.PUT;
            this.d = ((Put) method.getAnnotation(Put.class)).value();
        } else if (method.isAnnotationPresent(Head.class)) {
            this.c = HttpMethod.HEAD;
            this.d = ((Head) method.getAnnotation(Head.class)).value();
        } else if (method.isAnnotationPresent(Delete.class)) {
            this.c = HttpMethod.DELETE;
            this.d = ((Delete) method.getAnnotation(Delete.class)).value();
        } else if (method.isAnnotationPresent(Post.class)) {
            this.c = HttpMethod.POST;
            this.d = ((Post) method.getAnnotation(Post.class)).value();
        } else if (method.isAnnotationPresent(Patch.class)) {
            this.c = HttpMethod.PATCH;
            this.d = ((Patch) method.getAnnotation(Patch.class)).value();
        } else {
            if (!method.isAnnotationPresent(Options.class)) {
                throw new MissingRequiredAnnotationException(C, method);
            }
            this.c = HttpMethod.OPTIONS;
            this.d = ((Options) method.getAnnotation(Options.class)).value();
        }
        this.o = method.getGenericReturnType();
        ReturnValueWireType returnValueWireType = (ReturnValueWireType) method.getAnnotation(ReturnValueWireType.class);
        Integer numValueOf = null;
        boolean z2 = false;
        if (returnValueWireType != null) {
            Class<?> clsValue = returnValueWireType.value();
            if (clsValue == Base64Url.class || clsValue == DateTimeRfc1123.class) {
                this.p = clsValue;
            } else if (TypeUtil.isTypeOrSubTypeOf(clsValue, List.class)) {
                this.p = clsValue.getGenericInterfaces()[0];
            } else if (TypeUtil.isTypeOrSubTypeOf(clsValue, Page.class)) {
                this.p = clsValue;
            } else {
                this.p = null;
            }
        } else {
            this.p = null;
        }
        if (method.isAnnotationPresent(Headers.class)) {
            for (String str : ((Headers) method.getAnnotation(Headers.class)).value()) {
                int iIndexOf = str.indexOf(":");
                if (iIndexOf >= 0) {
                    String strTrim = str.substring(0, iIndexOf).trim();
                    if (!strTrim.isEmpty()) {
                        String strTrim2 = str.substring(iIndexOf + 1).trim();
                        if (!strTrim2.isEmpty()) {
                            if (strTrim2.contains(",")) {
                                this.f1223j.set(strTrim, Arrays.asList(strTrim2.split(",")));
                            } else {
                                this.f1223j.set(strTrim, strTrim2);
                            }
                        }
                    }
                }
            }
        }
        ExpectedResponses expectedResponses = (ExpectedResponses) method.getAnnotation(ExpectedResponses.class);
        if (expectedResponses == null || expectedResponses.value().length <= 0) {
            this.n = null;
        } else {
            this.n = new BitSet();
            for (int i2 : expectedResponses.value()) {
                this.n.set(i2);
            }
        }
        this.q = (UnexpectedResponseExceptionType[]) method.getAnnotationsByType(UnexpectedResponseExceptionType.class);
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        String strValue = null;
        Type type = null;
        for (int i3 = 0; i3 < parameterAnnotations.length; i3++) {
            Annotation[] annotationArr = method.getParameterAnnotations()[i3];
            int length = annotationArr.length;
            for (?? r12 = z2; r12 < length; r12++) {
                Annotation annotation = annotationArr[r12];
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                if (clsAnnotationType.equals(HostParam.class)) {
                    HostParam hostParam = (HostParam) annotation;
                    this.e.addAll(RangeReplaceSubstitution.getRangeReplaceSubstitutions(hostParam.value(), i3, !hostParam.encoded(), this.a));
                } else {
                    if (clsAnnotationType.equals(PathParam.class)) {
                        PathParam pathParam = (PathParam) annotation;
                        this.f.addAll(RangeReplaceSubstitution.getRangeReplaceSubstitutions(pathParam.value(), i3, !pathParam.encoded(), this.d));
                    } else if (clsAnnotationType.equals(QueryParam.class)) {
                        QueryParam queryParam = (QueryParam) annotation;
                        this.f1220g.add(new QuerySubstitution(queryParam.value(), i3, !queryParam.encoded(), queryParam.multipleQueryParams()));
                        z = false;
                    } else {
                        parameterAnnotations = parameterAnnotations;
                        if (clsAnnotationType.equals(HeaderParam.class)) {
                            z = false;
                            this.f1222i.add(new HeaderSubstitution(((HeaderParam) annotation).value(), i3, false));
                        } else {
                            z = false;
                            if (clsAnnotationType.equals(BodyParam.class)) {
                                numValueOf = Integer.valueOf(i3);
                                strValue = ((BodyParam) annotation).value();
                                type = method.getGenericParameterTypes()[i3];
                            } else if (clsAnnotationType.equals(FormParam.class)) {
                                FormParam formParam = (FormParam) annotation;
                                this.f1221h.add(new Substitution(formParam.value(), i3, !formParam.encoded()));
                                strValue = ContentType.APPLICATION_X_WWW_FORM_URLENCODED;
                                type = String.class;
                            }
                        }
                    }
                    z2 = z;
                    parameterAnnotations = parameterAnnotations;
                }
                z = false;
                z2 = z;
                parameterAnnotations = parameterAnnotations;
            }
        }
        boolean z3 = z2;
        this.e.sort(new Comparator() { // from class: com.azure.core.implementation.http.rest.j0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((RangeReplaceSubstitution) obj).compareTo((RangeReplaceSubstitution) obj2);
            }
        });
        this.f.sort(new Comparator() { // from class: com.azure.core.implementation.http.rest.j0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((RangeReplaceSubstitution) obj).compareTo((RangeReplaceSubstitution) obj2);
            }
        });
        this.f1224k = numValueOf;
        this.l = strValue;
        this.m = type;
        boolean zJ = j(this.o);
        Class<?>[] parameterTypes = method.getParameterTypes();
        ?? r9 = -1;
        ?? r10 = -1;
        ?? r6 = z3;
        while (r6 < parameterTypes.length) {
            Class<?> cls = parameterTypes[r6];
            if (cls == Context.class && r9 == -1) {
                r7 = r6;
            } else {
                r7 = r9;
                r7 = r9;
                r8 = r10;
                r8 = r10;
                if (cls == RequestOptions.class && r10 == -1) {
                    r8 = r6;
                }
            }
            if (zJ) {
                r7 = r9;
                r8 = r10;
                r8 = r10;
                zJ = true;
            } else {
                r7 = r9;
                if (j(cls)) {
                    r7 = r9;
                    r8 = r10;
                    r8 = r10;
                    zJ = true;
                } else {
                    r8 = r10;
                    zJ = z3;
                }
            }
            r6++;
            r9 = r7;
            r10 = r8;
        }
        this.t = zJ;
        if (zJ) {
            Type typeArgument = TypeUtil.getTypeArgument(this.o);
            this.u = k(typeArgument);
            this.y = TypeUtil.isTypeOrSubTypeOf(ResponseBase.class, typeArgument);
        } else {
            this.u = k(this.o);
            this.y = TypeUtil.isTypeOrSubTypeOf(ResponseBase.class, this.o);
        }
        this.r = r9 == true ? 1 : 0;
        this.s = r10 == true ? 1 : 0;
        Type typeUnwrapReturnType = unwrapReturnType(this.o);
        this.v = isReturnTypeDecodeable(typeUnwrapReturnType);
        this.w = isResponseEagerlyRead(typeUnwrapReturnType);
        this.x = isResponseBodyIgnored(typeUnwrapReturnType);
        this.z = swaggerInterfaceParser.getServiceName() + "." + method.getName();
        RestProxyUtils.validateResumeOperationIsNotPresent(method);
    }

    public static boolean isResponseBodyIgnored(Type type) {
        if (type == null) {
            return false;
        }
        return TypeUtil.isTypeOrSubTypeOf(type, Void.TYPE) || TypeUtil.isTypeOrSubTypeOf(type, Void.class);
    }

    public static boolean isResponseEagerlyRead(Type type) {
        if (type == null) {
            return false;
        }
        return isReturnTypeDecodeable(type);
    }

    public static boolean isReturnTypeDecodeable(Type type) {
        return (type == null || TypeUtil.isTypeOrSubTypeOf(type, BinaryData.class) || TypeUtil.isTypeOrSubTypeOf(type, byte[].class) || TypeUtil.isTypeOrSubTypeOf(type, ByteBuffer.class) || TypeUtil.isTypeOrSubTypeOf(type, InputStream.class) || TypeUtil.isTypeOrSubTypeOf(type, Void.TYPE) || TypeUtil.isTypeOrSubTypeOf(type, Void.class)) ? false : true;
    }
}
