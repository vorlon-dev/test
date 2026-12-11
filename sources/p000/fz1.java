package p000;

import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fz1 {

    /* JADX INFO: renamed from: a */
    public List f5471a;

    /* JADX INFO: renamed from: b */
    public int f5472b;

    /* JADX INFO: renamed from: c */
    public int f5473c;

    /* JADX INFO: renamed from: a */
    public SocketAddress m3983a() {
        if (m3985c()) {
            return (SocketAddress) ((ls0) this.f5471a.get(this.f5472b)).f10154a.get(this.f5473c);
        }
        C0522cg.m1953m("Index is past the end of the address group list");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m3984b() {
        if (m3985c()) {
            ls0 ls0Var = (ls0) this.f5471a.get(this.f5472b);
            int i = this.f5473c + 1;
            this.f5473c = i;
            if (i >= ls0Var.f10154a.size()) {
                int i2 = this.f5472b + 1;
                this.f5472b = i2;
                this.f5473c = 0;
                if (i2 < this.f5471a.size()) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m3985c() {
        return this.f5472b < this.f5471a.size();
    }

    /* JADX INFO: renamed from: d */
    public void m3986d() {
        this.f5472b = 0;
        this.f5473c = 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m3987e(SocketAddress socketAddress) {
        for (int i = 0; i < this.f5471a.size(); i++) {
            int iIndexOf = ((ls0) this.f5471a.get(i)).f10154a.indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.f5472b = i;
                this.f5473c = iIndexOf;
                return true;
            }
        }
        return false;
    }
}
