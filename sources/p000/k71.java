package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k71 {

    /* JADX INFO: renamed from: b */
    public static final w24 f8989b = new w24(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q71 f8990a;

    public k71(q71 q71Var) {
        this.f8990a = q71Var;
    }

    /* JADX INFO: renamed from: a */
    public static Class m6693a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        w24 w24Var = f8989b;
        w24 w24Var2 = (w24) w24Var.get(classLoader);
        if (w24Var2 == null) {
            w24Var2 = new w24(0);
            w24Var.put(classLoader, w24Var2);
        }
        Class cls = (Class) w24Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        w24Var2.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: b */
    public static Class m6694b(ClassLoader classLoader, String str) {
        try {
            return m6693a(classLoader, str);
        } catch (ClassCastException e) {
            throw new j40(n32.m7633i("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e, 2);
        } catch (ClassNotFoundException e2) {
            throw new j40(n32.m7633i("Unable to instantiate fragment ", str, ": make sure class name exists"), e2, 2);
        }
    }
}
