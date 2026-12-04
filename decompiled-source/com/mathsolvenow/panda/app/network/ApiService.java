package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.data.model.bean.BuyDiamondsResultBean;
import com.mathsolvenow.panda.data.model.bean.ClaimableBean;
import com.mathsolvenow.panda.data.model.bean.MoreQuestionSolvelyRequest;
import com.mathsolvenow.panda.data.model.bean.QuestionBeanV2;
import com.mathsolvenow.panda.data.model.bean.QuestionScan;
import com.mathsolvenow.panda.data.model.bean.QuestionUploadUrlResultBean;
import com.mathsolvenow.panda.data.model.bean.QuestionVideoGeneratorResultBean;
import com.mathsolvenow.panda.data.model.bean.QuestionVisualsGeneratorResultBean;
import com.mathsolvenow.panda.data.model.bean.SolveStreamInfo;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.data.model.bean.UserPurch;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmSuppressWildcards;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* JADX INFO: compiled from: ApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J9\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0019\b\u0001\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b0\bH§@¢\u0006\u0002\u0010\fJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u000f\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\tH§@¢\u0006\u0002\u0010\u0011J$\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0016J9\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0019\b\u0001\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b0\bH§@¢\u0006\u0002\u0010\fJ*\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\b\b\u0001\u0010\u001a\u001a\u00020\tH§@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\b\b\u0001\u0010\u001a\u001a\u00020\tH§@¢\u0006\u0002\u0010\u001bJ0\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00130\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J,\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\u0016\b\u0001\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J0\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00130\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J \u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u0003H§@¢\u0006\u0002\u0010.J*\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J0\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00130\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J*\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J6\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J0\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00130\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 J<\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\b\b\u0001\u0010F\u001a\u00020\t2\b\b\u0001\u0010G\u001a\u00020\t2\b\b\u0001\u0010H\u001a\u00020\t2\b\b\u0001\u0010I\u001a\u00020\nH§@¢\u0006\u0002\u0010JJ6\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH§@¢\u0006\u0002\u0010 JO\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00032\b\b\u0001\u0010M\u001a\u00020\u00062\b\b\u0001\u0010N\u001a\u00020\u00062\u0019\b\u0001\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b0\bH§@¢\u0006\u0002\u0010O¨\u0006P"}, d2 = {"Lcom/mathsolvenow/panda/app/network/ApiService;", "", "questionScan", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "file", "Lokhttp3/MultipartBody$Part;", "map", "", "", "Lokhttp3/RequestBody;", "Lkotlin/jvm/JvmSuppressWildcards;", "(Lokhttp3/MultipartBody$Part;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkQuestionComplete", "", "questionText", "experimental", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moreQuestionSolvelyClass", "", "request", "Lcom/mathsolvenow/panda/data/model/bean/MoreQuestionSolvelyRequest;", "(Lcom/mathsolvenow/panda/data/model/bean/MoreQuestionSolvelyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "questionAnwser", "partMap", "diamondBalance", "deviceId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userPurchList", "Lcom/mathsolvenow/panda/data/model/bean/UserPurch;", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buyDiamonds", "Lcom/mathsolvenow/panda/data/model/bean/BuyDiamondsResultBean;", "postUserInfo", "savePushToken", "feedback", "aiTutor", "aiTutorStatus", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "purchVerify", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "checkIsClaimable", "Lcom/mathsolvenow/panda/data/model/bean/ClaimableBean;", "diamondRule", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "questionFeedback", "feedbackImg", "postCommentRewards", "queryCommentRewards", "coinsInfo", "openUserCoinsMode", "collectCoins", "getStreamSolveDetailData", "Lcom/mathsolvenow/panda/data/model/bean/SolveStreamInfo;", "addUserCoinNumber", "questionAnswer", "Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;", "questionVideoGenerator", "questionVideoCoverGenerator", "Lcom/mathsolvenow/panda/data/model/bean/QuestionVideoGeneratorResultBean;", "questionVisualsGenerator", "Lcom/mathsolvenow/panda/data/model/bean/QuestionVisualsGeneratorResultBean;", "visualAnnotationGenerator", "buildPreUploadUrl", "Lcom/mathsolvenow/panda/data/model/bean/QuestionUploadUrlResultBean;", "uploadByPutUrl", "Lretrofit2/Response;", "", "url", "contentMd5Base64", "contentType", TtmlNode.TAG_BODY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askFeedBack", "uploadOcrPath", "oriPath", "cutPath", "(Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ApiService {
    @POST("/solveNowServer/balance/coins/add/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object addUserCoinNumber(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @POST("/solveNowServer/question/AITutor/v1.2")
    @JvmSuppressWildcards
    @Nullable
    Object aiTutor(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @POST("/solveNowServer/question/AITutorStatus/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object aiTutorStatus(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<List<AiTutor>>> continuation);

    @POST("/solveNowServer/question/askMore/feedback/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object askFeedBack(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @POST("/solveNowServer/v10/question/buildPreUploadUrl")
    @JvmSuppressWildcards
    @Nullable
    Object buildPreUploadUrl(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<List<QuestionUploadUrlResultBean>>> continuation);

    @POST("/solveNowServer/purch/buyDiamonds/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object buyDiamonds(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<BuyDiamondsResultBean>> continuation);

    @GET("/solveNowServer/purch/checkIsClaimable/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object checkIsClaimable(@QueryMap @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<ClaimableBean>> continuation);

    @FormUrlEncoded
    @POST("/solveNowServer/question/checkQuestionComplete/v1.0")
    @Nullable
    Object checkQuestionComplete(@Field("questionText") @NotNull String str, @Field("experimental") @NotNull String str2, @NotNull Continuation<? super ApiResponse<Integer>> continuation);

    @GET("/solveNowServer/user/coinsInfo/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object coinsInfo(@QueryMap @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @POST("/solveNowServer/balance/coins/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object collectCoins(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @GET("/solveNowServer/balance/diamondBalance/v1.0")
    @Nullable
    Object diamondBalance(@NotNull @Query("deviceId") String str, @NotNull Continuation<? super ApiResponse<Map<String, Object>>> continuation);

    @GET("/solveNowServer/consume/diamondRule/v1.0")
    @Nullable
    Object diamondRule(@NotNull Continuation<? super ApiResponse<Map<String, Object>>> continuation);

    @POST("/solveNowServer/user/feedback/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object feedback(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @POST("/solveNowServer/user/feedbackImg/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object feedbackImg(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @POST("/solveNowServer/question/info/v2.0")
    @JvmSuppressWildcards
    @Nullable
    Object getStreamSolveDetailData(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<SolveStreamInfo>> continuation);

    @POST("/solveNowServer/question/moreQuestionSolvelyClass/v1.0")
    @Nullable
    Object moreQuestionSolvelyClass(@Body @NotNull MoreQuestionSolvelyRequest moreQuestionSolvelyRequest, @NotNull Continuation<? super ApiResponse<List<String>>> continuation);

    @GET("/solveNowServer/user/coinsModel/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object openUserCoinsMode(@QueryMap @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @POST("/solveNowServer/consume/commentRewards/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object postCommentRewards(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Integer>>> continuation);

    @POST("/solveNowServer/user/info/v1.1")
    @JvmSuppressWildcards
    @Nullable
    Object postUserInfo(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @POST("/solveNowServer/purch/verify/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object purchVerify(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<SubscriptionInfo>> continuation);

    @GET("/solveNowServer/consume/commentRewards/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object queryCommentRewards(@QueryMap @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Integer>>> continuation);

    @POST("/solveNowServer/v10/question/status")
    @JvmSuppressWildcards
    @Nullable
    Object questionAnswer(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<List<QuestionBeanV2>>> continuation);

    @POST("/solveNowServer/question/questionAnwser/v1.3")
    @Nullable
    @Multipart
    Object questionAnwser(@NotNull @Part MultipartBody.Part part, @NotNull @PartMap Map<String, RequestBody> map, @NotNull Continuation<? super ApiResponse<Object>> continuation);

    @POST("/solveNowServer/question/feedback/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object questionFeedback(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @POST("/solveNowServer/question/questionScan/v1.0")
    @Nullable
    @Multipart
    Object questionScan(@NotNull @Part MultipartBody.Part part, @NotNull @PartMap Map<String, RequestBody> map, @NotNull Continuation<? super ApiResponse<QuestionScan>> continuation);

    @POST("/solveNowServer/question/html/cover/generator")
    @JvmSuppressWildcards
    @Nullable
    Object questionVideoCoverGenerator(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<QuestionVideoGeneratorResultBean>> continuation);

    @POST("/solveNowServer/question/html/video/generator")
    @JvmSuppressWildcards
    @Nullable
    Object questionVideoGenerator(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @POST("/solveNowServer/question/visuals/generator")
    @JvmSuppressWildcards
    @Nullable
    Object questionVisualsGenerator(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<QuestionVisualsGeneratorResultBean>> continuation);

    @POST("/solveNowServer/user/pushToken/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object savePushToken(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @PUT
    @Nullable
    Object uploadByPutUrl(@Url @NotNull String str, @Header("Content-MD5") @NotNull String str2, @Header("Content-Type") @NotNull String str3, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super Response<Unit>> continuation);

    @JvmSuppressWildcards
    @Nullable
    @POST("/solveNowServer/report/question/picture/cut/v1.0")
    @Multipart
    Object uploadOcrPath(@NotNull @Part MultipartBody.Part part, @NotNull @Part MultipartBody.Part part2, @NotNull @PartMap Map<String, RequestBody> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);

    @GET("/solveNowServer/user/userInfo/v1.0")
    @Nullable
    Object userInfo(@NotNull @Query("deviceId") String str, @NotNull Continuation<? super ApiResponse<UserInfo>> continuation);

    @GET("/solveNowServer/consume/userPurchList/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object userPurchList(@QueryMap @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<List<UserPurch>>> continuation);

    @POST("/solveNowServer/v1/question/fast/references")
    @JvmSuppressWildcards
    @Nullable
    Object visualAnnotationGenerator(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Map<String, Object>>> continuation);
}
