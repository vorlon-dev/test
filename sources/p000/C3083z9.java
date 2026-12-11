package p000;

import android.os.Bundle;
import com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: z9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3083z9 implements jt3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20383a;

    /* JADX INFO: renamed from: b */
    public final Object f20384b;

    public C3083z9(kt3 kt3Var) {
        this.f20383a = 1;
        this.f20384b = new LinkedHashSet();
        kt3Var.m6923c("androidx.savedstate.Restarter", this);
    }

    @Override // p000.jt3
    public final Bundle saveState() {
        int i = this.f20383a;
        Object obj = this.f20384b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((InAppBrowserActivity) obj).getDelegate().getClass();
                return bundle;
            default:
                Bundle bundleM4774e = i15.m4774e((c93[]) Arrays.copyOf(new c93[0], 0));
                List listM4386b1 = h10.m4386b1((LinkedHashSet) obj);
                bundleM4774e.putStringArrayList("classes_to_restore", listM4386b1 instanceof ArrayList ? (ArrayList) listM4386b1 : new ArrayList<>(listM4386b1));
                return bundleM4774e;
        }
    }

    public C3083z9(InAppBrowserActivity inAppBrowserActivity) {
        this.f20383a = 0;
        this.f20384b = inAppBrowserActivity;
    }
}
