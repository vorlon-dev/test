package p000;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class d22 {

    /* JADX INFO: renamed from: a */
    public final String f3392a;

    public d22(String str) {
        str.getClass();
        this.f3392a = str;
    }

    /* JADX INFO: renamed from: c */
    public static CharSequence m2859c(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m2860a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(m2859c(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f3392a);
                    sb.append(m2859c(it.next()));
                }
            }
        } catch (IOException e) {
            C0522cg.m1948h(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m2861b(Collection collection) {
        Iterator it = collection.iterator();
        StringBuilder sb = new StringBuilder();
        m2860a(sb, it);
        return sb.toString();
    }
}
