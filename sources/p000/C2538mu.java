package p000;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: mu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2538mu {

    /* JADX INFO: renamed from: b */
    public static final String f10796b = u30.m10257P(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* JADX INFO: renamed from: c */
    public static final AtomicLong f10797c = new AtomicLong(0);

    /* JADX INFO: renamed from: a */
    public final String f10798a;

    public C2538mu() {
        long time = new Date().getTime();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) (time / 1000));
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        byte[] bArrArray = byteBufferAllocate.array();
        byte b = bArrArray[0];
        byte b2 = bArrArray[1];
        byte b3 = bArrArray[2];
        byte b4 = bArrArray[3];
        byte[] bArrM7568a = m7568a(time % 1000);
        byte b5 = bArrM7568a[0];
        byte b6 = bArrM7568a[1];
        byte[] bArrM7568a2 = m7568a(f10797c.incrementAndGet());
        byte b7 = bArrM7568a2[0];
        byte b8 = bArrM7568a2[1];
        byte[] bArrM7568a3 = m7568a(Integer.valueOf(Process.myPid()).shortValue());
        String strM10246D = u30.m10246D(new byte[]{b, b2, b3, b4, b5, b6, b7, b8, bArrM7568a3[0], bArrM7568a3[1]});
        Locale locale = Locale.US;
        this.f10798a = String.format(locale, "%s%s%s%s", strM10246D.substring(0, 12), strM10246D.substring(12, 16), strM10246D.subSequence(16, 20), f10796b.substring(0, 12)).toUpperCase(locale);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m7568a(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public final String toString() {
        return this.f10798a;
    }
}
