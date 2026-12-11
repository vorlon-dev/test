package p000;

import java.util.List;

/* JADX INFO: renamed from: vk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2922vk extends sc0 {

    /* JADX INFO: renamed from: a */
    public final List f17731a;

    public C2922vk(List list) {
        this.f17731a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sc0)) {
            return false;
        }
        return this.f17731a.equals(((C2922vk) ((sc0) obj)).f17731a);
    }

    public final int hashCode() {
        return this.f17731a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f17731a + "}";
    }
}
