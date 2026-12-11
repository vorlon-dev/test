package p008j$.nio.file.attribute;

import java.nio.file.attribute.FileAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2177m implements FileAttributeView {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2178n f7749a;

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC2178n interfaceC2178n = this.f7749a;
        if (obj instanceof C2177m) {
            obj = ((C2177m) obj).f7749a;
        }
        return interfaceC2178n.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7749a.hashCode();
    }

    @Override // java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.f7749a.name();
    }
}
