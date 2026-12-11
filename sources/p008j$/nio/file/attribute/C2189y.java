package p008j$.nio.file.attribute;

import java.nio.file.attribute.UserPrincipal;
import javax.security.auth.Subject;

/* JADX INFO: renamed from: j$.nio.file.attribute.y */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2189y implements UserPrincipal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2190z f7759a;

    public /* synthetic */ C2189y(InterfaceC2190z interfaceC2190z) {
        this.f7759a = interfaceC2190z;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ UserPrincipal m5920a(InterfaceC2190z interfaceC2190z) {
        if (interfaceC2190z == null) {
            return null;
        }
        if (interfaceC2190z instanceof C2188x) {
            return ((C2188x) interfaceC2190z).f7758a;
        }
        return interfaceC2190z instanceof C2183s ? ((C2183s) interfaceC2190z).f7753a : new C2189y(interfaceC2190z);
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC2190z interfaceC2190z = this.f7759a;
        if (obj instanceof C2189y) {
            obj = ((C2189y) obj).f7759a;
        }
        return interfaceC2190z.equals(obj);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String getName() {
        return this.f7759a.getName();
    }

    @Override // java.security.Principal
    public final /* synthetic */ int hashCode() {
        return this.f7759a.hashCode();
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean implies(Subject subject) {
        return this.f7759a.implies(subject);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String toString() {
        return this.f7759a.toString();
    }
}
