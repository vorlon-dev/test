package p000;

import android.graphics.Typeface;
import androidx.media3.common.C0104C;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rm4 extends qm4 {
    @Override // p000.qm4
    /* JADX INFO: renamed from: D0 */
    public final Typeface mo9296D0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f14244b0, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f14250h0.invoke(null, objNewInstance, C0104C.SANS_SERIF_NAME, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            qg1.m9205m(e);
            return null;
        }
    }

    @Override // p000.qm4
    /* JADX INFO: renamed from: G0 */
    public final Method mo9298G0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
