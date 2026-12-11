package p000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ls0 {

    /* JADX INFO: renamed from: d */
    public static final C2956wf f10153d = new C2956wf("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* JADX INFO: renamed from: a */
    public final List f10154a;

    /* JADX INFO: renamed from: b */
    public final C3045yf f10155b;

    /* JADX INFO: renamed from: c */
    public final int f10156c;

    public ls0(SocketAddress socketAddress) {
        C3045yf c3045yf = C3045yf.f19635b;
        List listSingletonList = Collections.singletonList(socketAddress);
        jd1.m6443o(!listSingletonList.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listSingletonList));
        this.f10154a = listUnmodifiableList;
        jd1.m6448t(c3045yf, "attrs");
        this.f10155b = c3045yf;
        this.f10156c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls0)) {
            return false;
        }
        ls0 ls0Var = (ls0) obj;
        List list = ls0Var.f10154a;
        List list2 = this.f10154a;
        if (list2.size() != list.size()) {
            return false;
        }
        for (int i = 0; i < list2.size(); i++) {
            if (!((SocketAddress) list2.get(i)).equals(list.get(i))) {
                return false;
            }
        }
        return this.f10155b.equals(ls0Var.f10155b);
    }

    public final int hashCode() {
        return this.f10156c;
    }

    public final String toString() {
        return "[" + this.f10154a + "/" + this.f10155b + "]";
    }
}
