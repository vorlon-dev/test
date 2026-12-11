package p000;

import io.ktor.network.sockets.CIOReaderKt;
import io.ktor.util.BufferViewJvmKt;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: renamed from: us */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2884us implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zl3 f17152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ReadableByteChannel f17153c;

    public /* synthetic */ C2884us(zl3 zl3Var, ReadableByteChannel readableByteChannel, int i) {
        this.f17151a = i;
        this.f17152b = zl3Var;
        this.f17153c = readableByteChannel;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f17151a;
        ReadableByteChannel readableByteChannel = this.f17153c;
        zl3 zl3Var = this.f17152b;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        switch (i) {
            case 0:
                return BufferViewJvmKt.read$lambda$0(zl3Var, readableByteChannel, byteBuffer);
            default:
                return CIOReaderKt.readFrom$lambda$0(zl3Var, readableByteChannel, byteBuffer);
        }
    }
}
