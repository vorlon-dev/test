package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum i64 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);


    /* JADX INFO: renamed from: a */
    public final int f7010a;

    /* JADX INFO: renamed from: b */
    public final byte[] f7011b;

    i64(int i) {
        this.f7010a = i;
        this.f7011b = Integer.toString(i).getBytes(AbstractC2582ny.f11451a);
    }

    /* JADX INFO: renamed from: a */
    public final j64 m4823a() {
        return (j64) j64.f8216d.get(this.f7010a);
    }
}
