package p008j$.nio.file;

import java.nio.file.WatchEvent;

/* JADX INFO: renamed from: j$.nio.file.d0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2196d0 implements WatchEvent.Kind {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2198e0 f7767a;

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC2198e0 interfaceC2198e0 = this.f7767a;
        if (obj instanceof C2196d0) {
            obj = ((C2196d0) obj).f7767a;
        }
        return interfaceC2198e0.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7767a.hashCode();
    }

    @Override // java.nio.file.WatchEvent.Kind
    public final /* synthetic */ String name() {
        return this.f7767a.name();
    }

    @Override // java.nio.file.WatchEvent.Kind
    public final /* synthetic */ Class type() {
        return this.f7767a.type();
    }
}
