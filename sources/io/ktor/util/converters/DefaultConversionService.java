package io.ktor.util.converters;

import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.C1337dz;
import p000.d42;
import p000.e42;
import p000.fm3;
import p000.h10;
import p000.j10;
import p000.j40;
import p000.jd1;
import p000.mr0;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.s42;
import p000.v42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultConversionService implements ConversionService {
    public static final DefaultConversionService INSTANCE = new DefaultConversionService();

    private DefaultConversionService() {
    }

    private final Object convertPrimitives(d42 d42Var, String str) {
        if (nz1.m7903b(d42Var, fm3.m3701a(Integer.TYPE))) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Float.TYPE))) {
            return Float.valueOf(Float.parseFloat(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Double.TYPE))) {
            return Double.valueOf(Double.parseDouble(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Long.TYPE))) {
            return Long.valueOf(Long.parseLong(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Short.TYPE))) {
            return Short.valueOf(Short.parseShort(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Character.TYPE))) {
            return Character.valueOf(o74.m7999t1(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(Boolean.TYPE))) {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (nz1.m7903b(d42Var, fm3.m3701a(String.class))) {
            return str;
        }
        return null;
    }

    private final Void throwConversionException(String str) throws DataConversionException {
        throw new DataConversionException(n32.m7633i("Type ", str, " is not supported in default data conversion service"));
    }

    public final Object fromValue(String str, d42 d42Var) throws DataConversionException {
        str.getClass();
        d42Var.getClass();
        Object objConvertPrimitives = convertPrimitives(d42Var, str);
        if (objConvertPrimitives != null) {
            return objConvertPrimitives;
        }
        Object objPlatformDefaultFromValues = ConversionServiceJvmKt.platformDefaultFromValues(str, d42Var);
        if (objPlatformDefaultFromValues != null) {
            return objPlatformDefaultFromValues;
        }
        throwConversionException(d42Var.toString());
        throw new j40(3);
    }

    @Override // io.ktor.util.converters.ConversionService
    public Object fromValues(List<String> list, TypeInfo typeInfo) throws DataConversionException {
        List listMo7536d;
        v42 v42Var;
        s42 s42Var;
        list.getClass();
        typeInfo.getClass();
        if (list.isEmpty()) {
            return null;
        }
        if (nz1.m7903b(typeInfo.getType(), fm3.m3701a(List.class)) || nz1.m7903b(typeInfo.getType(), fm3.m3701a(List.class))) {
            s42 kotlinType = typeInfo.getKotlinType();
            e42 e42VarMo7534b = (kotlinType == null || (listMo7536d = kotlinType.mo7536d()) == null || (v42Var = (v42) h10.m4378T0(listMo7536d)) == null || (s42Var = v42Var.f17457b) == null) ? null : s42Var.mo7534b();
            d42 d42Var = e42VarMo7534b instanceof d42 ? (d42) e42VarMo7534b : null;
            if (d42Var != null) {
                ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(INSTANCE.fromValue((String) it.next(), d42Var));
                }
                return arrayList;
            }
        }
        if (list.isEmpty()) {
            throw new DataConversionException("There are no values when trying to construct single value " + typeInfo);
        }
        if (list.size() <= 1) {
            return fromValue((String) h10.m4378T0(list), typeInfo.getType());
        }
        throw new DataConversionException("There are multiple values when trying to construct single value " + typeInfo);
    }

    @Override // io.ktor.util.converters.ConversionService
    public List<String> toValues(Object obj) throws DataConversionException {
        if (obj == null) {
            return mr0.f10746a;
        }
        List<String> listPlatformDefaultToValues = ConversionServiceJvmKt.platformDefaultToValues(obj);
        if (listPlatformDefaultToValues != null) {
            return listPlatformDefaultToValues;
        }
        if (obj instanceof Iterable) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                h10.m4392v0(INSTANCE.toValues(it.next()), arrayList);
            }
            return arrayList;
        }
        C1337dz c1337dzM3701a = fm3.m3701a(obj.getClass());
        if (c1337dzM3701a.equals(fm3.m3701a(Integer.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(Float.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(Double.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(Long.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(Short.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(Character.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(Boolean.TYPE)) || c1337dzM3701a.equals(fm3.m3701a(String.class))) {
            return jd1.m6413S(obj.toString());
        }
        throw new DataConversionException("Class " + c1337dzM3701a + " is not supported in default data conversion service");
    }
}
