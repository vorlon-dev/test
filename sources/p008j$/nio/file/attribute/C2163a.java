package p008j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.AclFileAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2163a implements InterfaceC2181q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AclFileAttributeView f7736a;

    @Override // p008j$.nio.file.attribute.InterfaceC2181q
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void mo5916b(InterfaceC2190z interfaceC2190z) throws IOException {
        this.f7736a.setOwner(C2189y.m5920a(interfaceC2190z));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        AclFileAttributeView aclFileAttributeView = this.f7736a;
        if (obj instanceof C2163a) {
            obj = ((C2163a) obj).f7736a;
        }
        return aclFileAttributeView.equals(obj);
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2181q
    public final /* synthetic */ InterfaceC2190z getOwner() {
        return C2188x.m5919a(this.f7736a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f7736a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7736a.name();
    }
}
