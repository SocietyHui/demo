package com.test.compensate;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>报价主表扩展</p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 * @author gaoguoqiang
 * @since 2022/6/22 15:53
 */
@Data
public class YtHeadTransQuoteMainExtendEntity implements Serializable {

    private static final long serialVersionUID = 790081741464526518L;

	private Integer id;

	/**
	 * 报价主表主键
	 */
	private Long mainId;

	/**
	 * 业务审核人名称
	 */
	private String businessAuditorName;

	/**
	 * 业务审核时间
	 */
	private Date businessAuditTime;

	/**
	 * 审核意见
	 */
	private String reviewComment;

	/**
	 * 业务审核人代码
	 */
	private String businessAuditorCode;

	/**
	 * 上传附件地址
	 */
	private String uploadAttachment;
    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 是否删除（0：未删除 1：已删除）
     */
    private Integer isDeleted;

	/**
	*bid供应商报价主表id:用于同步附件
	 */
	private Long supplierQuoteId;

}