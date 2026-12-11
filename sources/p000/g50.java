package p000;

import android.util.Log;
import com.google.firebase.C0618a;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g50 implements uh3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5621b;

    public /* synthetic */ g50(Object obj, int i) {
        this.f5620a = i;
        this.f5621b = obj;
    }

    @Override // p000.uh3
    public final Object get() {
        int i = this.f5620a;
        Object obj = this.f5621b;
        switch (i) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new zz1("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new zz1(n32.m7633i("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new zz1(n32.m7633i("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new zz1(n32.m7632h("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new zz1(n32.m7632h("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new sq1((C0618a) obj);
        }
    }
}
