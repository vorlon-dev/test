package p008j$.nio.file.attribute;

import java.nio.file.attribute.FileAttribute;

/* JADX INFO: renamed from: j$.nio.file.attribute.i */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2173i implements FileAttribute {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FileAttribute f7745a;

    public final /* synthetic */ boolean equals(Object obj) {
        FileAttribute fileAttribute = this.f7745a;
        if (obj instanceof C2173i) {
            obj = ((C2173i) obj).f7745a;
        }
        return fileAttribute.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7745a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.FileAttribute
    public final /* synthetic */ String name() {
        return this.f7745a.name();
    }

    @Override // p008j$.nio.file.attribute.FileAttribute
    public final /* synthetic */ Object value() {
        return this.f7745a.value();
    }
}
