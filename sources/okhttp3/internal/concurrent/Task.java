package okhttp3.internal.concurrent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Task {

    /* JADX INFO: renamed from: a */
    public final String f12263a;

    /* JADX INFO: renamed from: b */
    public final boolean f12264b;

    /* JADX INFO: renamed from: c */
    public TaskQueue f12265c;

    /* JADX INFO: renamed from: d */
    public long f12266d;

    public Task(String str, boolean z) {
        str.getClass();
        this.f12263a = str;
        this.f12264b = z;
        this.f12266d = -1L;
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo8306a();

    public final String toString() {
        return this.f12263a;
    }
}
