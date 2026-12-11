package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ol3 implements so1 {

    /* JADX INFO: renamed from: a */
    public final mq1 f12765a;

    /* JADX INFO: renamed from: b */
    public final xg3 f12766b;

    /* JADX INFO: renamed from: c */
    public final c94 f12767c;

    /* JADX INFO: renamed from: d */
    public final g60 f12768d;

    public ol3(mq1 mq1Var, xg3 xg3Var, c94 c94Var, g60 g60Var) {
        mq1Var.getClass();
        xg3Var.getClass();
        c94Var.getClass();
        g60Var.getClass();
        this.f12765a = mq1Var;
        this.f12766b = xg3Var;
        this.f12767c = c94Var;
        this.f12768d = g60Var;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m8545a(String str, String str2) {
        Object next;
        str.getClass();
        str2.getClass();
        lq1 lq1Var = new lq1();
        lq1Var.m3698r(this.f12765a.m10556a(), null);
        new wg3().m3698r(this.f12766b.m10556a(), null);
        ArrayList arrayList = new ArrayList();
        c94 c94Var = this.f12767c;
        for (b94 b94Var : c94Var.m7277i()) {
            b94 b94Var2 = new b94();
            b94Var2.m3698r(b94Var, null);
            arrayList.add(b94Var2);
        }
        if (!nz1.m7903b(lq1Var.getOnesignalId(), str2)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new be2(str, str2, lq1Var.getExternalId(), null, null, 24, null));
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!nz1.m7903b(((b94) next).getId(), ((e60) this.f12768d.m10556a()).getPushSubscriptionId()));
        b94 b94Var3 = (b94) next;
        if (b94Var3 != null) {
            String externalId = lq1Var.getExternalId();
            b94 b94Var4 = (b94) c94Var.m7276f(b94Var3.getId());
            if (b94Var4 != null) {
                fm2.m3686w(b94Var4, "remoteDisabledReason", 0, "HYDRATE", 8);
            }
            fm2.m3686w(b94Var3, "remoteDisabledReason", 0, null, 12);
            d94.Companion.getClass();
            c93 c93VarM2932a = d94.C1306a.m2932a(b94Var3);
            arrayList2.add(new ld0(str, str2, externalId, b94Var3.getId(), b94Var3.getType(), ((Boolean) c93VarM2932a.f2126a).booleanValue(), b94Var3.getAddress(), (o94) c93VarM2932a.f2127b));
        }
        arrayList2.add(new im3(str, str2, lq1Var.getExternalId()));
        return arrayList2;
    }
}
