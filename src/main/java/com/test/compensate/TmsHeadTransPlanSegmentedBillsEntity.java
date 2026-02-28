package com.test.compensate;

import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import java.util.Date;

/**
 * <p> tms分段物流商账单表</p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 * @author Chuvy D
 * @since 2022/1/24 11:25
 */
@Getter
@Setter
public class TmsHeadTransPlanSegmentedBillsEntity implements Serializable {
	private static final long serialVersionUID = -5070158934505459910L;
	/***id**/
	private Long id;
	/***头程计划单号**/
	private String shipmentPlanId;
	/***运输范围**/
	private String transportSocope;
	/***供应商名字**/
	private String venName;
	/***供应商编码**/
	private String venCode;
	/***费用类别**/
	private String feeType;
	/***创建日期**/
	private Date createDate;
	/***创建人**/
	private String createUser;
	/***更新日期**/
	private Date updateDate;
	/***更新人**/
	private String updateUser;
	/***账单状态：出运后已存在的国内段和海运段状态为1，其他为0**/
	private Integer msgStatus;
    /**
     * 是否删除  0 正常，1 删除
     */
    private  Integer isDeleted;

	/** 供应商简称 */
	private String venAbbName;
	/** 匹配详情 */
	private String matchQuoteDetail;
	/** 匹配报价编码 */
	private String matchQuoteCode;
	/** 匹配报价提示 */
	private String matchQuoteMemo;
	/** 是否异常 */
	private Integer isMatchAbnormal;
	/** 异常原因 */
	private String abnormalCause;
	/** 是否有特价舱报价 */
	private Integer hasSpecialQuote;
    /** 修改状态：已出运后状态为1，否则为0 */
    private Integer modifyStatus;
    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 附件
     */
    private Long file;

	/**
	 * 运单费用状态: 0: 账单未创建, 1: 核销中, 6: 已核销
	 */
    /** 运单费用状态 */
	private Integer waybillFeeStatus;

	/**
	 * 运单单号
	 */
	private String waybillNumber;

	/**
	 * 1: 周期报价；2：临时特价舱报价；3：特价舱报价
	 */
	private Integer matchQuoteBizType;

}
