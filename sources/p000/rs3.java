package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class rs3 implements Iterable {

    /* JADX INFO: renamed from: a */
    public os3 f14988a;

    /* JADX INFO: renamed from: b */
    public os3 f14989b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f14990c = new WeakHashMap();

    /* JADX INFO: renamed from: d */
    public int f14991d = 0;

    /* JADX INFO: renamed from: a */
    public os3 mo9008a(Object obj) {
        os3 os3Var = this.f14988a;
        while (os3Var != null && !os3Var.f12890a.equals(obj)) {
            os3Var = os3Var.f12892c;
        }
        return os3Var;
    }

    /* JADX INFO: renamed from: b */
    public Object mo9009b(Object obj) {
        os3 os3VarMo9008a = mo9008a(obj);
        if (os3VarMo9008a == null) {
            return null;
        }
        this.f14991d--;
        WeakHashMap weakHashMap = this.f14990c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((qs3) it.next()).mo7825a(os3VarMo9008a);
            }
        }
        os3 os3Var = os3VarMo9008a.f12893d;
        os3 os3Var2 = os3VarMo9008a.f12892c;
        if (os3Var != null) {
            os3Var.f12892c = os3Var2;
        } else {
            this.f14988a = os3Var2;
        }
        os3 os3Var3 = os3VarMo9008a.f12892c;
        if (os3Var3 != null) {
            os3Var3.f12893d = os3Var;
        } else {
            this.f14989b = os3Var;
        }
        os3VarMo9008a.f12892c = null;
        os3VarMo9008a.f12893d = null;
        return os3VarMo9008a.f12891b;
    }

    public final boolean equals(Object obj) {
        ns3 ns3Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rs3)) {
            return false;
        }
        rs3 rs3Var = (rs3) obj;
        if (this.f14991d != rs3Var.f14991d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = rs3Var.iterator();
        while (true) {
            ns3Var = (ns3) it;
            if (!ns3Var.hasNext()) {
                break;
            }
            ns3 ns3Var2 = (ns3) it2;
            if (!ns3Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) ns3Var.next();
            Object next = ns3Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (ns3Var.hasNext() || ((ns3) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            ns3 ns3Var = (ns3) it;
            if (!ns3Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) ns3Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ns3 ns3Var = new ns3(this.f14988a, this.f14989b, 0);
        this.f14990c.put(ns3Var, Boolean.FALSE);
        return ns3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ns3 ns3Var = (ns3) it;
            if (!ns3Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ns3Var.next()).toString());
            if (ns3Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
