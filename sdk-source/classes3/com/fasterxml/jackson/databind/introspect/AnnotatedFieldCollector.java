package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AnnotatedFieldCollector extends CollectorBase {
    public final TypeFactory a;
    public final ClassIntrospector.MixInResolver b;
    public final boolean c;

    public static final class FieldBuilder {
        public final TypeResolutionContext a;
        public final Field b;
        public AnnotationCollector c = AnnotationCollector.emptyCollector();

        public FieldBuilder(TypeResolutionContext typeResolutionContext, Field field) {
            this.a = typeResolutionContext;
            this.b = field;
        }

        public AnnotatedField a() {
            return new AnnotatedField(this.a, this.b, this.c.asAnnotationMap());
        }
    }

    public AnnotatedFieldCollector(AnnotationIntrospector annotationIntrospector, TypeFactory typeFactory, ClassIntrospector.MixInResolver mixInResolver, boolean z2) {
        super(annotationIntrospector);
        this.a = typeFactory;
        this.b = annotationIntrospector == null ? null : mixInResolver;
        this.c = z2;
    }

    public static List<AnnotatedField> collectFields(AnnotationIntrospector annotationIntrospector, TypeResolutionContext typeResolutionContext, ClassIntrospector.MixInResolver mixInResolver, TypeFactory typeFactory, JavaType javaType, boolean z2) {
        return new AnnotatedFieldCollector(annotationIntrospector, typeFactory, mixInResolver, z2).f(typeResolutionContext, javaType);
    }

    public final void c(Class<?> cls, Class<?> cls2, Map<String, FieldBuilder> map) {
        FieldBuilder fieldBuilder;
        Iterator<Class<?>> it = ClassUtil.findSuperClasses(cls, cls2, true).iterator();
        while (it.hasNext()) {
            for (Field field : it.next().getDeclaredFields()) {
                if (e(field) && (fieldBuilder = map.get(field.getName())) != null) {
                    fieldBuilder.c = collectAnnotations(fieldBuilder.c, field.getDeclaredAnnotations());
                }
            }
        }
    }

    public final Map<String, FieldBuilder> d(TypeResolutionContext typeResolutionContext, JavaType javaType, Map<String, FieldBuilder> map) {
        ClassIntrospector.MixInResolver mixInResolver;
        Class<?> clsFindMixInClassFor;
        JavaType superClass = javaType.getSuperClass();
        if (superClass == null) {
            return map;
        }
        Class<?> rawClass = javaType.getRawClass();
        Map<String, FieldBuilder> mapD = d(new TypeResolutionContext.Basic(this.a, superClass.getBindings()), superClass, map);
        for (Field field : rawClass.getDeclaredFields()) {
            if (e(field)) {
                if (mapD == null) {
                    mapD = new LinkedHashMap<>();
                }
                FieldBuilder fieldBuilder = new FieldBuilder(typeResolutionContext, field);
                if (this.c) {
                    fieldBuilder.c = collectAnnotations(fieldBuilder.c, field.getDeclaredAnnotations());
                }
                mapD.put(field.getName(), fieldBuilder);
            }
        }
        if (mapD != null && (mixInResolver = this.b) != null && (clsFindMixInClassFor = mixInResolver.findMixInClassFor(rawClass)) != null) {
            c(clsFindMixInClassFor, rawClass, mapD);
        }
        return mapD;
    }

    public final boolean e(Field field) {
        return (field.isSynthetic() || Modifier.isStatic(field.getModifiers())) ? false : true;
    }

    public List<AnnotatedField> f(TypeResolutionContext typeResolutionContext, JavaType javaType) {
        Map<String, FieldBuilder> mapD = d(typeResolutionContext, javaType, null);
        if (mapD == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(mapD.size());
        Iterator<FieldBuilder> it = mapD.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        return arrayList;
    }
}
