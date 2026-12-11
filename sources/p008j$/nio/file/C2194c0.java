package p008j$.nio.file;

import java.nio.file.WatchEvent;

/* JADX INFO: renamed from: j$.nio.file.c0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2194c0 implements InterfaceC2198e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WatchEvent.Kind f7765a;

    public final /* synthetic */ boolean equals(Object obj) {
        WatchEvent.Kind kind = this.f7765a;
        if (obj instanceof C2194c0) {
            obj = ((C2194c0) obj).f7765a;
        }
        return kind.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7765a.hashCode();
    }

    @Override // p008j$.nio.file.InterfaceC2198e0
    public final /* synthetic */ String name() {
        return this.f7765a.name();
    }

    @Override // p008j$.nio.file.InterfaceC2198e0
    public final /* synthetic */ Class type() {
        return this.f7765a.type();
    }
}
