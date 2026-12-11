package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fh2 extends AbstractC2774s1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map.Entry f5053a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hh2 f5054b;

    public fh2(Map.Entry entry, hh2 hh2Var) {
        this.f5053a = entry;
        this.f5054b = hh2Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f5053a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.f5053a;
        return this.f5054b.mo3407e(entry.getKey(), entry.getValue());
    }
}
