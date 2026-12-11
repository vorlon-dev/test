package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ay3 extends yx3 {

    /* JADX INFO: renamed from: b */
    public final Class f1202b;

    /* JADX INFO: renamed from: c */
    public Object f1203c;

    public ay3(Class<?> cls) {
        cls.getClass();
        this.f1202b = cls;
    }

    @Override // p000.yx3
    /* JADX INFO: renamed from: a */
    public final Object mo1291a(wx3 wx3Var) {
        Object obj = this.f1203c;
        if (obj != null) {
            return obj;
        }
        Constructor<?>[] constructors = this.f1202b.getConstructors();
        constructors.getClass();
        loop0: for (Constructor<?> constructor : constructors) {
            constructor.getClass();
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            genericParameterTypes.getClass();
            int length = genericParameterTypes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    ArrayList arrayList = new ArrayList();
                    Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                    genericParameterTypes2.getClass();
                    for (Type type : genericParameterTypes2) {
                        if (type instanceof ParameterizedType) {
                            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                            actualTypeArguments.getClass();
                            Type type2 = (Type) AbstractC2606oe.m8110z(actualTypeArguments);
                            if (type2 instanceof WildcardType) {
                                Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                                upperBounds.getClass();
                                Type type3 = (Type) AbstractC2606oe.m8109y(upperBounds);
                                if (type3 instanceof Class) {
                                    arrayList.add(wx3Var.m11107b((Class) type3));
                                } else {
                                    arrayList.add(null);
                                }
                            } else if (type2 instanceof Class) {
                                arrayList.add(wx3Var.m11107b((Class) type2));
                            } else {
                                arrayList.add(null);
                            }
                        } else if (type instanceof Class) {
                            arrayList.add(wx3Var.mo3527a((Class) type));
                        } else {
                            arrayList.add(null);
                        }
                    }
                    Object[] array = arrayList.toArray(new Object[0]);
                    this.f1203c = constructor.newInstance(Arrays.copyOf(array, array.length));
                    break loop0;
                }
                Type type4 = genericParameterTypes[i];
                if (!(type4 instanceof ParameterizedType)) {
                    if (!(type4 instanceof Class)) {
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Constructor " + constructor + " could not identify param type: " + type4, null);
                        break;
                    }
                    if (!wx3Var.m11109d((Class) type4)) {
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Constructor " + constructor + " could not find service: " + type4, null);
                        break;
                    }
                    i++;
                } else {
                    Type[] actualTypeArguments2 = ((ParameterizedType) type4).getActualTypeArguments();
                    actualTypeArguments2.getClass();
                    Type type5 = (Type) AbstractC2606oe.m8110z(actualTypeArguments2);
                    if (type5 instanceof WildcardType) {
                        Type[] upperBounds2 = ((WildcardType) type5).getUpperBounds();
                        upperBounds2.getClass();
                        Type type6 = (Type) AbstractC2606oe.m8109y(upperBounds2);
                        if ((type6 instanceof Class) && !wx3Var.m11109d((Class) type6)) {
                            qd2 qd2Var3 = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, "Constructor " + constructor + " could not find service: " + type6, null);
                            break;
                        }
                        i++;
                    } else {
                        if (!(type5 instanceof Class)) {
                            break;
                        }
                        if (!wx3Var.m11109d((Class) type5)) {
                            qd2 qd2Var4 = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, "Constructor " + constructor + " could not find service: " + type5, null);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.f1203c;
    }
}
