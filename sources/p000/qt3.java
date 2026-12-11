package p000;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qt3 implements os4 {

    /* JADX INFO: renamed from: a */
    public final Application f14381a;

    /* JADX INFO: renamed from: b */
    public final ls4 f14382b;

    /* JADX INFO: renamed from: c */
    public final Bundle f14383c;

    /* JADX INFO: renamed from: d */
    public final w62 f14384d;

    /* JADX INFO: renamed from: e */
    public final kt3 f14385e;

    public qt3(Application application, pt3 pt3Var, Bundle bundle) {
        ls4 ls4Var;
        this.f14385e = pt3Var.getSavedStateRegistry();
        this.f14384d = pt3Var.getLifecycle();
        this.f14383c = bundle;
        this.f14381a = application;
        if (application != null) {
            ls4.Companion.getClass();
            if (ls4.f10158c == null) {
                ls4.f10158c = new ls4(application);
            }
            ls4Var = ls4.f10158c;
            ls4Var.getClass();
        } else {
            ls4Var = new ls4(null);
        }
        this.f14382b = ls4Var;
    }

    @Override // p000.os4
    /* JADX INFO: renamed from: a */
    public final hs4 mo7296a(Class cls, vq2 vq2Var) {
        LinkedHashMap linkedHashMap = vq2Var.f14082a;
        String str = (String) linkedHashMap.get(rs4.f14992a);
        if (str == null) {
            C0522cg.m1953m("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(gk5.f5978d) == null || linkedHashMap.get(gk5.f5979e) == null) {
            if (this.f14384d != null) {
                return m9401d(cls, str);
            }
            C0522cg.m1953m("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(ls4.f10159d);
        boolean zIsAssignableFrom = AbstractC3082z8.class.isAssignableFrom(cls);
        Constructor constructorM9653a = (!zIsAssignableFrom || application == null) ? rt3.m9653a(cls, rt3.f15007b) : rt3.m9653a(cls, rt3.f15006a);
        if (constructorM9653a == null) {
            return this.f14382b.mo7296a(cls, vq2Var);
        }
        return (!zIsAssignableFrom || application == null) ? rt3.m9654b(cls, constructorM9653a, gk5.m4209g(vq2Var)) : rt3.m9654b(cls, constructorM9653a, application, gk5.m4209g(vq2Var));
    }

    @Override // p000.os4
    /* JADX INFO: renamed from: b */
    public final hs4 mo3883b(C1337dz c1337dz, vq2 vq2Var) {
        return mo7296a(lh0.m7202A(c1337dz), vq2Var);
    }

    @Override // p000.os4
    /* JADX INFO: renamed from: c */
    public final hs4 mo7297c(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m9401d(cls, canonicalName);
        }
        C0522cg.m1952l("Local and anonymous classes can not be ViewModels");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final hs4 m9401d(Class cls, String str) {
        w62 w62Var = this.f14384d;
        if (w62Var == null) {
            a34.m138k("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = AbstractC3082z8.class.isAssignableFrom(cls);
        Application application = this.f14381a;
        Constructor constructorM9653a = (!zIsAssignableFrom || application == null) ? rt3.m9653a(cls, rt3.f15007b) : rt3.m9653a(cls, rt3.f15006a);
        if (constructorM9653a == null) {
            if (application != null) {
                return this.f14382b.mo7297c(cls);
            }
            qs4.Companion.getClass();
            if (qs4.f14375a == null) {
                qs4.f14375a = new qs4();
            }
            qs4.f14375a.getClass();
            return jd1.m6406F(cls);
        }
        kt3 kt3Var = this.f14385e;
        kt3Var.getClass();
        Bundle bundleM6921a = kt3Var.m6921a(str);
        dt3.Companion.getClass();
        dt3 dt3VarM2789a = ct3.m2789a(bundleM6921a, this.f14383c);
        et3 et3Var = new et3(str, dt3VarM2789a);
        et3Var.m3447S(w62Var, kt3Var);
        v62 v62Var = ((i72) w62Var).f7024d;
        if (v62Var == v62.f17490b || v62Var.compareTo(v62.f17492d) >= 0) {
            kt3Var.m6924d();
        } else {
            w62Var.mo4828a(new fj0(w62Var, kt3Var));
        }
        hs4 hs4VarM9654b = (!zIsAssignableFrom || application == null) ? rt3.m9654b(cls, constructorM9653a, dt3VarM2789a) : rt3.m9654b(cls, constructorM9653a, application, dt3VarM2789a);
        hs4VarM9654b.m4550a("androidx.lifecycle.savedstate.vm.tag", et3Var);
        return hs4VarM9654b;
    }
}
