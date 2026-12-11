package p000;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o13 extends w35 implements yn1 {

    /* JADX INFO: renamed from: b */
    public final Object f11536b;

    public o13(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 2);
        this.f11536b = obj;
    }

    /* JADX INFO: renamed from: T */
    public static yn1 m7942T(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof yn1 ? (yn1) iInterfaceQueryLocalInterface : new fk5(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 3);
    }

    /* JADX INFO: renamed from: U */
    public static Object m7943U(yn1 yn1Var) {
        if (yn1Var instanceof o13) {
            return ((o13) yn1Var).f11536b;
        }
        IBinder iBinderAsBinder = yn1Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            C0522cg.m1952l(vc4.m10663p(length, "Unexpected number of IObjectWrapper declared fields: ", new StringBuilder(String.valueOf(length).length() + 53)));
            return null;
        }
        lh0.m7228k(field);
        if (field.isAccessible()) {
            C0522cg.m1952l("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
