package p008j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.FileOwnerAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2179o implements InterfaceC2181q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FileOwnerAttributeView f7750a;

    @Override // p008j$.nio.file.attribute.InterfaceC2181q
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void mo5916b(InterfaceC2190z interfaceC2190z) throws IOException {
        this.f7750a.setOwner(C2189y.m5920a(interfaceC2190z));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileOwnerAttributeView fileOwnerAttributeView = this.f7750a;
        if (obj instanceof C2179o) {
            obj = ((C2179o) obj).f7750a;
        }
        return fileOwnerAttributeView.equals(obj);
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2181q
    public final /* synthetic */ InterfaceC2190z getOwner() {
        return C2188x.m5919a(this.f7750a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f7750a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7750a.name();
    }
}
