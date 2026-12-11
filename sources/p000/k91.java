package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k91 {

    /* JADX INFO: renamed from: a */
    public final Object f9026a;

    /* JADX INFO: renamed from: b */
    public boolean f9027b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f9028c;

    public k91(x40 x40Var, b50 b50Var) {
        x40Var.getClass();
        this.f9026a = new Object();
        this.f9028c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m6701a() {
        synchronized (this.f9026a) {
            try {
                this.f9027b = true;
                Iterator it = this.f9028c.iterator();
                while (it.hasNext()) {
                    ((l91) it.next()).invoke();
                }
                this.f9028c.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
