package p000;

import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kt3 {

    /* JADX INFO: renamed from: a */
    public final ot3 f9448a;

    /* JADX INFO: renamed from: b */
    public C3083z9 f9449b;

    public kt3(ot3 ot3Var) {
        this.f9448a = ot3Var;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m6921a(String str) {
        ot3 ot3Var = this.f9448a;
        if (!ot3Var.f12909g) {
            C0522cg.m1953m("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = ot3Var.f12908f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM11781j = bundle.containsKey(str) ? AbstractC3062yw.m11781j(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            ot3Var.f12908f = null;
        }
        return bundleM11781j;
    }

    /* JADX INFO: renamed from: b */
    public final jt3 m6922b() {
        jt3 jt3Var;
        ot3 ot3Var = this.f9448a;
        synchronized (ot3Var.f12905c) {
            Iterator it = ot3Var.f12906d.entrySet().iterator();
            do {
                jt3Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                jt3 jt3Var2 = (jt3) entry.getValue();
                if (nz1.m7903b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    jt3Var = jt3Var2;
                }
            } while (jt3Var == null);
        }
        return jt3Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m6923c(String str, jt3 jt3Var) {
        jt3Var.getClass();
        ot3 ot3Var = this.f9448a;
        synchronized (ot3Var.f12905c) {
            if (ot3Var.f12906d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ot3Var.f12906d.put(str, jt3Var);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6924d() {
        if (!this.f9448a.f12910h) {
            C0522cg.m1953m("Can not perform this action after onSaveInstanceState");
            return;
        }
        C3083z9 c3083z9 = this.f9449b;
        if (c3083z9 == null) {
            c3083z9 = new C3083z9(this);
        }
        this.f9449b = c3083z9;
        try {
            k62.class.getDeclaredConstructor(null);
            C3083z9 c3083z10 = this.f9449b;
            if (c3083z10 != null) {
                ((LinkedHashSet) c3083z10.f20384b).add(k62.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + k62.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
