package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pc4 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final ArrayList f13332a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final AbstractActivityC0470ba f13333b;

    public pc4(AbstractActivityC0470ba abstractActivityC0470ba) {
        this.f13333b = abstractActivityC0470ba;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f13332a.iterator();
    }
}
