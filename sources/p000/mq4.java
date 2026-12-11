package p000;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mq4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f10741a = 0;

    static {
        String[] strArr = {"org.mozilla.javascript.VMBridge_custom", "org.mozilla.javascript.jdk18.VMBridge_jdk18"};
        for (int i = 0; i != 2; i++) {
            Class clsM9973h = t93.m9973h(strArr[i]);
            if (clsM9973h != null) {
                Object objNewInstance = null;
                try {
                    objNewInstance = clsM9973h.getDeclaredConstructor(null).newInstance(null);
                } catch (IllegalAccessException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
                }
                if (objNewInstance != null) {
                    throw new ClassCastException();
                }
            }
        }
        throw new IllegalStateException("Failed to create VMBridge instance");
    }
}
