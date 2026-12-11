package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: jo */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2375jo extends jd1 {

    /* JADX INFO: renamed from: A */
    public final lb4 f8583A;

    /* JADX INFO: renamed from: B */
    public final boolean f8584B;

    /* JADX INFO: renamed from: z */
    public final Map f8585z;

    public C2375jo(Map map, boolean z) {
        super(6);
        this.f8583A = new lb4(2, false);
        this.f8585z = map;
        this.f8584B = z;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: G */
    public final Object mo6455G(String str) {
        return this.f8585z.get(str);
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: I */
    public final String mo6456I() {
        return (String) this.f8585z.get(Constants.METHOD);
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: J */
    public final boolean mo6457J() {
        return this.f8584B;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: K */
    public final p63 mo6458K() {
        return this.f8583A;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: O */
    public final boolean mo6460O() {
        return this.f8585z.containsKey("transactionId");
    }

    /* JADX INFO: renamed from: o0 */
    public final void m6553o0(ArrayList arrayList) {
        if (this.f8584B) {
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        lb4 lb4Var = this.f8583A;
        map2.put("code", (String) lb4Var.f9771c);
        map2.put("message", (String) lb4Var.f9772d);
        map2.put("data", lb4Var.f9773e);
        map.put("error", map2);
        arrayList.add(map);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m6554p0(ArrayList arrayList) {
        if (this.f8584B) {
            return;
        }
        HashMap map = new HashMap();
        map.put("result", this.f8583A.f9770b);
        arrayList.add(map);
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m6555q0() {
        Object obj = this.f8583A.f9773e;
        return (obj instanceof Map) && Boolean.TRUE.equals(((Map) obj).get("transactionClosed"));
    }
}
