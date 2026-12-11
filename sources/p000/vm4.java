package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vm4 extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    public final um4 f17767b;

    /* JADX INFO: renamed from: e */
    public TextPaint f17770e;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt f17766a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    public short f17768c = -1;

    /* JADX INFO: renamed from: d */
    public float f17769d = 1.0f;

    public vm4(um4 um4Var) {
        t93.m9972g(um4Var, "rasterizer cannot be null");
        this.f17767b = um4Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f17770e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f17770e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.f17768c, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        qq0.m9316a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        um4 um4Var = this.f17767b;
        lb4 lb4Var = um4Var.f17084b;
        Typeface typeface = (Typeface) lb4Var.f9773e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) lb4Var.f9771c, um4Var.f17083a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f17766a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        um4 um4Var = this.f17767b;
        il2 il2VarM10400b = um4Var.m10400b();
        int iM9836a = il2VarM10400b.m9836a(14);
        this.f17769d = fAbs / (iM9836a != 0 ? ((ByteBuffer) il2VarM10400b.f15436d).getShort(iM9836a + il2VarM10400b.f15433a) : (short) 0);
        il2 il2VarM10400b2 = um4Var.m10400b();
        int iM9836a2 = il2VarM10400b2.m9836a(14);
        if (iM9836a2 != 0) {
            ((ByteBuffer) il2VarM10400b2.f15436d).getShort(iM9836a2 + il2VarM10400b2.f15433a);
        }
        il2 il2VarM10400b3 = um4Var.m10400b();
        int iM9836a3 = il2VarM10400b3.m9836a(12);
        short s = (short) ((iM9836a3 != 0 ? ((ByteBuffer) il2VarM10400b3.f15436d).getShort(iM9836a3 + il2VarM10400b3.f15433a) : (short) 0) * this.f17769d);
        this.f17768c = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
