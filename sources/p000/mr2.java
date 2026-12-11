package p000;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mr2 {

    /* JADX INFO: renamed from: d */
    public static final Logger f10750d = Logger.getLogger(mr2.class.getName());

    /* JADX INFO: renamed from: e */
    public static mr2 f10751e;

    /* JADX INFO: renamed from: a */
    public String f10752a = "unknown";

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f10753b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    public nr1 f10754c = zm3.f20622v;

    /* JADX INFO: renamed from: a */
    public final synchronized void m7548a() {
        try {
            HashMap map = new HashMap();
            String str = "unknown";
            byte b = -2147483648;
            for (lr2 lr2Var : this.f10753b) {
                lr2Var.getClass();
                if (((lr2) map.get("dns")) == null) {
                    map.put("dns", lr2Var);
                }
                if (b < 5) {
                    str = "dns";
                    b = 5;
                }
            }
            this.f10754c = nr1.m7816b(map);
            this.f10752a = str;
        } catch (Throwable th) {
            throw th;
        }
    }
}
