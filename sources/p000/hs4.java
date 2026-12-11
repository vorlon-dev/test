package p000;

import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hs4 {

    /* JADX INFO: renamed from: a */
    public final is4 f6776a = new is4();

    /* JADX INFO: renamed from: a */
    public final void m4550a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        is4 is4Var = this.f6776a;
        if (is4Var != null) {
            if (is4Var.f7518d) {
                is4.m5745a(autoCloseable);
                return;
            }
            synchronized (is4Var.f7515a) {
                autoCloseable2 = (AutoCloseable) is4Var.f7516b.put(str, autoCloseable);
            }
            is4.m5745a(autoCloseable2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4551b() {
        is4 is4Var = this.f6776a;
        if (is4Var != null && !is4Var.f7518d) {
            is4Var.f7518d = true;
            synchronized (is4Var.f7515a) {
                try {
                    Iterator it = is4Var.f7516b.values().iterator();
                    while (it.hasNext()) {
                        is4.m5745a((AutoCloseable) it.next());
                    }
                    Iterator it2 = is4Var.f7517c.iterator();
                    while (it2.hasNext()) {
                        is4.m5745a((AutoCloseable) it2.next());
                    }
                    is4Var.f7517c.clear();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        mo4553d();
    }

    /* JADX INFO: renamed from: c */
    public final AutoCloseable m4552c(String str) {
        AutoCloseable autoCloseable;
        is4 is4Var = this.f6776a;
        if (is4Var == null) {
            return null;
        }
        synchronized (is4Var.f7515a) {
            autoCloseable = (AutoCloseable) is4Var.f7516b.get(str);
        }
        return autoCloseable;
    }

    /* JADX INFO: renamed from: d */
    public void mo4553d() {
    }
}
