package io.ktor.util.converters;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
import p000.d42;
import p000.fm3;
import p000.jd1;
import p000.lh0;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConversionServiceJvmKt {
    private static final Object convertSimpleTypes(String str, d42 d42Var) {
        if (nz1.m7903b(d42Var, fm3.m3701a(Integer.class))) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Float.class))) {
            return Float.valueOf(Float.parseFloat(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Double.class))) {
            return Double.valueOf(Double.parseDouble(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Long.class))) {
            return Long.valueOf(Long.parseLong(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Short.class))) {
            return Short.valueOf(Short.parseShort(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Boolean.class))) {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(String.class))) {
            return str;
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Character.class))) {
            return Character.valueOf(str.charAt(0));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(BigDecimal.class))) {
            return new BigDecimal(str);
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(BigInteger.class))) {
            return new BigInteger(str);
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(UUID.class))) {
            return UUID.fromString(str);
        }
        return null;
    }

    public static final Object platformDefaultFromValues(String str, d42 d42Var) {
        str.getClass();
        d42Var.getClass();
        Object objConvertSimpleTypes = convertSimpleTypes(str, d42Var);
        if (objConvertSimpleTypes != null) {
            return objConvertSimpleTypes;
        }
        Object obj = null;
        if (!lh0.m7202A(d42Var).isEnum()) {
            return null;
        }
        Object[] enumConstants = lh0.m7202A(d42Var).getEnumConstants();
        if (enumConstants != null) {
            for (Object obj2 : enumConstants) {
                obj2.getClass();
                if (nz1.m7903b(((Enum) obj2).name(), str)) {
                    obj = obj2;
                    break;
                }
            }
            if (obj != null) {
                return obj;
            }
        }
        throw new DataConversionException("Value " + str + " is not a enum member name of " + d42Var);
    }

    public static final List<String> platformDefaultToValues(Object obj) {
        obj.getClass();
        if (obj instanceof Enum) {
            return jd1.m6413S(((Enum) obj).name());
        }
        if (obj instanceof Integer) {
            return jd1.m6413S(((Integer) obj).toString());
        }
        if (obj instanceof Float) {
            return jd1.m6413S(((Float) obj).toString());
        }
        if (obj instanceof Double) {
            return jd1.m6413S(((Double) obj).toString());
        }
        if (obj instanceof Long) {
            return jd1.m6413S(((Long) obj).toString());
        }
        if (obj instanceof Boolean) {
            return jd1.m6413S(((Boolean) obj).toString());
        }
        if (obj instanceof Short) {
            return jd1.m6413S(((Short) obj).toString());
        }
        if (obj instanceof String) {
            return jd1.m6413S(((String) obj).toString());
        }
        if (obj instanceof Character) {
            return jd1.m6413S(((Character) obj).toString());
        }
        if (obj instanceof BigDecimal) {
            return jd1.m6413S(((BigDecimal) obj).toString());
        }
        if (obj instanceof BigInteger) {
            return jd1.m6413S(((BigInteger) obj).toString());
        }
        if (obj instanceof UUID) {
            return jd1.m6413S(((UUID) obj).toString());
        }
        return null;
    }
}
