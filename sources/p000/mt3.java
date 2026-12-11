package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mt3 {
    public static final lt3 Companion = new lt3();

    /* JADX INFO: renamed from: a */
    public final ot3 f10794a;

    /* JADX INFO: renamed from: b */
    public final kt3 f10795b;

    public mt3(ot3 ot3Var) {
        this.f10794a = ot3Var;
        this.f10795b = new kt3(ot3Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m7559a(Bundle bundle) {
        ot3 ot3Var = this.f10794a;
        pt3 pt3Var = ot3Var.f12903a;
        if (!ot3Var.f12907e) {
            ot3Var.m8650a();
        }
        if (((i72) pt3Var.getLifecycle()).f7024d.compareTo(v62.f17492d) >= 0) {
            a73.m207r(((i72) pt3Var.getLifecycle()).f7024d, "performRestore cannot be called when owner is ");
            return;
        }
        if (ot3Var.f12909g) {
            C0522cg.m1953m("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleM11781j = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleM11781j = AbstractC3062yw.m11781j(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        ot3Var.f12908f = bundleM11781j;
        ot3Var.f12909g = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m7560b(Bundle bundle) {
        ot3 ot3Var = this.f10794a;
        Bundle bundleM4774e = i15.m4774e((c93[]) Arrays.copyOf(new c93[0], 0));
        Bundle bundle2 = ot3Var.f12908f;
        if (bundle2 != null) {
            bundleM4774e.putAll(bundle2);
        }
        synchronized (ot3Var.f12905c) {
            try {
                for (Map.Entry entry : ot3Var.f12906d.entrySet()) {
                    String str = (String) entry.getKey();
                    Bundle bundleSaveState = ((jt3) entry.getValue()).saveState();
                    str.getClass();
                    bundleM4774e.putBundle(str, bundleSaveState);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bundleM4774e.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM4774e);
    }
}
