package p000;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import androidx.media3.common.C0104C;
import androidx.webkit.internal.AssetHelper;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eg0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4305a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f4306b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4307c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg0(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.f4305a = i;
        this.f4306b = obj;
        this.f4307c = obj2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f4305a;
        Object obj2 = this.f4307c;
        switch (i) {
            case 0:
                eg0 eg0Var = new eg0((b64) obj2, continuation, 0);
                eg0Var.f4306b = obj;
                return eg0Var;
            case 1:
                return new eg0((uy0) this.f4306b, (Uri) obj2, continuation, 1);
            case 2:
                eg0 eg0Var2 = new eg0((C2465le) obj2, continuation, 2);
                eg0Var2.f4306b = obj;
                return eg0Var2;
            case 3:
                eg0 eg0Var3 = new eg0((n91) obj2, continuation, 3);
                eg0Var3.f4306b = obj;
                return eg0Var3;
            case 4:
                eg0 eg0Var4 = new eg0((z62) obj2, continuation, 4);
                eg0Var4.f4306b = obj;
                return eg0Var4;
            case 5:
                return new eg0((kz0) this.f4306b, (Map) obj2, continuation, 5);
            default:
                eg0 eg0Var5 = new eg0((Set) obj2, continuation, 6);
                eg0Var5.f4306b = obj;
                return eg0Var5;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4305a) {
            case 0:
                return ((eg0) create((b64) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((eg0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((eg0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((eg0) create((xq2) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((eg0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((eg0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((eg0) create((xq2) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList<? extends Parcelable> arrayList3;
        String strConcat;
        boolean zM10604R0;
        int i2 = this.f4305a;
        int i3 = 2;
        Intent intentCreateChooser = null;
        boolean z = true;
        Object obj2 = this.f4307c;
        switch (i2) {
            case 0:
                boolean z2 = false;
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                b64 b64Var = (b64) this.f4306b;
                if ((b64Var instanceof if0) && ((if0) b64Var).f1357a <= ((if0) ((b64) obj2)).f1357a) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 1:
                uy0 uy0Var = (uy0) this.f4306b;
                Activity activity = uy0Var.f17348a;
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                try {
                    Uri uri = (Uri) obj2;
                    byte[] bArr = uy0Var.f17355w;
                    if (bArr != null) {
                        OutputStream outputStreamOpenOutputStream = activity.getContentResolver().openOutputStream(uri);
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.write(bArr);
                                outputStreamOpenOutputStream.flush();
                                Unit unit = Unit.INSTANCE;
                                outputStreamOpenOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC3062yw.m11776e(outputStreamOpenOutputStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            gu0.m4318i("Document provider did not return a writable output stream.");
                        }
                    } else {
                        gu0.m4318i("No file bytes were provided to the save operation.");
                    }
                    new Handler(Looper.getMainLooper()).post(new tu0(i3, uy0Var, qz0.m9428h(activity, uri, uy0Var.f17356x, uy0Var.f17357y)));
                } catch (Exception e) {
                    Log.e("FilePickerDelegate", "Error while saving file", e);
                    new Handler(Looper.getMainLooper()).post(new tu0(3, uy0Var, e));
                }
                return Unit.INSTANCE;
            case 2:
                qa0 qa0Var = (qa0) this.f4306b;
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                fa0 coroutineContext = qa0Var.getCoroutineContext();
                C2465le c2465le = (C2465le) obj2;
                try {
                    fd4 fd4Var = new fd4();
                    fd4Var.f4960f = g36.m4025k(g36.m4022h(coroutineContext), true, fd4Var);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fd4.f4958v;
                    try {
                        do {
                            i = atomicIntegerFieldUpdater.get(fd4Var);
                            if (i != 0) {
                                if (i != 2 && i != 3) {
                                    fd4.m3599l(i);
                                    throw null;
                                }
                            }
                            return c2465le.invoke();
                        } while (!atomicIntegerFieldUpdater.compareAndSet(fd4Var, i, 0));
                        return c2465le.invoke();
                    } finally {
                        fd4Var.m3600k();
                    }
                } catch (InterruptedException e2) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e2);
                }
            case 3:
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                ((n91) obj2).invoke((xq2) this.f4306b);
                return Unit.INSTANCE;
            case 4:
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                qa0 qa0Var2 = (qa0) this.f4306b;
                z62 z62Var = (z62) obj2;
                w62 w62Var = z62Var.f20364a;
                if (((i72) w62Var).f7024d.compareTo(v62.f17490b) >= 0) {
                    w62Var.mo4828a(z62Var);
                } else {
                    g36.m4017c(qa0Var2.getCoroutineContext());
                }
                return Unit.INSTANCE;
            case 5:
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                kz0 kz0Var = (kz0) this.f4306b;
                Map map = (Map) obj2;
                Context context = (Context) kz0Var.f9544a;
                File fileM7011e = kz0Var.m7011e();
                File[] fileArrListFiles = fileM7011e.listFiles();
                if (fileM7011e.exists() && fileArrListFiles != null && fileArrListFiles.length != 0) {
                    for (File file : fileArrListFiles) {
                        file.delete();
                    }
                    fileM7011e.delete();
                }
                String str = (String) map.get("text");
                String str2 = (String) map.get("uri");
                String str3 = (String) map.get("subject");
                String str4 = (String) map.get(LinkHeader.Parameters.Title);
                List list = (List) map.get("paths");
                if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (obj3 instanceof String) {
                            arrayList.add(obj3);
                        }
                    }
                } else {
                    arrayList = null;
                }
                List list2 = (List) map.get("mimeTypes");
                if (list2 != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj4 : list2) {
                        if (obj4 instanceof String) {
                            arrayList2.add(obj4);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList != null) {
                    arrayList3 = new ArrayList<>(arrayList.size());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        File file2 = new File((String) it.next());
                        try {
                            String canonicalPath = file2.getCanonicalPath();
                            canonicalPath.getClass();
                            String canonicalPath2 = kz0Var.m7011e().getCanonicalPath();
                            canonicalPath2.getClass();
                            zM10604R0 = v74.m10604R0(canonicalPath, canonicalPath2, false);
                        } catch (IOException unused) {
                            zM10604R0 = false;
                        }
                        if (zM10604R0) {
                            gu0.m4318i(n32.m7633i("Shared file can not be located in '", kz0Var.m7011e().getCanonicalPath(), "'"));
                            return intentCreateChooser;
                        }
                        File fileM7011e2 = kz0Var.m7011e();
                        if (!fileM7011e2.exists()) {
                            fileM7011e2.mkdirs();
                        }
                        File file3 = new File(fileM7011e2, file2.getName());
                        if (!file2.exists()) {
                            throw new gy0(file2, null, "The source file doesn't exist.");
                        }
                        if (file3.exists() && !file3.delete()) {
                            throw new gy0(file2, file3, "Tried to overwrite the destination, but failed to delete it.");
                        }
                        if (!file2.isDirectory()) {
                            File parentFile = file3.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                try {
                                    w95.m10949j(fileInputStream, fileOutputStream, 8192);
                                    Unit unit2 = Unit.INSTANCE;
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        AbstractC3062yw.m11776e(fileOutputStream, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    AbstractC3062yw.m11776e(fileInputStream, th5);
                                    throw th6;
                                }
                            }
                        } else if (!file3.mkdirs()) {
                            throw new b10(file2, file3, "Failed to create target directory.");
                        }
                        Context context2 = (Activity) kz0Var.f9545b;
                        if (context2 == null) {
                            context2 = context;
                        }
                        arrayList3.add(bz0.getUriForFile(context2, (String) ((bb4) kz0Var.f9549f).getValue(), file3));
                        break;
                    }
                } else {
                    arrayList3 = null;
                }
                Intent intent = new Intent();
                if (arrayList3 != null) {
                    if (arrayList3.isEmpty()) {
                        gu0.m4318i("Error sharing files: No files found");
                    } else {
                        String str5 = "*/*";
                        if (arrayList3.size() == 1) {
                            str5 = arrayList2 == null || arrayList2.isEmpty() ? "*/*" : (String) h10.m4361C0(arrayList2);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType(str5);
                            intent.putExtra("android.intent.extra.STREAM", (Parcelable) h10.m4361C0(arrayList3));
                        } else {
                            intent.setAction("android.intent.action.SEND_MULTIPLE");
                            if (arrayList2 == null || arrayList2.isEmpty()) {
                                strConcat = str5;
                            } else {
                                if (arrayList2.size() == 1) {
                                    str5 = (String) h10.m4361C0(arrayList2);
                                } else {
                                    strConcat = (String) h10.m4361C0(arrayList2);
                                    int size = arrayList2.size() - 1;
                                    if (1 <= size) {
                                        int i4 = 1;
                                        while (true) {
                                            if (!nz1.m7903b(strConcat, arrayList2.get(i4))) {
                                                if (kz0.m7005c(strConcat).equals(kz0.m7005c((String) arrayList2.get(i4)))) {
                                                    strConcat = kz0.m7005c((String) arrayList2.get(i4)).concat("/*");
                                                }
                                            }
                                            if (i4 != size) {
                                                i4++;
                                            }
                                        }
                                    }
                                }
                                strConcat = str5;
                            }
                            intent.setType(strConcat);
                            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList3);
                        }
                        if (!(str == null || o74.m7986g1(str))) {
                            intent.putExtra("android.intent.extra.TEXT", str);
                        }
                        if (!(str3 == null || o74.m7986g1(str3))) {
                            intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str3);
                        }
                        if (!(str4 == null || o74.m7986g1(str4))) {
                            intent.putExtra("android.intent.extra.TITLE", str4);
                        }
                        intent.addFlags(1);
                    }
                    return intentCreateChooser;
                }
                intent.setAction("android.intent.action.SEND");
                intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                if (str2 != null) {
                    str = str2;
                }
                intent.putExtra("android.intent.extra.TEXT", str);
                if (!(str3 == null || o74.m7986g1(str3))) {
                    intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str3);
                }
                if (str4 != null && !o74.m7986g1(str4)) {
                    z = false;
                }
                if (!z) {
                    intent.putExtra("android.intent.extra.TITLE", str4);
                }
                intentCreateChooser = Intent.createChooser(intent, str4, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((bb4) kz0Var.f9550v).getValue()).intValue() | C0104C.BUFFER_FLAG_FIRST_SAMPLE).getIntentSender());
                if (arrayList3 != null) {
                    Context context3 = (Activity) kz0Var.f9545b;
                    if (context3 == null) {
                        context3 = context;
                    }
                    List<ResolveInfo> listQueryIntentActivities = context3.getPackageManager().queryIntentActivities(intentCreateChooser, 65536);
                    listQueryIntentActivities.getClass();
                    Iterator<T> it2 = listQueryIntentActivities.iterator();
                    while (it2.hasNext()) {
                        String str6 = ((ResolveInfo) it2.next()).activityInfo.packageName;
                        Iterator<T> it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Uri uri2 = (Uri) it3.next();
                            Context context4 = (Activity) kz0Var.f9545b;
                            if (context4 == null) {
                                context4 = context;
                            }
                            context4.grantUriPermission(str6, uri2, 3);
                        }
                    }
                }
                intentCreateChooser.getClass();
                return intentCreateChooser;
            default:
                vz1.getCOROUTINE_SUSPENDED();
                AbstractC2425a.m6890b(obj);
                Set setKeySet = ((xq2) this.f4306b).m11367a().keySet();
                ArrayList arrayList4 = new ArrayList(j10.m6215t0(setKeySet, 10));
                Iterator it4 = setKeySet.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((xe3) it4.next()).f18921a);
                }
                Set set = (Set) obj2;
                if (set != m14.f10307a) {
                    if (set == null || !set.isEmpty()) {
                        Iterator it5 = set.iterator();
                        while (it5.hasNext()) {
                            if (!arrayList4.contains((String) it5.next())) {
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg0(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.f4305a = i;
        this.f4307c = obj;
    }
}
