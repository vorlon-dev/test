package p000;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wl3 implements c72 {
    public static final vl3 Companion = new vl3();

    /* JADX INFO: renamed from: a */
    public final pt3 f18440a;

    public wl3(pt3 pt3Var) {
        this.f18440a = pt3Var;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        if (u62Var != u62.ON_CREATE) {
            C0522cg.m1948h("Next event must be ON_CREATE");
            return;
        }
        f72Var.getLifecycle().mo4829b(this);
        pt3 pt3Var = this.f18440a;
        Bundle bundleM6921a = pt3Var.getSavedStateRegistry().m6921a("androidx.savedstate.Restarter");
        if (bundleM6921a == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM6921a.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            C0522cg.m1953m("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, wl3.class.getClassLoader()).asSubclass(it3.class);
                clsAsSubclass.getClass();
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        objNewInstance.getClass();
                        if (!(pt3Var instanceof ts4)) {
                            a73.m207r(pt3Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                            return;
                        }
                        ss4 viewModelStore = ((ts4) pt3Var).getViewModelStore();
                        kt3 savedStateRegistry = pt3Var.getSavedStateRegistry();
                        viewModelStore.getClass();
                        LinkedHashMap linkedHashMap = viewModelStore.f15680a;
                        for (String str2 : new HashSet(linkedHashMap.keySet())) {
                            str2.getClass();
                            hs4 hs4Var = (hs4) linkedHashMap.get(str2);
                            if (hs4Var != null) {
                                im4.m4985d(hs4Var, savedStateRegistry, pt3Var.getLifecycle());
                            }
                        }
                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                            savedStateRegistry.m6924d();
                        }
                    } catch (Exception e) {
                        xh2.m11308n(n32.m7632h("Failed to instantiate ", str), e);
                        return;
                    }
                } catch (NoSuchMethodException e2) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                }
            } catch (ClassNotFoundException e3) {
                xh2.m11308n(n32.m7633i("Class ", str, " wasn't found"), e3);
                return;
            }
        }
    }
}
