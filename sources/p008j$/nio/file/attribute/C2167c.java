package p008j$.nio.file.attribute;

import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.attribute.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2167c implements BasicFileAttributeView {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2168d f7740a;

    public /* synthetic */ C2167c(InterfaceC2168d interfaceC2168d) {
        this.f7740a = interfaceC2168d;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC2168d interfaceC2168d = this.f7740a;
        if (obj instanceof C2167c) {
            obj = ((C2167c) obj).f7740a;
        }
        return interfaceC2168d.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7740a.hashCode();
    }

    @Override // java.nio.file.attribute.BasicFileAttributeView, java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.f7740a.name();
    }

    @Override // java.nio.file.attribute.BasicFileAttributeView
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C2170f.m5918a(this.f7740a.readAttributes());
    }

    @Override // java.nio.file.attribute.BasicFileAttributeView
    public final /* synthetic */ void setTimes(FileTime fileTime, FileTime fileTime2, FileTime fileTime3) {
        this.f7740a.mo5829a(AbstractC2148g.m5830a(fileTime), AbstractC2148g.m5830a(fileTime2), AbstractC2148g.m5830a(fileTime3));
    }
}
