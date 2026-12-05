package com.fasterxml.jackson.databind.jdk14;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class JDK14Util {

    public static class CreatorLocator {
        public final BeanDescription a;
        public final DeserializationConfig b;
        public final AnnotationIntrospector c;
        public final List<AnnotatedConstructor> d;
        public final AnnotatedConstructor e;
        public final RawTypeName[] f;

        public CreatorLocator(DeserializationContext deserializationContext, BeanDescription beanDescription) {
            AnnotatedConstructor annotatedConstructorFindDefaultConstructor;
            this.a = beanDescription;
            this.c = deserializationContext.getAnnotationIntrospector();
            this.b = deserializationContext.getConfig();
            RawTypeName[] rawTypeNameArrB = RecordAccessor.c().b(beanDescription.getBeanClass());
            this.f = rawTypeNameArrB;
            int length = rawTypeNameArrB.length;
            if (length != 0) {
                List<AnnotatedConstructor> constructors = beanDescription.getConstructors();
                this.d = constructors;
                Iterator<AnnotatedConstructor> it = constructors.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        annotatedConstructorFindDefaultConstructor = null;
                        break;
                    }
                    AnnotatedConstructor next = it.next();
                    if (next.getParameterCount() == length) {
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                annotatedConstructorFindDefaultConstructor = next;
                                break loop0;
                            } else if (!next.getRawParameterType(i).equals(this.f[i].a)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            } else {
                annotatedConstructorFindDefaultConstructor = beanDescription.findDefaultConstructor();
                this.d = Collections.singletonList(annotatedConstructorFindDefaultConstructor);
            }
            if (annotatedConstructorFindDefaultConstructor != null) {
                this.e = annotatedConstructorFindDefaultConstructor;
                return;
            }
            throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + ClassUtil.getTypeDescription(this.a.getType()));
        }

        public AnnotatedConstructor a(List<String> list) {
            for (AnnotatedConstructor annotatedConstructor : this.d) {
                JsonCreator.Mode modeFindCreatorAnnotation = this.c.findCreatorAnnotation(this.b, annotatedConstructor);
                if (modeFindCreatorAnnotation != null && JsonCreator.Mode.DISABLED != modeFindCreatorAnnotation && (JsonCreator.Mode.DELEGATING == modeFindCreatorAnnotation || annotatedConstructor != this.e)) {
                    return null;
                }
            }
            for (RawTypeName rawTypeName : this.f) {
                list.add(rawTypeName.b);
            }
            return this.e;
        }
    }

    public static class RawTypeName {
        public final Class<?> a;
        public final String b;

        public RawTypeName(Class<?> cls, String str) {
            this.a = cls;
            this.b = str;
        }
    }

    public static class RecordAccessor {
        public static final RecordAccessor d;
        public static final RuntimeException e;
        public final Method a;
        public final Method b;
        public final Method c;

        static {
            RecordAccessor recordAccessor = null;
            try {
                e = null;
                recordAccessor = new RecordAccessor();
            } catch (RuntimeException e2) {
                e = e2;
            }
            d = recordAccessor;
            e = e;
        }

        public RecordAccessor() throws RuntimeException {
            try {
                this.a = Class.class.getMethod("getRecordComponents", null);
                Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
                this.b = cls.getMethod("getName", null);
                this.c = cls.getMethod("getType", null);
            } catch (Exception e2) {
                throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e2.getClass().getName(), e2.getMessage()), e2);
            }
        }

        public static RecordAccessor c() {
            RuntimeException runtimeException = e;
            if (runtimeException == null) {
                return d;
            }
            throw runtimeException;
        }

        public String[] a(Class<?> cls) throws IllegalArgumentException {
            Object[] objArrD = d(cls);
            String[] strArr = new String[objArrD.length];
            for (int i = 0; i < objArrD.length; i++) {
                try {
                    strArr[i] = (String) this.b.invoke(objArrD[i], null);
                } catch (Exception e2) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i), Integer.valueOf(objArrD.length), ClassUtil.nameOf(cls)), e2);
                }
            }
            return strArr;
        }

        public RawTypeName[] b(Class<?> cls) throws IllegalArgumentException {
            Object[] objArrD = d(cls);
            RawTypeName[] rawTypeNameArr = new RawTypeName[objArrD.length];
            for (int i = 0; i < objArrD.length; i++) {
                try {
                    try {
                        rawTypeNameArr[i] = new RawTypeName((Class) this.c.invoke(objArrD[i], null), (String) this.b.invoke(objArrD[i], null));
                    } catch (Exception e2) {
                        throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", Integer.valueOf(i), Integer.valueOf(objArrD.length), ClassUtil.nameOf(cls)), e2);
                    }
                } catch (Exception e3) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i), Integer.valueOf(objArrD.length), ClassUtil.nameOf(cls)), e3);
                }
            }
            return rawTypeNameArr;
        }

        public Object[] d(Class<?> cls) throws IllegalArgumentException {
            try {
                return (Object[]) this.a.invoke(cls, null);
            } catch (Exception unused) {
                throw new IllegalArgumentException("Failed to access RecordComponents of type " + ClassUtil.nameOf(cls));
            }
        }
    }

    public static AnnotatedConstructor findRecordConstructor(DeserializationContext deserializationContext, BeanDescription beanDescription, List<String> list) {
        return new CreatorLocator(deserializationContext, beanDescription).a(list);
    }

    public static String[] getRecordFieldNames(Class<?> cls) {
        return RecordAccessor.c().a(cls);
    }
}
