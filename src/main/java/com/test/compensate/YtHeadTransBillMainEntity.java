package com.test.compensate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p> </p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 *
 * @author: Chuved
 * @since: 2023/12/14
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class YtHeadTransBillMainEntity {

    /**
     * 订单号
     */
    private Integer id;
    /**
     * 订单号
     */
    private String orderno;
    /**
     * 自定义4
     */
    private String define4;

    /**
     * 自定义5
     */
    private String define5;
}
