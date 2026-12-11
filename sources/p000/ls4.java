package p000;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ls4 extends qs4 {

    /* JADX INFO: renamed from: c */
    public static ls4 f10158c;

    /* JADX INFO: renamed from: b */
    public final Application f10160b;
    public static final ks4 Companion = new ks4();

    /* JADX INFO: renamed from: d */
    public static final qb4 f10159d = new qb4(2);

    public ls4(Application application) {
        this.f10160b = application;
    }

    @Override // p000.qs4, p000.os4
    /* JADX INFO: renamed from: a */
    public final hs4 mo7296a(Class cls, vq2 vq2Var) {
        if (this.f10160b != null) {
            return mo7297c(cls);
        }
        Application application = (Application) vq2Var.f14082a.get(f10159d);
        if (application != null) {
            return m7298d(cls, application);
        }
        if (!AbstractC3082z8.class.isAssignableFrom(cls)) {
            return jd1.m6406F(cls);
        }
        C0522cg.m1952l("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // p000.qs4, p000.os4
    /* JADX INFO: renamed from: c */
    public final hs4 mo7297c(Class cls) {
        Application application = this.f10160b;
        if (application != null) {
            return m7298d(cls, application);
        }
        a34.m138k("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final hs4 m7298d(Class cls, Application application) {
        if (!AbstractC3082z8.class.isAssignableFrom(cls)) {
            return jd1.m6406F(cls);
        }
        try {
            hs4 hs4Var = (hs4) cls.getConstructor(Application.class).newInstance(application);
            hs4Var.getClass();
            return hs4Var;
        } catch (IllegalAccessException e) {
            qg1.m9202j("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            qg1.m9202j("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            qg1.m9202j("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            qg1.m9202j("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
