package p000;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k04 {

    /* JADX INFO: renamed from: i */
    public static final int[] f8826i = new int[3];

    /* JADX INFO: renamed from: j */
    public static final float[] f8827j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final int[] f8828k = new int[4];

    /* JADX INFO: renamed from: l */
    public static final float[] f8829l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final int f8830a;

    /* JADX INFO: renamed from: b */
    public final int f8831b;

    /* JADX INFO: renamed from: c */
    public final int f8832c;

    /* JADX INFO: renamed from: d */
    public final Object f8833d;

    /* JADX INFO: renamed from: e */
    public final Object f8834e;

    /* JADX INFO: renamed from: f */
    public final Object f8835f;

    /* JADX INFO: renamed from: g */
    public final Object f8836g;

    /* JADX INFO: renamed from: h */
    public final Object f8837h;

    public k04(xp0 xp0Var) {
        this.f8833d = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new j60(false));
        this.f8834e = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new j60(true));
        this.f8835f = new zx4();
        this.f8836g = new sn5(18);
        this.f8837h = new gr3(9, (byte) 0);
        this.f8830a = 4;
        this.f8831b = Integer.MAX_VALUE;
        this.f8832c = 20;
    }

    public k04() {
        this.f8837h = new Path();
        Paint paint = new Paint();
        this.f8836g = paint;
        Paint paint2 = new Paint();
        this.f8833d = paint2;
        this.f8830a = n10.m7611d(-16777216, 68);
        this.f8831b = n10.m7611d(-16777216, 20);
        this.f8832c = n10.m7611d(-16777216, 0);
        paint2.setColor(this.f8830a);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        this.f8834e = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f8835f = new Paint(paint3);
    }
}
