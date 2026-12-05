package com.azure.core.implementation.jackson;

import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.serializer.MemberNameConverter;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.PackageVersion;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.util.BeanUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class MemberNameConverterImpl implements MemberNameConverter {
    public static final ClientLogger d = new ClientLogger((Class<?>) MemberNameConverterImpl.class);
    public final ObjectMapper a;
    public final boolean b;
    public boolean c = true;

    public MemberNameConverterImpl(ObjectMapper objectMapper) {
        this.a = objectMapper;
        this.b = PackageVersion.VERSION.getMinorVersion() >= 12;
    }

    public static String b(AnnotatedMethod annotatedMethod) {
        return BeanUtil.okNameForGetter(annotatedMethod, false);
    }

    public static boolean c(Method method) {
        Class<?> returnType = method.getReturnType();
        return (method.getParameterCount() != 0 || returnType == Void.TYPE || returnType == Void.class) ? false : true;
    }

    public final String a(Method method) {
        SerializationConfig serializationConfig = this.a.getSerializationConfig();
        String strB = null;
        AnnotatedClass annotatedClassResolve = AnnotatedClassResolver.resolve(serializationConfig, this.a.constructType(method.getDeclaringClass()), (ClassIntrospector.MixInResolver) null);
        AnnotatedMethod annotatedMethodFindMethod = annotatedClassResolve.findMethod(method.getName(), method.getParameterTypes());
        String name = annotatedMethodFindMethod.getName();
        if (this.b && this.c) {
            try {
                strB = JacksonDatabind212.b(serializationConfig, annotatedClassResolve, annotatedMethodFindMethod, name);
            } catch (Throwable th) {
                if (th instanceof LinkageError) {
                    this.c = false;
                    d.log(LogLevel.VERBOSE, new c0(), th);
                }
                throw th;
            }
        }
        return strB == null ? b(annotatedMethodFindMethod) : strB;
    }

    @Override // com.azure.core.util.serializer.MemberNameConverter
    public String convertMemberName(Member member) {
        if (Modifier.isTransient(member.getModifiers())) {
            return null;
        }
        VisibilityChecker visibilityChecker = this.a.getVisibilityChecker();
        if (member instanceof Field) {
            Field field = (Field) member;
            if (field.isAnnotationPresent(JsonIgnore.class) || !visibilityChecker.isFieldVisible(field)) {
                if (field.isAnnotationPresent(JsonProperty.class)) {
                    d.atInfo().addKeyValue("field", field.getName()).log("Field is annotated with JsonProperty but isn't accessible to JacksonJsonSerializer.");
                }
                return null;
            }
            if (!field.isAnnotationPresent(JsonProperty.class)) {
                return field.getName();
            }
            String strValue = field.getDeclaredAnnotation(JsonProperty.class).value();
            return CoreUtils.isNullOrEmpty(strValue) ? field.getName() : strValue;
        }
        if (member instanceof Method) {
            Method method = (Method) member;
            if (c(method) && !method.isAnnotationPresent(JsonIgnore.class) && visibilityChecker.isGetterVisible(method)) {
                String strA = a(method);
                if (method.isAnnotationPresent(JsonGetter.class)) {
                    String strValue2 = method.getDeclaredAnnotation(JsonGetter.class).value();
                    return CoreUtils.isNullOrEmpty(strValue2) ? strA : strValue2;
                }
                if (!method.isAnnotationPresent(JsonProperty.class)) {
                    return strA;
                }
                String strValue3 = method.getDeclaredAnnotation(JsonProperty.class).value();
                return CoreUtils.isNullOrEmpty(strValue3) ? strA : strValue3;
            }
            if (method.isAnnotationPresent(JsonGetter.class) || method.isAnnotationPresent(JsonProperty.class)) {
                d.atInfo().addKeyValue(LoggingKeys.HTTP_METHOD_KEY, method.getName()).log("Method is annotated with either JsonGetter or JsonProperty but isn't accessible to JacksonJsonSerializer.");
            }
        }
        return null;
    }
}
