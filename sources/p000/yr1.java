package p000;

import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentKey;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yr1 implements Iterable {
    /* JADX INFO: renamed from: a */
    public abstract boolean mo6527a(Object obj);

    /* JADX INFO: renamed from: b */
    public abstract Object mo6528b(DocumentKey documentKey);

    /* JADX INFO: renamed from: c */
    public abstract Comparator mo6529c();

    /* JADX INFO: renamed from: d */
    public abstract Object mo6530d();

    /* JADX INFO: renamed from: e */
    public abstract Object mo6531e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr1)) {
            return false;
        }
        yr1 yr1Var = (yr1) obj;
        if (!mo6529c().equals(yr1Var.mo6529c()) || size() != yr1Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = yr1Var.iterator();
        while (it.hasNext()) {
            if (!((Map.Entry) it.next()).equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo6532f(Document document);

    /* JADX INFO: renamed from: g */
    public abstract int mo6533g(Document document);

    /* JADX INFO: renamed from: h */
    public abstract yr1 mo6534h(Object obj, Object obj2);

    public final int hashCode() {
        int iHashCode = mo6529c().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public abstract Iterator mo6535i(Object obj);

    public abstract boolean isEmpty();

    /* JADX INFO: renamed from: j */
    public abstract yr1 mo6536j(Object obj);

    public abstract int size();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        Iterator it = iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append("(");
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(")");
        }
        sb.append("};");
        return sb.toString();
    }
}
