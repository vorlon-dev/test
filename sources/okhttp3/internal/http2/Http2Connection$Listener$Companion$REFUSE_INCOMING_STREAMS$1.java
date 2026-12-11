package okhttp3.internal.http2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 extends Http2Connection.Listener {
    @Override // okhttp3.internal.http2.Http2Connection.Listener
    /* JADX INFO: renamed from: c */
    public final void mo8389c(Http2Stream http2Stream) {
        http2Stream.m8463c(ErrorCode.REFUSED_STREAM, null);
    }
}
