package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o25 extends y62 {

    /* JADX INFO: renamed from: a */
    public ArrayList f11558a;

    @Override // p000.y62
    public final void onStop() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = this.f11558a;
            this.f11558a = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
