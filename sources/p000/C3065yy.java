package p000;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: yy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3065yy {

    /* JADX INFO: renamed from: a */
    public final RectF f20116a = new RectF();

    /* JADX INFO: renamed from: b */
    public final Paint f20117b;

    /* JADX INFO: renamed from: c */
    public final Paint f20118c;

    /* JADX INFO: renamed from: d */
    public final Paint f20119d;

    /* JADX INFO: renamed from: e */
    public float f20120e;

    /* JADX INFO: renamed from: f */
    public float f20121f;

    /* JADX INFO: renamed from: g */
    public float f20122g;

    /* JADX INFO: renamed from: h */
    public float f20123h;

    /* JADX INFO: renamed from: i */
    public int[] f20124i;

    /* JADX INFO: renamed from: j */
    public int f20125j;

    /* JADX INFO: renamed from: k */
    public float f20126k;

    /* JADX INFO: renamed from: l */
    public float f20127l;

    /* JADX INFO: renamed from: m */
    public float f20128m;

    /* JADX INFO: renamed from: n */
    public boolean f20129n;

    /* JADX INFO: renamed from: o */
    public Path f20130o;

    /* JADX INFO: renamed from: p */
    public float f20131p;

    /* JADX INFO: renamed from: q */
    public float f20132q;

    /* JADX INFO: renamed from: r */
    public int f20133r;

    /* JADX INFO: renamed from: s */
    public int f20134s;

    /* JADX INFO: renamed from: t */
    public int f20135t;

    /* JADX INFO: renamed from: u */
    public int f20136u;

    public C3065yy() {
        Paint paint = new Paint();
        this.f20117b = paint;
        Paint paint2 = new Paint();
        this.f20118c = paint2;
        Paint paint3 = new Paint();
        this.f20119d = paint3;
        this.f20120e = 0.0f;
        this.f20121f = 0.0f;
        this.f20122g = 0.0f;
        this.f20123h = 5.0f;
        this.f20131p = 1.0f;
        this.f20135t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m11806a(int i) {
        this.f20125j = i;
        this.f20136u = this.f20124i[i];
    }
}
