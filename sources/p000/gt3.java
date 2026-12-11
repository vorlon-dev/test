package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gt3 implements jt3 {

    /* JADX INFO: renamed from: a */
    public final kt3 f6127a;

    /* JADX INFO: renamed from: b */
    public boolean f6128b;

    /* JADX INFO: renamed from: c */
    public Bundle f6129c;

    /* JADX INFO: renamed from: d */
    public final bb4 f6130d;

    public gt3(kt3 kt3Var, ts4 ts4Var) {
        kt3Var.getClass();
        this.f6127a = kt3Var;
        this.f6130d = new bb4(new C2465le(ts4Var, 20));
    }

    /* JADX INFO: renamed from: a */
    public final void m4308a() {
        if (this.f6128b) {
            return;
        }
        Bundle bundleM6921a = this.f6127a.m6921a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleM4774e = i15.m4774e((c93[]) Arrays.copyOf(new c93[0], 0));
        Bundle bundle = this.f6129c;
        if (bundle != null) {
            bundleM4774e.putAll(bundle);
        }
        if (bundleM6921a != null) {
            bundleM4774e.putAll(bundleM6921a);
        }
        this.f6129c = bundleM4774e;
        this.f6128b = true;
    }

    @Override // p000.jt3
    public final Bundle saveState() {
        Bundle bundleM4774e = i15.m4774e((c93[]) Arrays.copyOf(new c93[0], 0));
        Bundle bundle = this.f6129c;
        if (bundle != null) {
            bundleM4774e.putAll(bundle);
        }
        for (Map.Entry entry : ((ht3) this.f6130d.getValue()).f6786b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleSaveState = ((u61) ((dt3) entry.getValue()).f3900a.f18169f).saveState();
            if (!bundleSaveState.isEmpty()) {
                str.getClass();
                bundleM4774e.putBundle(str, bundleSaveState);
            }
        }
        this.f6128b = false;
        return bundleM4774e;
    }
}
