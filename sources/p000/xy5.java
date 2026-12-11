package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xy5 {

    /* JADX INFO: renamed from: a */
    public static final C1478ge f19282a = new C1478ge(0);

    /* JADX INFO: renamed from: a */
    public static synchronized void m11429a() {
        C1478ge c1478ge = f19282a;
        Iterator it = ((C1436fe) c1478ge.values()).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            throw null;
        }
        c1478ge.clear();
    }
}
