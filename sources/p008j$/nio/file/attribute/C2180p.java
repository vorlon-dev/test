package p008j$.nio.file.attribute;

import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.UserPrincipal;

/* JADX INFO: renamed from: j$.nio.file.attribute.p */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2180p implements FileOwnerAttributeView {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2181q f7751a;

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC2181q interfaceC2181q = this.f7751a;
        if (obj instanceof C2180p) {
            obj = ((C2180p) obj).f7751a;
        }
        return interfaceC2181q.equals(obj);
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView
    public final /* synthetic */ UserPrincipal getOwner() {
        return C2189y.m5920a(this.f7751a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f7751a.hashCode();
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView, java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.f7751a.name();
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView
    public final /* synthetic */ void setOwner(UserPrincipal userPrincipal) {
        this.f7751a.mo5916b(C2188x.m5919a(userPrincipal));
    }
}
