package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AnnotatedClassResolver {
    public static final Annotations i = AnnotationCollector.emptyAnnotations();
    public static final Class<?> j = Object.class;
    public static final Class<?> k = Enum.class;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Class<?> f336l = List.class;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Class<?> f337m = Map.class;
    public final MapperConfig<?> a;
    public final AnnotationIntrospector b;
    public final ClassIntrospector.MixInResolver c;
    public final TypeBindings d;
    public final JavaType e;
    public final Class<?> f;
    public final Class<?> g;
    public final boolean h;

    public AnnotatedClassResolver(MapperConfig<?> mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        this.a = mapperConfig;
        this.e = javaType;
        Class<?> rawClass = javaType.getRawClass();
        this.f = rawClass;
        this.c = mixInResolver;
        this.d = javaType.getBindings();
        AnnotationIntrospector annotationIntrospector = mapperConfig.isAnnotationProcessingEnabled() ? mapperConfig.getAnnotationIntrospector() : null;
        this.b = annotationIntrospector;
        this.g = mixInResolver != null ? mixInResolver.findMixInClassFor(rawClass) : null;
        this.h = (annotationIntrospector == null || (ClassUtil.isJDKClass(rawClass) && javaType.isContainerType())) ? false : true;
    }

    public static void d(JavaType javaType, List<JavaType> list, boolean z2) {
        Class<?> rawClass = javaType.getRawClass();
        if (z2) {
            if (f(list, rawClass)) {
                return;
            }
            list.add(javaType);
            if (rawClass == f336l || rawClass == f337m) {
                return;
            }
        }
        Iterator<JavaType> it = javaType.getInterfaces().iterator();
        while (it.hasNext()) {
            d(it.next(), list, true);
        }
    }

    public static void e(JavaType javaType, List<JavaType> list, boolean z2) {
        Class<?> rawClass = javaType.getRawClass();
        if (rawClass == j || rawClass == k) {
            return;
        }
        if (z2) {
            if (f(list, rawClass)) {
                return;
            } else {
                list.add(javaType);
            }
        }
        Iterator<JavaType> it = javaType.getInterfaces().iterator();
        while (it.hasNext()) {
            d(it.next(), list, true);
        }
        JavaType superClass = javaType.getSuperClass();
        if (superClass != null) {
            e(superClass, list, true);
        }
    }

    public static boolean f(List<JavaType> list, Class<?> cls) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2).getRawClass() == cls) {
                return true;
            }
        }
        return false;
    }

    public static AnnotatedClass g(MapperConfig<?> mapperConfig, Class<?> cls) {
        return new AnnotatedClass(cls);
    }

    public static AnnotatedClass h(Class<?> cls) {
        return new AnnotatedClass(cls);
    }

    public static boolean l(MapperConfig<?> mapperConfig, Class<?> cls) {
        return mapperConfig == null || mapperConfig.findMixInClassFor(cls) == null;
    }

    public static AnnotatedClass resolve(MapperConfig<?> mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        return (javaType.isArrayType() && l(mapperConfig, javaType.getRawClass())) ? g(mapperConfig, javaType.getRawClass()) : new AnnotatedClassResolver(mapperConfig, javaType, mixInResolver).j();
    }

    public static AnnotatedClass resolveWithoutSuperTypes(MapperConfig<?> mapperConfig, Class<?> cls) {
        return resolveWithoutSuperTypes(mapperConfig, cls, mapperConfig);
    }

    public final AnnotationCollector a(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!annotationCollector.isPresent(annotation)) {
                    annotationCollector = annotationCollector.addOrOverride(annotation);
                    if (this.b.isAnnotationBundle(annotation)) {
                        annotationCollector = c(annotationCollector, annotation);
                    }
                }
            }
        }
        return annotationCollector;
    }

    public final AnnotationCollector b(AnnotationCollector annotationCollector, Class<?> cls, Class<?> cls2) {
        if (cls2 != null) {
            annotationCollector = a(annotationCollector, ClassUtil.findClassAnnotations(cls2));
            Iterator<Class<?>> it = ClassUtil.findSuperClasses(cls2, cls, false).iterator();
            while (it.hasNext()) {
                annotationCollector = a(annotationCollector, ClassUtil.findClassAnnotations(it.next()));
            }
        }
        return annotationCollector;
    }

    public final AnnotationCollector c(AnnotationCollector annotationCollector, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.findClassAnnotations(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !annotationCollector.isPresent(annotation2)) {
                annotationCollector = annotationCollector.addOrOverride(annotation2);
                if (this.b.isAnnotationBundle(annotation2)) {
                    annotationCollector = c(annotationCollector, annotation2);
                }
            }
        }
        return annotationCollector;
    }

    public final Annotations i(List<JavaType> list) {
        if (this.b == null) {
            return i;
        }
        ClassIntrospector.MixInResolver mixInResolver = this.c;
        boolean z2 = mixInResolver != null && (!(mixInResolver instanceof SimpleMixInResolver) || ((SimpleMixInResolver) mixInResolver).hasMixIns());
        if (!z2 && !this.h) {
            return i;
        }
        AnnotationCollector annotationCollectorEmptyCollector = AnnotationCollector.emptyCollector();
        Class<?> cls = this.g;
        if (cls != null) {
            annotationCollectorEmptyCollector = b(annotationCollectorEmptyCollector, this.f, cls);
        }
        if (this.h) {
            annotationCollectorEmptyCollector = a(annotationCollectorEmptyCollector, ClassUtil.findClassAnnotations(this.f));
        }
        for (JavaType javaType : list) {
            if (z2) {
                Class<?> rawClass = javaType.getRawClass();
                annotationCollectorEmptyCollector = b(annotationCollectorEmptyCollector, rawClass, this.c.findMixInClassFor(rawClass));
            }
            if (this.h) {
                annotationCollectorEmptyCollector = a(annotationCollectorEmptyCollector, ClassUtil.findClassAnnotations(javaType.getRawClass()));
            }
        }
        if (z2) {
            annotationCollectorEmptyCollector = b(annotationCollectorEmptyCollector, Object.class, this.c.findMixInClassFor(Object.class));
        }
        return annotationCollectorEmptyCollector.asAnnotations();
    }

    public AnnotatedClass j() {
        ArrayList arrayList = new ArrayList(8);
        if (!this.e.hasRawClass(Object.class)) {
            if (this.e.isInterface()) {
                d(this.e, arrayList, false);
            } else {
                e(this.e, arrayList, false);
            }
        }
        return new AnnotatedClass(this.e, this.f, arrayList, this.g, i(arrayList), this.d, this.b, this.c, this.a.getTypeFactory(), this.h);
    }

    public AnnotatedClass k() {
        List<JavaType> listEmptyList = Collections.emptyList();
        return new AnnotatedClass(null, this.f, listEmptyList, this.g, i(listEmptyList), this.d, this.b, this.c, this.a.getTypeFactory(), this.h);
    }

    public static AnnotatedClass resolveWithoutSuperTypes(MapperConfig<?> mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        return (javaType.isArrayType() && l(mapperConfig, javaType.getRawClass())) ? g(mapperConfig, javaType.getRawClass()) : new AnnotatedClassResolver(mapperConfig, javaType, mixInResolver).k();
    }

    public static AnnotatedClass resolveWithoutSuperTypes(MapperConfig<?> mapperConfig, Class<?> cls, ClassIntrospector.MixInResolver mixInResolver) {
        if (cls.isArray() && l(mapperConfig, cls)) {
            return g(mapperConfig, cls);
        }
        return new AnnotatedClassResolver(mapperConfig, cls, mixInResolver).k();
    }

    public AnnotatedClassResolver(MapperConfig<?> mapperConfig, Class<?> cls, ClassIntrospector.MixInResolver mixInResolver) {
        this.a = mapperConfig;
        this.e = null;
        this.f = cls;
        this.c = mixInResolver;
        this.d = TypeBindings.emptyBindings();
        if (mapperConfig == null) {
            this.b = null;
            this.g = null;
        } else {
            this.b = mapperConfig.isAnnotationProcessingEnabled() ? mapperConfig.getAnnotationIntrospector() : null;
            this.g = mixInResolver != null ? mixInResolver.findMixInClassFor(cls) : null;
        }
        this.h = this.b != null;
    }
}
