package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class JavaUtilCollectionsDeserializers {
    public static final int TYPE_AS_LIST = 11;

    public static class JavaUtilCollectionsConverter implements Converter<Object, Object> {
        public final JavaType a;
        public final int b;

        public JavaUtilCollectionsConverter(int i, JavaType javaType) {
            this.a = javaType;
            this.b = i;
        }

        public final void a(int i) {
            if (i == 1) {
                return;
            }
            throw new IllegalArgumentException("Can not deserialize Singleton container from " + i + " entries");
        }

        @Override // com.fasterxml.jackson.databind.util.Converter
        public Object convert(Object obj) {
            if (obj == null) {
                return null;
            }
            switch (this.b) {
                case 1:
                    Set set = (Set) obj;
                    a(set.size());
                    return Collections.singleton(set.iterator().next());
                case 2:
                    List list = (List) obj;
                    a(list.size());
                    return Collections.singletonList(list.get(0));
                case 3:
                    Map map = (Map) obj;
                    a(map.size());
                    Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                case 4:
                    return Collections.unmodifiableSet((Set) obj);
                case 5:
                    return Collections.unmodifiableList((List) obj);
                case 6:
                    return Collections.unmodifiableMap((Map) obj);
                case 7:
                    return Collections.synchronizedSet((Set) obj);
                case 8:
                    return Collections.synchronizedCollection((Collection) obj);
                case 9:
                    return Collections.synchronizedList((List) obj);
                case 10:
                    return Collections.synchronizedMap((Map) obj);
                default:
                    return obj;
            }
        }

        @Override // com.fasterxml.jackson.databind.util.Converter
        public JavaType getInputType(TypeFactory typeFactory) {
            return this.a;
        }

        @Override // com.fasterxml.jackson.databind.util.Converter
        public JavaType getOutputType(TypeFactory typeFactory) {
            return this.a;
        }
    }

    public static String a(String str) {
        if (str.startsWith("Singleton")) {
            return str.substring(9);
        }
        return null;
    }

    public static String b(String str) {
        if (str.startsWith("Synchronized")) {
            return str.substring(12);
        }
        return null;
    }

    public static String c(String str) {
        if (str.startsWith("Unmodifiable")) {
            return str.substring(12);
        }
        return null;
    }

    public static String d(String str) {
        if (str.startsWith("java.util.Arrays$")) {
            return str.substring(17);
        }
        return null;
    }

    public static String e(String str) {
        if (str.startsWith("java.util.ImmutableCollections$")) {
            return str.substring(31);
        }
        return null;
    }

    public static String f(String str) {
        if (str.startsWith("java.util.Collections$")) {
            return str.substring(22);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    public static JsonDeserializer<?> findForCollection(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        JavaUtilCollectionsConverter javaUtilCollectionsConverterG;
        String name = javaType.getRawClass().getName();
        if (!name.startsWith("java.util.")) {
            return null;
        }
        String strF = f(name);
        if (strF == null) {
            String strD = d(name);
            if (strD != null) {
                if (strD.contains("List")) {
                    return new StdDelegatingDeserializer(g(11, javaType, List.class));
                }
                return null;
            }
            String strE = e(name);
            if (strE != null) {
                if (strE.contains("List")) {
                    return new StdDelegatingDeserializer(g(11, javaType, List.class));
                }
                if (strE.contains("Set")) {
                    return new StdDelegatingDeserializer(g(4, javaType, Set.class));
                }
            }
            return null;
        }
        String strC = c(strF);
        if (strC == null) {
            String strA = a(strF);
            if (strA == null) {
                String strB = b(strF);
                if (strB == null) {
                    javaUtilCollectionsConverterG = null;
                } else if (strB.endsWith("Set")) {
                    javaUtilCollectionsConverterG = g(7, javaType, Set.class);
                } else if (strB.endsWith("List")) {
                    javaUtilCollectionsConverterG = g(9, javaType, List.class);
                } else if (strB.endsWith("Collection")) {
                    javaUtilCollectionsConverterG = g(8, javaType, Collection.class);
                } else {
                    javaUtilCollectionsConverterG = null;
                }
            } else if (strA.endsWith("Set")) {
                javaUtilCollectionsConverterG = g(1, javaType, Set.class);
            } else if (strA.endsWith("List")) {
                javaUtilCollectionsConverterG = g(2, javaType, List.class);
            } else {
                javaUtilCollectionsConverterG = null;
            }
        } else if (strC.endsWith("Set")) {
            javaUtilCollectionsConverterG = g(4, javaType, Set.class);
        } else if (strC.endsWith("List")) {
            javaUtilCollectionsConverterG = g(5, javaType, List.class);
        } else {
            javaUtilCollectionsConverterG = null;
        }
        if (javaUtilCollectionsConverterG == null) {
            return null;
        }
        return new StdDelegatingDeserializer(javaUtilCollectionsConverterG);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public static JsonDeserializer<?> findForMap(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        JavaUtilCollectionsConverter javaUtilCollectionsConverterG;
        String name = javaType.getRawClass().getName();
        String strF = f(name);
        if (strF != null) {
            String strC = c(strF);
            if (strC == null) {
                String strA = a(strF);
                if (strA == null) {
                    String strB = b(strF);
                    if (strB == null || !strB.contains("Map")) {
                        javaUtilCollectionsConverterG = null;
                    } else {
                        javaUtilCollectionsConverterG = g(10, javaType, Map.class);
                    }
                } else if (strA.contains("Map")) {
                    javaUtilCollectionsConverterG = g(3, javaType, Map.class);
                } else {
                    javaUtilCollectionsConverterG = null;
                }
            } else if (strC.contains("Map")) {
                javaUtilCollectionsConverterG = g(6, javaType, Map.class);
            } else {
                javaUtilCollectionsConverterG = null;
            }
        } else {
            String strE = e(name);
            if (strE == null || !strE.contains("Map")) {
                javaUtilCollectionsConverterG = null;
            } else {
                javaUtilCollectionsConverterG = g(6, javaType, Map.class);
            }
        }
        if (javaUtilCollectionsConverterG == null) {
            return null;
        }
        return new StdDelegatingDeserializer(javaUtilCollectionsConverterG);
    }

    public static JavaUtilCollectionsConverter g(int i, JavaType javaType, Class<?> cls) {
        return new JavaUtilCollectionsConverter(i, javaType.findSuperType(cls));
    }
}
