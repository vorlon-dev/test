package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p000.ix4;
import p000.k04;
import p000.uw1;
import p000.xc2;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements uw1 {

    /* JADX INFO: renamed from: a */
    public static final String f989a = xc2.m11247j("WrkMgrInitializer");

    @Override // p000.uw1
    /* JADX INFO: renamed from: a */
    public final List mo527a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p000.uw1
    /* JADX INFO: renamed from: b */
    public final Object mo528b(Context context) {
        xc2.m11246h().m11249c(f989a, "Initializing WorkManager with default configuration.");
        ix4.m5793c(context, new k04(new xp0(12)));
        return ix4.m5792b(context);
    }
}
