package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u71 extends hs4 {

    /* JADX INFO: renamed from: h */
    public static final t71 f16801h = new t71(0);

    /* JADX INFO: renamed from: e */
    public final boolean f16805e;

    /* JADX INFO: renamed from: b */
    public final HashMap f16802b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f16803c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f16804d = new HashMap();

    /* JADX INFO: renamed from: f */
    public boolean f16806f = false;

    /* JADX INFO: renamed from: g */
    public boolean f16807g = false;

    public u71(boolean z) {
        this.f16805e = z;
    }

    @Override // p000.hs4
    /* JADX INFO: renamed from: d */
    public final void mo4553d() {
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f16806f = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m10324e(t61 t61Var) {
        if (this.f16807g) {
            if (q71.m9101J(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = t61Var.mWho;
        HashMap map = this.f16802b;
        if (map.containsKey(str)) {
            return;
        }
        map.put(t61Var.mWho, t61Var);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + t61Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u71.class == obj.getClass()) {
            u71 u71Var = (u71) obj;
            if (this.f16802b.equals(u71Var.f16802b) && this.f16803c.equals(u71Var.f16803c) && this.f16804d.equals(u71Var.f16804d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m10325f(t61 t61Var, boolean z) {
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + t61Var);
        }
        m10327h(t61Var.mWho, z);
    }

    /* JADX INFO: renamed from: g */
    public final void m10326g(String str, boolean z) {
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m10327h(str, z);
    }

    /* JADX INFO: renamed from: h */
    public final void m10327h(String str, boolean z) {
        HashMap map = this.f16803c;
        u71 u71Var = (u71) map.get(str);
        if (u71Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(u71Var.f16803c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    u71Var.m10326g((String) it.next(), true);
                }
            }
            u71Var.mo4553d();
            map.remove(str);
        }
        HashMap map2 = this.f16804d;
        ss4 ss4Var = (ss4) map2.get(str);
        if (ss4Var != null) {
            ss4Var.m9907a();
            map2.remove(str);
        }
    }

    public final int hashCode() {
        return this.f16804d.hashCode() + ((this.f16803c.hashCode() + (this.f16802b.hashCode() * 31)) * 31);
    }

    /* JADX INFO: renamed from: i */
    public final void m10328i(t61 t61Var) {
        if (this.f16807g) {
            if (q71.m9101J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f16802b.remove(t61Var.mWho) == null || !q71.m9101J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + t61Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f16802b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f16803c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f16804d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
