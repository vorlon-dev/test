package p000;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jk0 {

    /* JADX INFO: renamed from: a */
    public final String f8509a;

    /* JADX INFO: renamed from: b */
    public final kd1 f8510b;

    public jk0(Set set, kd1 kd1Var) {
        this.f8509a = m6525b(set);
        this.f8510b = kd1Var;
    }

    /* JADX INFO: renamed from: b */
    public static String m6525b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C2473ll c2473ll = (C2473ll) it.next();
            sb.append(c2473ll.f10038a);
            sb.append('/');
            sb.append(c2473ll.f10039b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final String m6526a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        kd1 kd1Var = this.f8510b;
        synchronized (((HashSet) kd1Var.f9110b)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) kd1Var.f9110b);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f8509a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) kd1Var.f9110b)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) kd1Var.f9110b);
        }
        sb.append(m6525b(setUnmodifiableSet2));
        return sb.toString();
    }
}
