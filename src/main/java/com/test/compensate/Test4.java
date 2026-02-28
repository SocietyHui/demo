package com.test.compensate;

import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p> </p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 *
 * @author: Chuved
 * @since: 2023/12/13
 */
public class Test4 {
    public static void main(String[] args){
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            File file = new File("E:\\ChromeDownload\\uploadBillDocument222.json");
            List<YtHeadTransBillMainEntity> jsonbillList = objectMapper.readValue(file,
                    new com.fasterxml.jackson.core.type.TypeReference<List<YtHeadTransBillMainEntity>>() {});
            List<String> ordernoList = jsonbillList.stream().map(YtHeadTransBillMainEntity::getOrderno).collect(Collectors.toList());

            for(YtHeadTransBillMainEntity jsonBill:jsonbillList){
                JSONArray fileAddress = new JSONArray().set(new JSONObject().set("fileAddress", jsonBill.getDefine4()));
                String exchangeFileUrlJsonBody = cn.hutool.http.HttpUtil.createPost("https://tms.yintaerp.com/supplyStraightMakeupTms/listExchangeFileUrl")
                        .auth("c299fa1b-5b69-4d0e-b929-a8859c235ec5")
                        .body(fileAddress.toString())
                        .execute()
                        .body();
                String filePath = (String) JSONUtil.getByPath(JSONUtil.parseObj(exchangeFileUrlJsonBody), "data[0].fileAddress");
                filePath = filePath.replaceAll("\\+", "%2B");
                System.out.println("filePath="+filePath);

                cn.hutool.http.HttpUtil.downloadFile(filePath, new File("C:\\ChromeDownload\\billDoc\\"), 10000);

                HttpResponse response = cn.hutool.http.HttpUtil.createPost("https://www.yintaerp.com/headfreightrecoiliation/uploadAttachment.json")
                        .cookie("Authorization=c299fa1b-5b69-4d0e-b929-a8859c235ec5;token=c299fa1b-5b69-4d0e-b929-a8859c235ec5")
                        .form(new JSONObject().set("orderno", jsonBill.getOrderno()))
                        .form("file", cn.hutool.core.io.FileUtil.file("C:\\ChromeDownload\\billDoc\\" + jsonBill.getDefine5()))
                        .execute();
                System.out.println(response.body());
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
