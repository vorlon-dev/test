package p000;

import android.content.ComponentName;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q12 {

    /* JADX INFO: renamed from: a */
    public final ComponentName f13804a;

    /* JADX INFO: renamed from: b */
    public boolean f13805b;

    /* JADX INFO: renamed from: c */
    public int f13806c;

    public q12(ComponentName componentName) {
        this.f13804a = componentName;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo6648a(Intent intent);

    /* JADX INFO: renamed from: b */
    public final void m9025b(int i) {
        if (!this.f13805b) {
            this.f13805b = true;
            this.f13806c = i;
        } else {
            if (this.f13806c == i) {
                return;
            }
            StringBuilder sbM7639o = n32.m7639o(i, "Given job ID ", " is different than previous ");
            sbM7639o.append(this.f13806c);
            throw new IllegalArgumentException(sbM7639o.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo6649c() {
    }

    /* JADX INFO: renamed from: d */
    public void mo6650d() {
    }

    /* JADX INFO: renamed from: e */
    public void mo6651e() {
    }
}
