package com.test.compensate;

import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.compensate.YtHeadTransQuoteDetailEntity;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * <p> </p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 *
 * @author: Chuved
 * @since: 2023/12/13
 */
public class Test6 {
    public static void main(String[] args){
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            //  purchaser;
            //
            //  sponsorCode;
            //
            //  claimid;
            File file = new File("E:\\ChromeDownload\\tab3.json");
            List<YtHeadTransQuoteDetailEntity> jsonbillList = objectMapper.readValue(file,
                    new com.fasterxml.jackson.core.type.TypeReference<List<YtHeadTransQuoteDetailEntity>>() {});
            for(YtHeadTransQuoteDetailEntity jsonBill:jsonbillList){

                JSONObject jsonObject = new JSONObject().set("purchaser", jsonBill.getPurchaser()).set("claimid", jsonBill.getClaimid());

                String exchangeUrlJsonBody = cn.hutool.http.HttpUtil.createPost("https://www.yintaerp.com/yinta-purchase/front/claimManagement/forwardClaimAffirmPurchase")
                        .auth("f6fd6df1-62ce-4bac-bafc-84df509c4a46")
                        .body(jsonObject.toString())
                        .timeout(60000)
                        .execute()
                        .body();
                System.out.println("claimid:"+jsonBill.getClaimid() + "   " +exchangeUrlJsonBody);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
