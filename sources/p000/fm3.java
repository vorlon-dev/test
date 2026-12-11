package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fm3 {

    /* JADX INFO: renamed from: a */
    public static final gm3 f5138a;

    static {
        gm3 gm3Var = null;
        try {
            gm3Var = (gm3) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (gm3Var == null) {
            gm3Var = new gm3();
        }
        f5138a = gm3Var;
    }

    /* JADX INFO: renamed from: a */
    public static C1337dz m3701a(Class cls) {
        f5138a.getClass();
        return new C1337dz(cls);
    }

    /* JADX INFO: renamed from: b */
    public static mm4 m3702b(Class cls) {
        C1337dz c1337dzM3701a = m3701a(cls);
        List list = Collections.EMPTY_LIST;
        f5138a.getClass();
        list.getClass();
        return new mm4(c1337dzM3701a, list, 0);
    }

    /* JADX INFO: renamed from: c */
    public static mm4 m3703c(Class cls, v42 v42Var) {
        C1337dz c1337dzM3701a = m3701a(cls);
        List listSingletonList = Collections.singletonList(v42Var);
        f5138a.getClass();
        listSingletonList.getClass();
        return new mm4(c1337dzM3701a, listSingletonList, 0);
    }

    /* JADX INFO: renamed from: d */
    public static mm4 m3704d(Class cls, v42... v42VarArr) {
        C1337dz c1337dzM3701a = m3701a(cls);
        List listM8077c0 = AbstractC2606oe.m8077c0(v42VarArr);
        f5138a.getClass();
        return new mm4(c1337dzM3701a, listM8077c0, 0);
    }
}
