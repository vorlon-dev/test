package io.flutter.plugins.firebase.firestore.utils;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Pipeline;
import com.google.firebase.firestore.PipelineSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.C0522cg;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class PipelineParser {
    private static final String TAG = "PipelineParser";

    private static Pipeline applySourceStage(PipelineSource pipelineSource, String str, Map<String, Object> map, FirebaseFirestore firebaseFirestore) {
        if (map == null && !"database".equals(str)) {
            C0522cg.m1952l(n32.m7632h("Stage args must not be null for stage: ", str));
            return null;
        }
        str.getClass();
        switch (str) {
            case "collection":
                return pipelineSource.collection((String) map.get("path"));
            case "collection_group":
                return pipelineSource.collectionGroup((String) map.get("path"));
            case "documents":
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) map).iterator();
                while (it.hasNext()) {
                    arrayList.add(firebaseFirestore.document((String) ((Map) it.next()).get("path")));
                }
                return pipelineSource.documents((DocumentReference[]) arrayList.toArray(new DocumentReference[0]));
            case "database":
                return pipelineSource.database();
            default:
                C0522cg.m1952l("First stage must be one of: collection, collection_group, documents, database. Got: ".concat(str));
                return null;
        }
    }

    public static Pipeline buildPipeline(FirebaseFirestore firebaseFirestore, List<Map<String, Object>> list) {
        if (list.isEmpty()) {
            C0522cg.m1952l("Pipeline must have at least one stage (source).");
            return null;
        }
        PipelineStageHandlers pipelineStageHandlers = new PipelineStageHandlers(new ExpressionParsers(firebaseFirestore));
        PipelineSource pipelineSourcePipeline = firebaseFirestore.pipeline();
        int i = 0;
        Pipeline pipelineApplySourceStage = null;
        while (i < list.size()) {
            Map<String, Object> map = list.get(i);
            String str = (String) map.get("stage");
            if (str == null) {
                C0522cg.m1952l("Stage must have a 'stage' field");
                return null;
            }
            Map<String, Object> map2 = (Map) map.get("args");
            pipelineApplySourceStage = i == 0 ? applySourceStage(pipelineSourcePipeline, str, map2, firebaseFirestore) : pipelineStageHandlers.applyStage(pipelineApplySourceStage, str, map2, firebaseFirestore);
            i++;
        }
        return pipelineApplySourceStage;
    }

    public static Pipeline.Snapshot executePipeline(FirebaseFirestore firebaseFirestore, List<Map<String, Object>> list, Map<String, Object> map) throws Exception {
        Pipeline pipelineBuildPipeline = buildPipeline(firebaseFirestore, list);
        return (Pipeline.Snapshot) Tasks.await((map == null || map.isEmpty()) ? pipelineBuildPipeline.execute() : pipelineBuildPipeline.execute(parseExecuteOptions(map)));
    }

    private static Pipeline.ExecuteOptions parseExecuteOptions(Map<String, Object> map) {
        Pipeline.ExecuteOptions executeOptions = new Pipeline.ExecuteOptions();
        Object obj = map.get("indexMode");
        return ((obj instanceof String) && "recommended".equalsIgnoreCase((String) obj)) ? executeOptions.withIndexMode(Pipeline.ExecuteOptions.IndexMode.RECOMMENDED) : executeOptions;
    }
}
