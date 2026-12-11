package p000;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x65 extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ u96 f18751a;

    public x65(u96 u96Var) {
        this.f18751a = u96Var;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        u96 u96Var = this.f18751a;
        try {
            wg6 wg6Var = wg6.f18311c;
            Mac mac = (Mac) wg6Var.f18315a.zza((String) u96Var.f16850d);
            mac.init((SecretKeySpec) u96Var.f16851e);
            return mac;
        } catch (GeneralSecurityException e) {
            a34.m140m(e);
            return null;
        }
    }
}
