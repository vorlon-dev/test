package p008j$.nio.file.attribute;

import java.nio.file.attribute.FileAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2176l implements InterfaceC2178n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FileAttributeView f7748a;

    public final /* synthetic */ boolean equals(Object obj) {
        FileAttributeView fileAttributeView = this.f7748a;
        if (obj instanceof C2176l) {
            obj = ((C2176l) obj).f7748a;
        }
        return fileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7748a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7748a.name();
    }
}
