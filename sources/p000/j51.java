package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j51 implements n70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8185a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8186b;

    public /* synthetic */ j51(Object obj, int i) {
        this.f8185a = i;
        this.f8186b = obj;
    }

    @Override // p000.n70
    public final void accept(Object obj) {
        switch (this.f8185a) {
            case 0:
                k51 k51Var = (k51) obj;
                if (k51Var == null) {
                    k51Var = new k51(-3);
                }
                ((se3) this.f8186b).m9822l(k51Var);
                return;
            default:
                k51 k51Var2 = (k51) obj;
                synchronized (l51.f9682c) {
                    try {
                        w24 w24Var = l51.f9683d;
                        ArrayList arrayList = (ArrayList) w24Var.get((String) this.f8186b);
                        if (arrayList == null) {
                            return;
                        }
                        w24Var.remove((String) this.f8186b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((n70) arrayList.get(i)).accept(k51Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
