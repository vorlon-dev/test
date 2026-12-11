package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m32 implements qw3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10328a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Iterator f10329b;

    public /* synthetic */ m32(Iterator it, int i) {
        this.f10328a = i;
        this.f10329b = it;
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        int i = this.f10328a;
        return this.f10329b;
    }
}
