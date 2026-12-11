package p000;

import android.content.ContentValues;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public String f18620a;

    /* JADX INFO: renamed from: b */
    public boolean f18621b;

    /* JADX INFO: renamed from: c */
    public int f18622c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18623d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f18624e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f18625f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ yy2 f18626v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ int f18627w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz2(String str, boolean z, boolean z2, yy2 yy2Var, int i, Continuation<? super wz2> continuation) {
        super(2, continuation);
        this.f18623d = str;
        this.f18624e = z;
        this.f18625f = z2;
        this.f18626v = yy2Var;
        this.f18627w = i;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new wz2(this.f18623d, this.f18624e, this.f18625f, this.f18626v, this.f18627w, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((wz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        String strM1374m;
        boolean z;
        String str;
        ContentValues contentValues;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f18622c;
        String[] strArr = null;
        boolean z2 = this.f18624e;
        yy2 yy2Var = this.f18626v;
        String str2 = this.f18623d;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            if (str2 != null) {
                boolean zEquals = str2.equals("os_group_undefined");
                if (zEquals) {
                    strM1374m = "group_id IS NULL";
                } else {
                    strArr = new String[]{str2};
                    strM1374m = "group_id = ?";
                }
                if (!z2 && !this.f18625f) {
                    this.f18620a = strM1374m;
                    this.f18621b = zEquals;
                    this.f18622c = 1;
                    Object objM11809c = yy2Var.m11809c(str2, false, this);
                    if (objM11809c == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z = zEquals;
                    obj = objM11809c;
                    str = strM1374m;
                }
            } else {
                strM1374m = "android_notification_id = " + this.f18627w;
            }
            contentValues = new ContentValues();
            if (z2) {
                contentValues.put("dismissed", new Integer(1));
            } else {
                contentValues.put("opened", new Integer(1));
            }
            ((ch0) yy2Var.f20151c).m1955a().m2846S("notification", contentValues, strM1374m, strArr);
            ((C1536hn) yy2Var.f20153e).m4530b();
            return Unit.INSTANCE;
        }
        if (i != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = this.f18621b;
        str = this.f18620a;
        AbstractC2425a.m6890b(obj);
        String strValueOf = String.valueOf(obj);
        strM1374m = ba0.m1374m(str, " AND android_notification_id = ?");
        strArr = z ? new String[]{strValueOf} : new String[]{str2, strValueOf};
        contentValues = new ContentValues();
        if (z2) {
            contentValues.put("dismissed", new Integer(1));
        } else {
            contentValues.put("opened", new Integer(1));
        }
        ((ch0) yy2Var.f20151c).m1955a().m2846S("notification", contentValues, strM1374m, strArr);
        ((C1536hn) yy2Var.f20153e).m4530b();
        return Unit.INSTANCE;
    }
}
