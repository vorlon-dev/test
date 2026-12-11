package p008j$.nio.file;

import java.nio.file.FileStore;

/* JADX INFO: renamed from: j$.nio.file.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2195d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FileStore f7766a;

    public C2195d(FileStore fileStore) {
        this.f7766a = fileStore;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileStore fileStore = this.f7766a;
        if (obj instanceof C2195d) {
            obj = ((C2195d) obj).f7766a;
        }
        return fileStore.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7766a.hashCode();
    }
}
