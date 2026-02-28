package com.test.compensate;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>报价明细扩展</p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 * @author gaoguoqiang
 * @since 2022/6/22 15:53
 */
@Data
public class YtHeadTransQuoteDetailEntity implements Serializable {

    private static final long serialVersionUID = -1125430440996032496L;

	private Integer id;

	/**
	 * 报价单编号
	 */
	private String innerid;

	/**
	 * 费用名称
	 */
	private String costname;

	/**
	 * 报价费用
	 */
	private BigDecimal cost;

	/**
	 * 货币类型
	 */
	private String currencytype;

	/**
	 * 自定义字段1
	 */
	private Integer define1;

	/**
	 * 自定义字段2
	 */
	private Integer define2;

	/**
	 * 自定义字段3
	 */
	private Integer define3;

	/**
	 * 自定义字段4
	 */
	private String define4;

	/**
	 * 自定义字段5
	 */
	private String define5;

	/**
	 * 自定义字段6
	 */
	private String define6;

	/**
	 * 自定义字段7
	 */
	private String define7;

	/**
	 * 自定义字段8
	 */
	private String define8;

	/**
	 * 自定义字段9
	 */
	private Date define9;

	/**
	 * 自定义字段10
	 */
	private Date define10;

	/**
	 * 运输范围
	 */
	private String scopetransportation;

	/**
	 * 费用类型
	 */
	private String costtype;

	/**
	 * 数量
	 */
	private Integer qty;

	/**
	 * 单位
	 */
	private String unit;

	/**
	 * 报价备注
	 */
	private String noteoffer;
    /**
     * 费用ID
     */
	private Long feeId;
	/**
	 * 当前币种转换成USD汇率
	 */
	private BigDecimal exchangeRate;
    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 是否删除（0：未删除 1：已删除）
     */
    private Integer isDeleted;

    private String purchaser;

    private String sponsorCode;

    private String claimid;

}
