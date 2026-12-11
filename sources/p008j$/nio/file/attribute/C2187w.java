package p008j$.nio.file.attribute;

import java.nio.file.attribute.UserDefinedFileAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.w */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2187w implements InterfaceC2178n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ UserDefinedFileAttributeView f7757a;

    public final /* synthetic */ boolean equals(Object obj) {
        UserDefinedFileAttributeView userDefinedFileAttributeView = this.f7757a;
        if (obj instanceof C2187w) {
            obj = ((C2187w) obj).f7757a;
        }
        return userDefinedFileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7757a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7757a.name();
    }
}
