package com.tongdaxing.erban.libcommon.net.rxnet.service;

import java.util.Map;
import okhttp3.ResponseBody;
import retrofit2.b;
import yi.d;
import yi.e;
import yi.f;
import yi.j;
import yi.o;
import yi.u;
import yi.y;

public interface RxNetService {
    @f
    b<ResponseBody> getCallAddHeader(@y String str, @j Map<String, String> map, @u Map<String, String> map2);

    @e
    @o
    b<ResponseBody> postCallAddHeader(@y String str, @j Map<String, String> map, @d Map<String, String> map2);
}