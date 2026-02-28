package com.test.compensate;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>报价主表</p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 * @author gaoguoqiang
 * @since 2022/6/22 15:53
 */
@Data
public class YtHeadTransQuoteMainEntity implements Serializable {
	private Integer id;

	/**
	 * 报价编号
	 */
	private String innerid;

	/**
	 * 起运港
	 */
	private String departureport;

	/**
	 * 目的仓
	 */
	private String destinationwarehouse;

	/**
	 * 柜型
	 */
	private String cabinettype;

	/**
	 * 货代公司
	 */
	private String freightforwardcompany;

	/**
	 * 开始时间
	 */
	private Date startdate;

	/**
	 * 截至时间
	 */
	private Date duedate;

	/**
	 * 计费类型
	 */
	private String billingtype;

	/**
	 * 创建人
	 */
	private String createperson;

	/**
	 * 创建时间
	 */
	private Date createdate;

	/**
	 * 审核人
	 */
	private String modperson;

	/**
	 * 审核时间
	 */
	private Date moddate;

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
	 * 状态
	 */
	private Integer status;

	/**
	 * 目的港
	 */
	private String destinationport;

	/**
	 * 父报价编号
	 */
	private String parentinnerid;

	/**
	 * 是否补充报价
	 */
	private Integer supplement;

	/**
	 * 箱型
	 */
	private String boxContainer;

    /**
     * 报价范围 1：国内 2：国外
     */
	private Integer scopeType;
    /**
     * 报价类别 1：周期报价 2：临时特价舱报价
     */
    private Integer bizType;
    /**
     * 计划单号
     */
    private String shipmentPlanId;
	/**
	 * 特价仓费用
	 */
	private BigDecimal cost;
    /**
     * 租户ID
     */
    private String tenantId;

	/**
	 * 运单单号
	 */
	private String waybillNumber;

    /**
     * 是否删除（0：未删除 1：已删除）
     */
    private Integer isDeleted;
}
