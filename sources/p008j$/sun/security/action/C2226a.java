package p008j$.sun.security.action;

import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;
import p008j$.time.zone.C2340h;

/* JADX INFO: renamed from: j$.sun.security.action.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2226a implements PrivilegedAction {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7801a = 0;

    /* JADX INFO: renamed from: b */
    public Object f7802b;

    public C2226a(List list) {
        this.f7802b = list;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f7801a) {
            case 0:
                String property = System.getProperty((String) this.f7802b);
                if (property == null) {
                    return null;
                }
                return property;
            default:
                String property2 = System.getProperty("java.time.zone.DefaultZoneRulesProvider");
                if (property2 != null) {
                    try {
                        C2340h c2340h = (C2340h) C2340h.class.cast(Class.forName(property2, true, C2340h.class.getClassLoader()).newInstance());
                        C2340h.m6212b(c2340h);
                        ((ArrayList) ((List) this.f7802b)).add(c2340h);
                    } catch (Exception e) {
                        throw new Error(e);
                    }
                    break;
                } else {
                    C2340h.m6212b(new C2340h());
                }
                return null;
        }
    }

    public /* synthetic */ C2226a() {
    }
}
