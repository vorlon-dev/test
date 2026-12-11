package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q04 extends v04 {

    /* JADX INFO: renamed from: c */
    public final s04 f13793c;

    public q04(s04 s04Var) {
        this.f13793c = s04Var;
    }

    @Override // p000.v04
    /* JADX INFO: renamed from: a */
    public final void mo8715a(Matrix matrix, k04 k04Var, int i, Canvas canvas) {
        s04 s04Var = this.f13793c;
        float f = s04Var.f15115f;
        float f2 = s04Var.f15116g;
        RectF rectF = new RectF(s04Var.f15111b, s04Var.f15112c, s04Var.f15113d, s04Var.f15114e);
        Paint paint = (Paint) k04Var.f8834e;
        boolean z = f2 < 0.0f;
        Path path = (Path) k04Var.f8837h;
        int[] iArr = k04.f8828k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = k04Var.f8832c;
            iArr[2] = k04Var.f8831b;
            iArr[3] = k04Var.f8830a;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = k04Var.f8830a;
            iArr[2] = k04Var.f8831b;
            iArr[3] = k04Var.f8832c;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = k04.f8829l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, (Paint) k04Var.f8836g);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
