package com.azure.core.implementation;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class TypeUtil {
    public static final Map<Type, Type> a = new ConcurrentHashMap();

    public static /* synthetic */ Type c(Type type, Type type2) {
        if (!(type instanceof ParameterizedType)) {
            return ((Class) type).getGenericSuperclass();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type genericSuperclass = ((Class) parameterizedType.getRawType()).getGenericSuperclass();
        if (!(genericSuperclass instanceof ParameterizedType)) {
            return genericSuperclass;
        }
        Type[] typeArguments = getTypeArguments(genericSuperclass);
        TypeVariable<?>[] typeParameters = ((GenericDeclaration) parameterizedType.getRawType()).getTypeParameters();
        int i2 = 0;
        for (int i3 = 0; i3 != typeArguments.length; i3++) {
            int i4 = 0;
            while (i3 < typeParameters.length) {
                if (typeParameters[i4].equals(typeArguments[i3])) {
                    typeArguments[i3] = parameterizedType.getActualTypeArguments()[i2];
                    i2++;
                    break;
                }
                i4++;
            }
        }
        return createParameterizedType(((ParameterizedType) genericSuperclass).getRawType(), typeArguments);
    }

    public static ParameterizedType createParameterizedType(final Type type, final Type... typeArr) {
        return new ParameterizedType() { // from class: com.azure.core.implementation.TypeUtil.1
            @Override // java.lang.reflect.ParameterizedType
            public Type[] getActualTypeArguments() {
                return typeArr;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type getOwnerType() {
                return null;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type getRawType() {
                return type;
            }
        };
    }

    public static /* synthetic */ boolean d(Class cls, Class cls2) {
        return cls2 == cls;
    }

    public static List<Class<?>> getAllClasses(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null) {
            arrayList.add(cls);
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public static Class<?> getRawClass(Type type) {
        return type instanceof ParameterizedType ? (Class) ((ParameterizedType) type).getRawType() : (Class) type;
    }

    public static Type getRestResponseBodyType(Type type) {
        Type[] typeArguments = getTypeArguments(type);
        return (typeArguments == null || typeArguments.length <= 0) ? getRestResponseBodyType(getSuperType(type)) : typeArguments[typeArguments.length - 1];
    }

    public static Type getSuperType(final Type type) {
        Map<Type, Type> map = a;
        Type type2 = map.get(type);
        return type2 != null ? type2 : map.computeIfAbsent(type, new Function() { // from class: com.azure.core.implementation.f0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TypeUtil.c(type, (Type) obj);
            }
        });
    }

    public static Type getTypeArgument(Type type) {
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getActualTypeArguments()[0];
        }
        return null;
    }

    public static Type[] getTypeArguments(Type type) {
        return !(type instanceof ParameterizedType) ? new Type[0] : ((ParameterizedType) type).getActualTypeArguments();
    }

    public static boolean isTypeOrSubTypeOf(Type type, Type type2) {
        return getRawClass(type2).isAssignableFrom(getRawClass(type));
    }

    public static boolean typeImplementsInterface(Type type, final Class<?> cls) {
        if (getRawClass(type) == cls) {
            return true;
        }
        return type instanceof ParameterizedType ? typeImplementsInterface(((ParameterizedType) type).getRawType(), cls) : Arrays.stream(((Class) type).getInterfaces()).anyMatch(new Predicate() { // from class: com.azure.core.implementation.e0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TypeUtil.d(cls, (Class) obj);
            }
        });
    }

    public static Type getSuperType(Type type, Class<?> cls) {
        while (type != null && getRawClass(type) != cls) {
            type = getSuperType(type);
        }
        return type;
    }
}
